package io.xr.lab.platform.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.databind.JsonNode;
import io.xr.harness.junit.Fn;
import io.xr.lab.platform.config.GlobalExceptionHandler;
import io.xr.lab.platform.controller.CalculationMethodPayloads;
import io.xr.lab.platform.entity.CalculationMethodEntity;
import io.xr.lab.platform.entity.CalculationMethodKey;
import io.xr.lab.platform.repository.CalculationMethodRepository;
import io.xr.lab.shared.dto.CalculationAlgorithmType;
import io.xr.lab.shared.dto.CalculationMethod;
import io.xr.lab.shared.dto.CreateCalculationMethodRequest;
import io.xr.lab.shared.dto.UpdateCalculationMethodRequest;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

/**
 * M06.F05 计算方法 5 子项。{@link CalculationMethodService} 平台级（无 tenant 注入）。
 *
 * <p>V018（2026-11-22 live 四方比对漂移收口续批）：PK 实为三键 (object, parameter, testing_standard_code)——2 键路径语义镜像
 * nextjs（形状真源 src/app/api/calculation-methods/** + db-queries-calc-techreq.ts）： GET/PUT 作用于
 * standard 升序首行，DELETE 删该 obj+param 全部 standard 行， POST 缺 standard/dup 三键 → 400
 * VALIDATION_ERROR（R6-2 fail-fast，修 live 500 实锤）。
 */
class CalculationMethodServiceTest {

  private CalculationMethodRepository repo;
  private CalculationMethodService service;

  @BeforeEach
  void setUp() {
    repo = org.mockito.Mockito.mock(CalculationMethodRepository.class);
    service = new CalculationMethodService(repo);
  }

  // M06.F05.I01 list

  @Test
  @Fn({"M06.F05.I01"})
  void list_returnsAllWhenNoFilter() {
    when(repo.filter(null, null, null))
        .thenReturn(
            List.of(entity("OBJ-1", "IP-1", "GB 1-2024"), entity("OBJ-1", "IP-2", "GB 1-2024")));
    List<CalculationMethod> out = service.list(null, null, null);
    assertEquals(2, out.size());
  }

  @Test
  @Fn({"M06.F05.I01"})
  void list_filtersByThreeOptionalParams() {
    when(repo.filter("OBJ-1", "IP-1", "GB 13788-2024"))
        .thenReturn(List.of(entity("OBJ-1", "IP-1", "GB 13788-2024")));
    assertEquals(1, service.list("OBJ-1", "IP-1", "GB 13788-2024").size());
  }

  // M06.F05.I02 get（2 键路径 = standard 升序首行，R6-1）

  @Test
  @Fn({"M06.F05.I02"})
  void get_returnsFirstRowByStandardAsc() {
    CalculationMethodEntity e = entity("OBJ-1", "IP-1", "GB 13788-2024");
    when(repo
            .findFirstByInspectionObjectCodeAndInspectionParameterCodeOrderByTestingStandardCodeAsc(
                "OBJ-1", "IP-1"))
        .thenReturn(Optional.of(e));
    CalculationMethod out = service.get("OBJ-1", "IP-1");
    assertEquals("OBJ-1", out.getInspectionObjectCode());
    assertEquals("IP-1", out.getInspectionParameterCode());
    assertEquals("GB 13788-2024", out.getTestingStandardCode());
  }

  @Test
  @Fn({"M06.F05.I02"})
  void get_missing_throws404() {
    when(repo
            .findFirstByInspectionObjectCodeAndInspectionParameterCodeOrderByTestingStandardCodeAsc(
                any(), any()))
        .thenReturn(Optional.empty());
    assertThrows(NoSuchElementException.class, () -> service.get("X", "Y"));
  }

  // M06.F05.I03 create

  @Test
  @Fn({"M06.F05.I03"})
  void create_missingTestingStandard_throws400ValidationError() {
    CreateCalculationMethodRequest req =
        new CreateCalculationMethodRequest("OBJ-SP01-P1", "IP-0002");
    DomainValidationException ex =
        assertThrows(DomainValidationException.class, () -> service.create(req));
    assertTrue(ex.getMessage().contains("testingStandardCode"));
    verify(repo, never()).save(any());
  }

  @Test
  @Fn({"M06.F05.I03"})
  void create_duplicateTripleKey_throws400ValidationError() {
    CreateCalculationMethodRequest req =
        new CreateCalculationMethodRequest("OBJ-SP01-P1", "IP-0002")
            .testingStandardCode("GB 13788-2024");
    when(repo.findById(new CalculationMethodKey("OBJ-SP01-P1", "IP-0002", "GB 13788-2024")))
        .thenReturn(Optional.of(entity("OBJ-SP01-P1", "IP-0002", "GB 13788-2024")));
    assertThrows(
        DomainValidationException.class,
        () -> service.create(req),
        "计算方法已存在（object+parameter+standard）");
    verify(repo, never()).save(any());
  }

