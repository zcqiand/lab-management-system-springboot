package io.xr.lab.platform.mapper;

import io.xr.lab.platform.entity.TechnicalRequirementEntity;
import io.xr.lab.shared.dto.CreateTechnicalRequirementRequest;
import io.xr.lab.shared.dto.RequirementComparison;
import io.xr.lab.shared.dto.RequirementJudgmentMode;
import io.xr.lab.shared.dto.RequirementValueType;
import io.xr.lab.shared.dto.RequirementVerificationStatus;
import io.xr.lab.shared.dto.TechnicalRequirement;
import io.xr.lab.shared.dto.UpdateTechnicalRequirementRequest;

/** 技术要求（M06.F06）DTO ↔ Entity。 */
public final class TechnicalRequirementMapper {

  private TechnicalRequirementMapper() {}

  public static TechnicalRequirement toDto(TechnicalRequirementEntity e) {
    return new TechnicalRequirement()
        .inspectionObjectCode(e.getInspectionObjectCode())
        .inspectionParameterCode(e.getInspectionParameterCode())
        .judgmentStandardCode(e.getJudgmentStandardCode())
        .conditions(e.getConditions())
        .valueType(e.getValueType())
        .minValue(toDtoInt(e.getMinValue()))
        .maxValue(toDtoInt(e.getMaxValue()))
        .targetValue(e.getTargetValue())
        .expression(e.getExpression())
        .unit(e.getUnit())
        .comparison(e.getComparison())
        .judgmentMode(e.getJudgmentMode())
        .verificationStatus(e.getVerificationStatus())
        .clause(e.getClause())
        .sourcePage(e.getSourcePage())
        .sourceHash(e.getSourceHash())
        .brand(e.getBrand())
        .model(e.getModel())
        .grade(e.getGrade())
        .spec(e.getSpec())
        .sieve(e.getSieve())
        .remark(e.getRemark())
        .sortOrder(e.getSortOrder())
        .createdAt(e.getCreatedAt())
        .updatedAt(e.getUpdatedAt());
  }

  public static TechnicalRequirementEntity fromCreate(
      CreateTechnicalRequirementRequest req, String now) {
    String obj = req.getInspectionObjectCode();
    String param = req.getInspectionParameterCode();
    String standard = req.getJudgmentStandardCode();
    if (obj == null || param == null || standard == null) {
      throw new IllegalArgumentException(
          "inspectionObjectCode/inspectionParameterCode/judgmentStandardCode are required");
    }
    TechnicalRequirementEntity e = new TechnicalRequirementEntity();
    e.setInspectionObjectCode(obj);
    e.setInspectionParameterCode(param);
    e.setJudgmentStandardCode(standard);
    e.setConditions(req.getConditions());
    RequirementValueType valueType = req.getValueType();
    e.setValueType(valueType != null ? valueType : RequirementValueType.NUMERIC);
    e.setMinValue(toEntityDecimal(req.getMinValue()));
    e.setMaxValue(toEntityDecimal(req.getMaxValue()));
    e.setTargetValue(req.getTargetValue());
    e.setExpression(req.getExpression());
    e.setUnit(req.getUnit());
    RequirementComparison comparison = req.getComparison();
    e.setComparison(comparison != null ? comparison : RequirementComparison.u);
    RequirementJudgmentMode mode = req.getJudgmentMode();
    e.setJudgmentMode(mode != null ? mode : RequirementJudgmentMode.MANUAL);
    RequirementVerificationStatus status = req.getVerificationStatus();
    e.setVerificationStatus(status != null ? status : RequirementVerificationStatus.DRAFT);
    e.setClause(req.getClause());
    Integer sourcePage = req.getSourcePage();
    e.setSourcePage(sourcePage);
    String sourceHash = req.getSourceHash();
    e.setSourceHash(sourceHash);
    // V020（账 11 收链）：变体列 NOT NULL DEFAULT ''——null 归一 ''（'' 哨兵=不限维度），
    // 显式 setter 会覆盖实体字段默认值，归一必须在 mapper（写 null 即 23502→500）。
    e.setBrand(req.getBrand() != null ? req.getBrand() : "");
    e.setModel(req.getModel() != null ? req.getModel() : "");
    e.setGrade(req.getGrade() != null ? req.getGrade() : "");
    e.setSpec(req.getSpec() != null ? req.getSpec() : "");
    e.setSieve(req.getSieve() != null ? req.getSieve() : "");
    e.setRemark(req.getRemark());
    Integer sort = req.getSortOrder();
    e.setSortOrder(sort != null ? sort : 0);
    e.setCreatedAt(now);
    e.setUpdatedAt(now);
    return e;
  }

  /** DB 列 numeric(12,4)（schema.ts），DTO 面 Integer——换算收在 mapper */
  private static java.math.BigDecimal toEntityDecimal(Integer v) {
    return v == null ? null : java.math.BigDecimal.valueOf(v);
  }

  private static Integer toDtoInt(java.math.BigDecimal v) {
    return v == null ? null : v.intValue();
  }

  public static void applyUpdate(
      TechnicalRequirementEntity e, UpdateTechnicalRequirementRequest req, String now) {
    if (req.getConditions() != null) e.setConditions(req.getConditions());
    if (req.getValueType() != null) e.setValueType(req.getValueType());
    if (req.getMinValue() != null) e.setMinValue(toEntityDecimal(req.getMinValue()));
    if (req.getMaxValue() != null) e.setMaxValue(toEntityDecimal(req.getMaxValue()));
    if (req.getTargetValue() != null) e.setTargetValue(req.getTargetValue());
    if (req.getExpression() != null) e.setExpression(req.getExpression());
    if (req.getUnit() != null) e.setUnit(req.getUnit());
    if (req.getComparison() != null) e.setComparison(req.getComparison());
    if (req.getJudgmentMode() != null) e.setJudgmentMode(req.getJudgmentMode());
    if (req.getVerificationStatus() != null) e.setVerificationStatus(req.getVerificationStatus());
    if (req.getClause() != null) e.setClause(req.getClause());
    if (req.getSourcePage() != null) e.setSourcePage(req.getSourcePage());
    if (req.getSourceHash() != null) e.setSourceHash(req.getSourceHash());
    if (req.getBrand() != null) e.setBrand(req.getBrand());
    if (req.getModel() != null) e.setModel(req.getModel());
    if (req.getGrade() != null) e.setGrade(req.getGrade());
    if (req.getSpec() != null) e.setSpec(req.getSpec());
    if (req.getSieve() != null) e.setSieve(req.getSieve());
    if (req.getRemark() != null) e.setRemark(req.getRemark());
    if (req.getSortOrder() != null) e.setSortOrder(req.getSortOrder());
    e.setUpdatedAt(now);
  }
}
