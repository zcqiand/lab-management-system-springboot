package io.xr.lab.platform.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.xr.harness.junit.Fn;
import io.xr.lab.platform.entity.InspectionBrandEntity;
import io.xr.lab.platform.entity.InspectionGradeEntity;
import io.xr.lab.platform.entity.InspectionModelEntity;
import io.xr.lab.platform.entity.InspectionSpecEntity;
import io.xr.lab.platform.repository.InspectionBrandRepository;
import io.xr.lab.platform.repository.InspectionGradeRepository;
import io.xr.lab.platform.repository.InspectionModelRepository;
import io.xr.lab.platform.repository.InspectionSpecRepository;
import io.xr.lab.shared.dto.CreateCatalogEntryRequest;
import io.xr.lab.shared.dto.InspectionBrand;
import io.xr.lab.shared.dto.InspectionGrade;
import io.xr.lab.shared.dto.InspectionModel;
import io.xr.lab.shared.dto.InspectionSpec;
import io.xr.lab.shared.dto.UpdateCatalogEntryRequest;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

/**
 * M04.F06/07/08/09 码表 16 子项单测（1 个 service 测 16 个 I 级 — 镜像 AuthServiceTest 多子项合并）。
 *
 * <p>Repos 全 Mockito，不依赖 Spring 上下文。语义基准：lab-msw handlers-extra.ts 的 inspectionCatalogHandlers
 * （faker 数据不直接读；以 msw 端点的「200/204/过滤语义」为参考）。
 *
 * <p>2026-11-09 shared 六裁定：码表全局共享、无 tenant_id 列，service 全部方法不带 tenant。
 */
class CatalogServiceTest {

  private InspectionBrandRepository brandRepo;
  private InspectionModelRepository modelRepo;
  private InspectionSpecRepository specRepo;
  private InspectionGradeRepository gradeRepo;
  private CatalogService service;

  @BeforeEach
  void setUp() {
    brandRepo = org.mockito.Mockito.mock(InspectionBrandRepository.class);
    modelRepo = org.mockito.Mockito.mock(InspectionModelRepository.class);
    specRepo = org.mockito.Mockito.mock(InspectionSpecRepository.class);
    gradeRepo = org.mockito.Mockito.mock(InspectionGradeRepository.class);
    service = new CatalogService(brandRepo, modelRepo, specRepo, gradeRepo);
  }

  // ===== M04.F06 型号码表 =====

  // M04.F06.I01 list

  @Test
  @Fn({"M04.F06.I01"})
  void listModels_returnsMappedDtos() {
    when(modelRepo.filter("OBJ-01", ""))
        .thenReturn(
            List.of(entity("M-001", "OBJ-01", "Model A"), entity("M-002", "OBJ-01", "Model B")));
    List<InspectionModel> out = service.listModels("OBJ-01", null);
    assertEquals(2, out.size());
    assertEquals("M-001", out.get(0).getCode());
    assertEquals("Model A", out.get(0).getName());
  }

  // M04.F06.I02 create

  @Test
  @Fn({"M04.F06.I02"})
  void createModel_appliesFieldsAndStampsTimestamps() {
    CreateCatalogEntryRequest req =
        new CreateCatalogEntryRequest().code("M-NEW").name("New Model").sortOrder(5);
    when(modelRepo.save(any(InspectionModelEntity.class))).thenAnswer(inv -> inv.getArgument(0));
    InspectionModel out = service.createModel(req);
    ArgumentCaptor<InspectionModelEntity> captor =
        ArgumentCaptor.forClass(InspectionModelEntity.class);
    verify(modelRepo).save(captor.capture());
    InspectionModelEntity saved = captor.getValue();
    assertEquals("M-NEW", saved.getCode());
    assertEquals(5, saved.getSortOrder());
    assertTrue(!saved.getCreatedAt().isEmpty());
    assertEquals(saved.getCreatedAt(), saved.getUpdatedAt());
    assertEquals("M-NEW", out.getCode());
  }

