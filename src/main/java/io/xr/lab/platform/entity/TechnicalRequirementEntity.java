package io.xr.lab.platform.entity;

import io.xr.lab.platform.entity.enums.RequirementComparisonConverter;
import io.xr.lab.platform.entity.enums.RequirementJudgmentModeConverter;
import io.xr.lab.platform.entity.enums.RequirementValueTypeConverter;
import io.xr.lab.platform.entity.enums.RequirementVerificationStatusConverter;
import io.xr.lab.shared.dto.RequirementComparison;
import io.xr.lab.shared.dto.RequirementJudgmentMode;
import io.xr.lab.shared.dto.RequirementValueType;
import io.xr.lab.shared.dto.RequirementVerificationStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

/**
 * V005__init_technical_requirements.sql — 技术要求维护（M06.F06）。PK = (inspection_object_code,
 * inspection_parameter_code, judgment_standard_code) per V005。无 tenant_id（2026-11-09 人裁 tech_req
 * 归全局共享——nextjs R6-3 同语义；2026-11-18 账 11 追补摘除，DB 无此列）。
 *
 * <p>V020（shared 0010_red_surge，账 11 收链 2026-11-18）：变体列 brand/model/spec/grade/sieve NOT NULL
 * DEFAULT ''（'' 哨兵=不限维度）进 PK → 8 列；brand/model/grade/spec 四字典 FK 撤 （'' 过不了 FK、set null 破 NOT NULL
 * PK）。IdClass = 8 业务键，三键便利构造子默认 变体族 ''（GET/PUT/DELETE 三键=精确命中 '' 行；变体行族级语义无消费方，不顺手做）。
 */
@Entity
@Table(name = "inspection_technical_requirements")
@IdClass(TechnicalRequirementKey.class)
public class TechnicalRequirementEntity {

  @Id
  @Column(name = "inspection_object_code", length = 64, nullable = false)
  private String inspectionObjectCode;

  @Id
  @Column(name = "inspection_parameter_code", length = 64, nullable = false)
  private String inspectionParameterCode;

  @Id
  @Column(name = "judgment_standard_code", length = 64, nullable = false)
  private String judgmentStandardCode;

  @Column(name = "conditions")
  private String conditions;

  @Convert(converter = RequirementValueTypeConverter.class)
  @Column(name = "value_type", nullable = false)
  private RequirementValueType valueType;

  @Column(name = "min_value")
  private java.math.BigDecimal minValue;

  @Column(name = "max_value")
  private java.math.BigDecimal maxValue;

  @Column(name = "target_value")
  private String targetValue;

  @Column(name = "expression")
  private String expression;

  @Column(name = "unit")
  private String unit;

  @Convert(converter = RequirementComparisonConverter.class)
  @Column(name = "comparison", nullable = false)
  private RequirementComparison comparison;

  @Convert(converter = RequirementJudgmentModeConverter.class)
  @Column(name = "judgment_mode", nullable = false)
  private RequirementJudgmentMode judgmentMode;

  @Convert(converter = RequirementVerificationStatusConverter.class)
  @Column(name = "verification_status", nullable = false)
  private RequirementVerificationStatus verificationStatus;

  @Column(name = "clause")
  private String clause;

  @Column(name = "source_page")
  private Integer sourcePage;

  @Column(name = "source_hash")
  private String sourceHash;

  // V020（2026-11-15 方案 A 人批，账 11 收链镜像）：变体列 NOT NULL DEFAULT ''——
  // '' 哨兵=不限维度，进 8 列 PK；JPA 全列 INSERT 语义，字段须默认 ''（写 null 即 23502→500）。
  @Column(name = "brand", nullable = false)
  private String brand = "";

  @Column(name = "model", nullable = false)
  private String model = "";

  @Column(name = "grade", nullable = false)
  private String grade = "";

  @Column(name = "spec", nullable = false)
  private String spec = "";

