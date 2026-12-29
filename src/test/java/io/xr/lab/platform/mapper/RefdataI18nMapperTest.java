package io.xr.lab.platform.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.xr.lab.platform.entity.ContractEntity;
import io.xr.lab.platform.entity.SampleEntity;
import io.xr.lab.platform.entity.SampleReceiptEntity;
import io.xr.lab.platform.entity.TestRecordEntity;
import io.xr.lab.shared.dto.Contract;
import io.xr.lab.shared.dto.Sample;
import io.xr.lab.shared.dto.SampleReceipt;
import io.xr.lab.shared.dto.TestRecord;
import org.junit.jupiter.api.Test;

/**
 * refdata-i18n ①数据孪生（2026-12-29 Task 7）：*I18n 出参 passthrough 语义。
 *
 * <p>DB *_i18n jsonb 列 nullable 无默认（shared drizzle/0002）——列 null ⇒ DTO 字段 null ⇒ Jackson NON_NULL
 * 缺省省键（nextjs oracle 同形，CT normalize 剔 null 后四方一致）。 列有值 ⇒ 解析 Map 透传。
 *
 * <p>红证缺陷（2026-12-29 满档收敛 CT live 实付）：DTO 字段初始化 new HashMap<>() 且 mapper 未接线 ⇒ 无值行透出
 * "buildingUnitI18n": {} ⇒ CT 四方比对 body 分叉 （nextjs: "status": "active" vs springboot:
 * "buildingUnitI18n": {}）。 禁空 map 兜底——缺失如实 null，不造 {}（ADR-0019 同族纪律）。 脚手架级 mapper
 * 测试，不挂 @Fn（ContractServiceTest 业务 ID 之外同约定）。
 */
class RefdataI18nMapperTest {

  private static final ObjectMapper MAPPER = new ObjectMapper();

  @Test
  void contract_toDto_dbNullI18n_staysNull_soJsonOmitsKey() throws Exception {
    ContractEntity e = new ContractEntity();
    Contract dto = ContractMapper.toDto(e);
    assertNull(dto.getBuildingUnitI18n());
    String json = MAPPER.writeValueAsString(dto);
    assertFalse(json.contains("buildingUnitI18n"));
    assertFalse(json.contains("clientUnitI18n"));
  }

  @Test
  void contract_toDto_populatedI18n_parsedAsMap() {
    ContractEntity e = new ContractEntity();
    e.setBuildingUnitI18n("{\"en\":\"Bldg A\",\"ja\":\"建物A\"}");
    Contract dto = ContractMapper.toDto(e);
    assertEquals(java.util.Map.of("en", "Bldg A", "ja", "建物A"), dto.getBuildingUnitI18n());
  }

  @Test
  void sampleReceipt_toDto_dbNullI18n_staysNull() throws Exception {
    SampleReceiptEntity e = new SampleReceiptEntity();
    SampleReceipt dto = SampleReceiptMapper.toDto(e);
    assertNull(dto.getBuildingUnitI18n());
    assertNull(dto.getConclusionI18n());
    String json = MAPPER.writeValueAsString(dto);
    assertFalse(json.contains("I18n"));
  }

  @Test
  void sample_toDto_dbNullI18n_staysNull() throws Exception {
    SampleEntity e = new SampleEntity();
    Sample dto = SampleMapper.toDto(e);
    assertNull(dto.getSampleNameI18n());
    String json = MAPPER.writeValueAsString(dto);
    assertFalse(json.contains("I18n"));
  }

  @Test
  void testRecord_toDto_populatedI18n_parsedAsMap() {
    TestRecordEntity e = new TestRecordEntity();
    e.setRequirementI18n("{\"de\":\"Req\"}");
    TestRecord dto = TestRecordMapper.toDto(e);
    assertEquals(java.util.Map.of("de", "Req"), dto.getRequirementI18n());
  }

  @Test
  void parseStringMap_nullAndBlank_stayNull_noEmptyMapFallback() {
    assertTrue(RefdataI18n.parseStringMap(null) == null);
    assertTrue(RefdataI18n.parseStringMap("  ") == null);
    assertEquals(java.util.Map.of("es", "X"), RefdataI18n.parseStringMap("{\"es\":\"X\"}"));
  }
}