  // M04.F06.I03 update

  @Test
  @Fn({"M04.F06.I03"})
  void updateModel_appliesNewNameAndStampsUpdatedAt() {
    InspectionModelEntity existing = entity("M-001", null, "Old");
    when(modelRepo.findById("M-001")).thenReturn(Optional.of(existing));
    when(modelRepo.save(any(InspectionModelEntity.class))).thenAnswer(inv -> inv.getArgument(0));
    InspectionModel out =
        service.updateModel("M-001", new UpdateCatalogEntryRequest().name("New Name").sortOrder(9));
    assertEquals("New Name", out.getName());
    assertEquals(9, out.getSortOrder());
    assertTrue(!out.getUpdatedAt().isEmpty());
  }

  // M04.F06.I04 delete

  @Test
  @Fn({"M04.F06.I04"})
  void deleteModel_callsRepoDelete() {
    InspectionModelEntity existing = entity("M-001", null, null);
    when(modelRepo.findById("M-001")).thenReturn(Optional.of(existing));
    service.deleteModel("M-001");
    verify(modelRepo, times(1)).delete(existing);
  }

  @Test
  @Fn({"M04.F06.I04"})
  void deleteModel_missing_throws404() {
    when(modelRepo.findById("MISSING")).thenReturn(Optional.empty());
    assertThrows(NoSuchElementException.class, () -> service.deleteModel("MISSING"));
    verify(modelRepo, never()).delete(any());
  }

  // ===== M04.F07 规格码表 =====

  @Test
  @Fn({"M04.F07.I01"})
  void listSpecs_keywordFiltersByName() {
    when(specRepo.filter("", "fire")).thenReturn(List.of(specEntity("S-1", "fire-A")));
    List<InspectionSpec> out = service.listSpecs(null, "fire");
    assertEquals(1, out.size());
    assertEquals("fire-A", out.get(0).getName());
  }

  @Test
  @Fn({"M04.F07.I02"})
  void createSpec_appliesDefaults() {
    CreateCatalogEntryRequest req =
        new CreateCatalogEntryRequest().code("S-1").name("Spec1").remark("r");
    when(specRepo.save(any(InspectionSpecEntity.class))).thenAnswer(inv -> inv.getArgument(0));
    InspectionSpec out = service.createSpec(req);
    assertEquals(0, out.getSortOrder()); // default
  }

  @Test
  @Fn({"M04.F07.I03"})
  void updateSpec_appliesPartialFields() {
    InspectionSpecEntity existing = specEntity("S-1", "Old");
    when(specRepo.findById("S-1")).thenReturn(Optional.of(existing));
    when(specRepo.save(any())).thenAnswer(inv -> inv.getArgument(0));
    InspectionSpec out =
        service.updateSpec("S-1", new UpdateCatalogEntryRequest().remark("new remark"));
    assertEquals("new remark", out.getRemark());
    assertEquals("Old", out.getName()); // name untouched
  }

  @Test
  @Fn({"M04.F07.I04"})
  void deleteSpec_notFound_throws404() {
    when(specRepo.findById("X")).thenReturn(Optional.empty());
    assertThrows(NoSuchElementException.class, () -> service.deleteSpec("X"));
  }

  // ===== M04.F08 等级码表 =====

  @Test
  @Fn({"M04.F08.I01"})
  void listGrades_returnsMappedList() {
    when(gradeRepo.filter("", "")).thenReturn(List.of(gradeEntity("G-1", "A")));
    assertEquals(1, service.listGrades(null, null).size());
  }

  @Test
  @Fn({"M04.F08.I02"})
  void createGrade_stampsCreatedAndUpdatedEqual() {
    CreateCatalogEntryRequest req = new CreateCatalogEntryRequest().code("G-1").name("A");
    when(gradeRepo.save(any())).thenAnswer(inv -> inv.getArgument(0));
    InspectionGrade out = service.createGrade(req);
    assertEquals(out.getCreatedAt(), out.getUpdatedAt());
  }