  @Column(name = "sieve", nullable = false)
  private String sieve = "";

  @Column(name = "remark")
  private String remark;

  @Column(name = "sort_order", nullable = false)
  private Integer sortOrder = 0;

  @Column(name = "created_at", nullable = false)
  @Convert(converter = TimestamptzStringConverter.class)
  private String createdAt = "";

  @Column(name = "updated_at", nullable = false)
  @Convert(converter = TimestamptzStringConverter.class)
  private String updatedAt = "";

  // getters/setters (terse — Lombok-style not used per B1 conventions)

  public String getInspectionObjectCode() {
    return inspectionObjectCode;
  }

  public void setInspectionObjectCode(String v) {
    this.inspectionObjectCode = v;
  }

  public String getInspectionParameterCode() {
    return inspectionParameterCode;
  }

  public void setInspectionParameterCode(String v) {
    this.inspectionParameterCode = v;
  }

  public String getJudgmentStandardCode() {
    return judgmentStandardCode;
  }

  public void setJudgmentStandardCode(String v) {
    this.judgmentStandardCode = v;
  }

  public String getConditions() {
    return conditions;
  }

  public void setConditions(String v) {
    this.conditions = v;
  }

  public RequirementValueType getValueType() {
    return valueType;
  }

  public void setValueType(RequirementValueType v) {
    this.valueType = v;
  }

  public java.math.BigDecimal getMinValue() {
    return minValue;
  }

  public void setMinValue(java.math.BigDecimal v) {
    this.minValue = v;
  }

  public java.math.BigDecimal getMaxValue() {
    return maxValue;
  }

  public void setMaxValue(java.math.BigDecimal v) {
    this.maxValue = v;
  }

  public String getTargetValue() {
    return targetValue;
  }

  public void setTargetValue(String v) {
    this.targetValue = v;
  }

  public String getExpression() {
    return expression;
  }

  public void setExpression(String v) {
    this.expression = v;
  }

  public String getUnit() {
    return unit;
  }

  public void setUnit(String v) {
    this.unit = v;
  }

  public RequirementComparison getComparison() {
    return comparison;
  }

  public void setComparison(RequirementComparison v) {
    this.comparison = v;
  }

  public RequirementJudgmentMode getJudgmentMode() {
    return judgmentMode;
  }

  public void setJudgmentMode(RequirementJudgmentMode v) {
    this.judgmentMode = v;
  }

  public RequirementVerificationStatus getVerificationStatus() {
    return verificationStatus;
  }

  public void setVerificationStatus(RequirementVerificationStatus v) {
    this.verificationStatus = v;
  }

  public String getClause() {
    return clause;
  }

  public void setClause(String v) {
    this.clause = v;
  }

  public Integer getSourcePage() {
    return sourcePage;
  }

  public void setSourcePage(Integer v) {
    this.sourcePage = v;
  }

  public String getSourceHash() {
    return sourceHash;
  }

  public void setSourceHash(String v) {
    this.sourceHash = v;
  }

  public String getBrand() {
    return brand;
  }

  public void setBrand(String v) {
    this.brand = v;
  }

  public String getModel() {
    return model;
  }

  public void setModel(String v) {
    this.model = v;
  }

  public String getGrade() {
    return grade;
  }

  public void setGrade(String v) {
    this.grade = v;
  }

  public String getSpec() {
    return spec;
  }

  public void setSpec(String v) {
    this.spec = v;
  }

  public String getSieve() {
    return sieve;
  }

  public void setSieve(String v) {
    this.sieve = v;
  }

  public String getRemark() {
    return remark;
  }

  public void setRemark(String v) {
    this.remark = v;
  }

  public Integer getSortOrder() {
    return sortOrder;
  }

  public void setSortOrder(Integer v) {
    this.sortOrder = v;
  }

  public String getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(String v) {
    this.createdAt = v;
  }

  public String getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(String v) {
    this.updatedAt = v;
  }
}