  @Test
  @Fn({"M06.F05.I03"})
  void create_setsDefaultsAndStampsTimestamps() {
    CreateCalculationMethodRequest req =
        new CreateCalculationMethodRequest("OBJ-1", "IP-1").testingStandardCode("GB 1-2024");
    when(repo.findById(new CalculationMethodKey("OBJ-1", "IP-1", "GB 1-2024")))
        .thenReturn(Optional.empty());
    when(repo.save(any())).thenAnswer(inv -> inv.getArgument(0));
    CalculationMethod out = service.create(req);
    ArgumentCaptor<CalculationMethodEntity> captor =
        ArgumentCaptor.forClass(CalculationMethodEntity.class);
    verify(repo).save(captor.capture());
    CalculationMethodEntity saved = captor.getValue();
    assertEquals(CalculationAlgorithmType.MANUAL, saved.getAlgorithmType());
    assertEquals(0, saved.getSortOrder());
    assertEquals("GB 1-2024", saved.getTestingStandardCode());
    assertEquals(saved.getCreatedAt(), saved.getUpdatedAt());
    assertEquals("OBJ-1", out.getInspectionObjectCode());
  }

  // M06.F05.I04 update（作用于 standard 升序首行；PK 三键不可被 patch 改写）

  @Test
  @Fn({"M06.F05.I04"})
  void update_appliesProvidedFieldsOnly_andKeepsPrimaryKey() {
    CalculationMethodEntity existing = entity("OBJ-1", "IP-1", "GB 13788-2024");
    when(repo
            .findFirstByInspectionObjectCodeAndInspectionParameterCodeOrderByTestingStandardCodeAsc(
                "OBJ-1", "IP-1"))
        .thenReturn(Optional.of(existing));
    when(repo.save(any())).thenAnswer(inv -> inv.getArgument(0));
    CalculationMethod out =
        service.update(
            "OBJ-1",
            "IP-1",
            new UpdateCalculationMethodRequest()
                .algorithmType(CalculationAlgorithmType.SIMPLE_AVG)
                .testingStandardCode("GB 999-9999")); // PK 成员 patch 请求必须被忽略
    assertEquals(CalculationAlgorithmType.SIMPLE_AVG, out.getAlgorithmType());
    assertEquals("GB 13788-2024", out.getTestingStandardCode());
    assertEquals(0, out.getSortOrder()); // sortOrder 未传 = 维持 0
    assertTrue(out.getUpdatedAt().length() > 0);
  }

  @Test
  @Fn({"M06.F05.I04"})
  void update_missing_throws404() {
    when(repo
            .findFirstByInspectionObjectCodeAndInspectionParameterCodeOrderByTestingStandardCodeAsc(
                any(), any()))
        .thenReturn(Optional.empty());
    assertThrows(
        NoSuchElementException.class,
        () -> service.update("X", "Y", new UpdateCalculationMethodRequest()));
  }

  // M06.F05.I05 delete（删该 obj+param 全部 standard 行；未命中 → 404）

  @Test
  @Fn({"M06.F05.I05"})
  void delete_existing_deletesAllStandardRows() {
    when(repo.deleteByObjectAndParameter("OBJ-1", "IP-1")).thenReturn(2);
    service.delete("OBJ-1", "IP-1");
    verify(repo, times(1)).deleteByObjectAndParameter("OBJ-1", "IP-1");
  }

  @Test
  @Fn({"M06.F05.I05"})
  void delete_missing_throws404() {
    when(repo.deleteByObjectAndParameter(any(), any())).thenReturn(0);
    assertThrows(NoSuchElementException.class, () -> service.delete("X", "Y"));
  }

  // 派生 id（cr-<obj>-<param>）—— nextjs list/single/POST/PUT 全响应携带，payload 层注入

  @Test
  @Fn({"M06.F05.I03"})
  void serializedBody_carriesDerivedId() throws Exception {
    CalculationMethod dto =
        new CalculationMethod().inspectionObjectCode("OBJ-1").inspectionParameterCode("IP-1");
    JsonNode node = CalculationMethodPayloads.withDerivedId(dto);
    assertEquals("cr-OBJ-1-IP-1", node.get("id").asText());
  }

  // DomainValidationException → 400 VALIDATION_ERROR（GlobalExceptionHandler 映射）

  @Test
  @Fn({"M06.F05.I03"})
  void validationException_mapsTo400ValidationError() {
    var resp =
        new GlobalExceptionHandler()
            .validationError(new DomainValidationException("testingStandardCode 必填"));
    assertEquals(400, resp.getStatusCode().value());
    assertEquals("VALIDATION_ERROR", resp.getBody().getCode());
  }

  private static CalculationMethodEntity entity(String obj, String param, String std) {
    CalculationMethodEntity e = new CalculationMethodEntity();
    e.setInspectionObjectCode(obj);
    e.setInspectionParameterCode(param);
    e.setTestingStandardCode(std);
    e.setAlgorithmType(CalculationAlgorithmType.SIMPLE_AVG);
    e.setSortOrder(0);
    e.setCreatedAt("2026-08-18T10:00:00Z");
    e.setUpdatedAt("2026-08-18T10:00:00Z");
    return e;
  }
}