  @Test
  @Fn({"M04.F08.I03"})
  void updateGrade_appliesSortOrder() {
    InspectionGradeEntity existing = gradeEntity("G-1", "A");
    when(gradeRepo.findById("G-1")).thenReturn(Optional.of(existing));
    when(gradeRepo.save(any())).thenAnswer(inv -> inv.getArgument(0));
    InspectionGrade out = service.updateGrade("G-1", new UpdateCatalogEntryRequest().sortOrder(42));
    assertEquals(42, out.getSortOrder());
  }

  @Test
  @Fn({"M04.F08.I04"})
  void deleteGrade_succeeds() {
    InspectionGradeEntity existing = gradeEntity("G-1", "A");
    when(gradeRepo.findById("G-1")).thenReturn(Optional.of(existing));
    service.deleteGrade("G-1");
    verify(gradeRepo).delete(existing);
  }

  // ===== M04.F09 牌号码表 =====

  @Test
  @Fn({"M04.F09.I01"})
  void listBrands_supportsObjectFilter() {
    when(brandRepo.filter("OBJ-X", "")).thenReturn(List.of(brandEntity("B-1", "OBJ-X", "Brand X")));
    List<InspectionBrand> out = service.listBrands("OBJ-X", null);
    assertEquals(1, out.size());
    assertEquals("Brand X", out.get(0).getName());
  }

  @Test
  @Fn({"M04.F09.I02"})
  void createBrand_createsEntry() {
    CreateCatalogEntryRequest req = new CreateCatalogEntryRequest().code("B-1").name("Brand");
    when(brandRepo.save(any())).thenAnswer(inv -> inv.getArgument(0));
    InspectionBrand out = service.createBrand(req);
    assertNotNull(out);
    assertEquals("B-1", out.getCode());
  }

  @Test
  @Fn({"M04.F09.I03"})
  void updateBrand_appliesName() {
    InspectionBrandEntity existing = brandEntity("B-1", null, "Old");
    when(brandRepo.findById("B-1")).thenReturn(Optional.of(existing));
    when(brandRepo.save(any())).thenAnswer(inv -> inv.getArgument(0));
    InspectionBrand out =
        service.updateBrand("B-1", new UpdateCatalogEntryRequest().name("Renamed"));
    assertEquals("Renamed", out.getName());
  }

  @Test
  @Fn({"M04.F09.I04"})
  void deleteBrand_callsRepoDelete() {
    InspectionBrandEntity existing = brandEntity("B-1", null, null);
    when(brandRepo.findById("B-1")).thenReturn(Optional.of(existing));
    service.deleteBrand("B-1");
    verify(brandRepo).delete(existing);
  }

  // === helpers ===

  private static InspectionModelEntity entity(
      String code, String inspectionObjectCode, String name) {
    InspectionModelEntity e = new InspectionModelEntity();
    e.setCode(code);
    e.setInspectionObjectCode(inspectionObjectCode);
    e.setName(name);
    e.setCreatedAt("2026-08-18T10:00:00Z");
    e.setUpdatedAt("2026-08-18T10:00:00Z");
    return e;
  }

  private static InspectionSpecEntity specEntity(String code, String name) {
    InspectionSpecEntity e = new InspectionSpecEntity();
    e.setCode(code);
    e.setName(name);
    return e;
  }

  private static InspectionGradeEntity gradeEntity(String code, String name) {
    InspectionGradeEntity e = new InspectionGradeEntity();
    e.setCode(code);
    e.setName(name);
    return e;
  }

  private static InspectionBrandEntity brandEntity(
      String code, String inspectionObjectCode, String name) {
    InspectionBrandEntity e = new InspectionBrandEntity();
    e.setCode(code);
    e.setInspectionObjectCode(inspectionObjectCode);
    e.setName(name);
    return e;
  }
}
