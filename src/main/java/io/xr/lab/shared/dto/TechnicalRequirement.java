package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** 技术要求（检测对象×参数×判定标准三元组的限值定义，复合主键） */
@Schema(name = "TechnicalRequirement", description = "技术要求（检测对象×参数×判定标准三元组的限值定义，复合主键）")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class TechnicalRequirement {

  private String inspectionObjectCode;

  private String inspectionParameterCode;

  private String judgmentStandardCode;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String conditions;

  private RequirementValueType valueType;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable BigDecimal minValue;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable BigDecimal maxValue;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String targetValue;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String expression;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String unit;

  private RequirementComparison comparison;

  private RequirementJudgmentMode judgmentMode;

  private RequirementVerificationStatus verificationStatus;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String clause;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable Integer sourcePage;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String sourceHash;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String brand;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String model;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String grade;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String spec;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String sieve;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String remark;

  private Integer sortOrder;

  private String createdAt;

  private String updatedAt;

  public TechnicalRequirement() {
    super();
  }

  /** Constructor with only required parameters */
  public TechnicalRequirement(
      String inspectionObjectCode,
      String inspectionParameterCode,
      String judgmentStandardCode,
      RequirementValueType valueType,
      RequirementComparison comparison,
      RequirementJudgmentMode judgmentMode,
      RequirementVerificationStatus verificationStatus,
      Integer sortOrder,
      String createdAt,
      String updatedAt) {
    this.inspectionObjectCode = inspectionObjectCode;
    this.inspectionParameterCode = inspectionParameterCode;
    this.judgmentStandardCode = judgmentStandardCode;
    this.valueType = valueType;
    this.comparison = comparison;
    this.judgmentMode = judgmentMode;
    this.verificationStatus = verificationStatus;
    this.sortOrder = sortOrder;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public TechnicalRequirement inspectionObjectCode(String inspectionObjectCode) {
    this.inspectionObjectCode = inspectionObjectCode;
    return this;
  }

  /**
   * 检测对象 code（复合主键之一）
   *
   * @return inspectionObjectCode
   */
  @NotNull
  @Schema(
      name = "inspectionObjectCode",
      description = "检测对象 code（复合主键之一）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("inspectionObjectCode")
  public String getInspectionObjectCode() {
    return inspectionObjectCode;
  }

  @JsonProperty("inspectionObjectCode")
  public void setInspectionObjectCode(String inspectionObjectCode) {
    this.inspectionObjectCode = inspectionObjectCode;
  }

  public TechnicalRequirement inspectionParameterCode(String inspectionParameterCode) {
    this.inspectionParameterCode = inspectionParameterCode;
    return this;
  }

  /**
   * 检测参数 code（复合主键之一）
   *
   * @return inspectionParameterCode
   */
  @NotNull
  @Schema(
      name = "inspectionParameterCode",
      description = "检测参数 code（复合主键之一）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("inspectionParameterCode")
  public String getInspectionParameterCode() {
    return inspectionParameterCode;
  }

  @JsonProperty("inspectionParameterCode")
  public void setInspectionParameterCode(String inspectionParameterCode) {
    this.inspectionParameterCode = inspectionParameterCode;
  }

  public TechnicalRequirement judgmentStandardCode(String judgmentStandardCode) {
    this.judgmentStandardCode = judgmentStandardCode;
    return this;
  }

  /**
   * 判定依据标准 code（复合主键之一）
   *
   * @return judgmentStandardCode
   */
  @NotNull
  @Schema(
      name = "judgmentStandardCode",
      description = "判定依据标准 code（复合主键之一）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("judgmentStandardCode")
  public String getJudgmentStandardCode() {
    return judgmentStandardCode;
  }

  @JsonProperty("judgmentStandardCode")
  public void setJudgmentStandardCode(String judgmentStandardCode) {
    this.judgmentStandardCode = judgmentStandardCode;
  }

  public TechnicalRequirement conditions(@Nullable String conditions) {
    this.conditions = conditions;
    return this;
  }

  /**
   * 适用条件（条件表达式，命中才适用本要求）
   *
   * @return conditions
   */
  @Schema(
      name = "conditions",
      description = "适用条件（条件表达式，命中才适用本要求）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("conditions")
  public @Nullable String getConditions() {
    return conditions;
  }

  @JsonProperty("conditions")
  public void setConditions(@Nullable String conditions) {
    this.conditions = conditions;
  }

  public TechnicalRequirement valueType(RequirementValueType valueType) {
    this.valueType = valueType;
    return this;
  }

  /**
   * 值类型
   *
   * @return valueType
   */
  @NotNull
  @Valid
  @Schema(name = "valueType", description = "值类型", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("valueType")
  public RequirementValueType getValueType() {
    return valueType;
  }

  @JsonProperty("valueType")
  public void setValueType(RequirementValueType valueType) {
    this.valueType = valueType;
  }

  public TechnicalRequirement minValue(@Nullable BigDecimal minValue) {
    this.minValue = minValue;
    return this;
  }

  /**
   * 限值下界（numeric/range 用；小数精度见 DB 列定义）
   *
   * @return minValue
   */
  @Valid
  @Schema(
      name = "minValue",
      description = "限值下界（numeric/range 用；小数精度见 DB 列定义）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("minValue")
  public @Nullable BigDecimal getMinValue() {
    return minValue;
  }

  @JsonProperty("minValue")
  public void setMinValue(@Nullable BigDecimal minValue) {
    this.minValue = minValue;
  }

  public TechnicalRequirement maxValue(@Nullable BigDecimal maxValue) {
    this.maxValue = maxValue;
    return this;
  }

  /**
   * 限值上界（numeric/range 用）
   *
   * @return maxValue
   */
  @Valid
  @Schema(
      name = "maxValue",
      description = "限值上界（numeric/range 用）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("maxValue")
  public @Nullable BigDecimal getMaxValue() {
    return maxValue;
  }

  @JsonProperty("maxValue")
  public void setMaxValue(@Nullable BigDecimal maxValue) {
    this.maxValue = maxValue;
  }

  public TechnicalRequirement targetValue(@Nullable String targetValue) {
    this.targetValue = targetValue;
    return this;
  }

  /**
   * 目标值（string 型要求的目标文案）
   *
   * @return targetValue
   */
  @Schema(
      name = "targetValue",
      description = "目标值（string 型要求的目标文案）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("targetValue")
  public @Nullable String getTargetValue() {
    return targetValue;
  }

  @JsonProperty("targetValue")
  public void setTargetValue(@Nullable String targetValue) {
    this.targetValue = targetValue;
  }

  public TechnicalRequirement expression(@Nullable String expression) {
    this.expression = expression;
    return this;
  }

  /**
   * 求值表达式（formula 型）
   *
   * @return expression
   */
  @Schema(
      name = "expression",
      description = "求值表达式（formula 型）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("expression")
  public @Nullable String getExpression() {
    return expression;
  }

  @JsonProperty("expression")
  public void setExpression(@Nullable String expression) {
    this.expression = expression;
  }

  public TechnicalRequirement unit(@Nullable String unit) {
    this.unit = unit;
    return this;
  }

  /**
   * 计量单位
   *
   * @return unit
   */
  @Schema(name = "unit", description = "计量单位", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("unit")
  public @Nullable String getUnit() {
    return unit;
  }

  @JsonProperty("unit")
  public void setUnit(@Nullable String unit) {
    this.unit = unit;
  }

  public TechnicalRequirement comparison(RequirementComparison comparison) {
    this.comparison = comparison;
    return this;
  }

  /**
   * 判定比较符
   *
   * @return comparison
   */
  @NotNull
  @Valid
  @Schema(name = "comparison", description = "判定比较符", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("comparison")
  public RequirementComparison getComparison() {
    return comparison;
  }

  @JsonProperty("comparison")
  public void setComparison(RequirementComparison comparison) {
    this.comparison = comparison;
  }

  public TechnicalRequirement judgmentMode(RequirementJudgmentMode judgmentMode) {
    this.judgmentMode = judgmentMode;
    return this;
  }

  /**
   * 判定模式
   *
   * @return judgmentMode
   */
  @NotNull
  @Valid
  @Schema(name = "judgmentMode", description = "判定模式", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("judgmentMode")
  public RequirementJudgmentMode getJudgmentMode() {
    return judgmentMode;
  }

  @JsonProperty("judgmentMode")
  public void setJudgmentMode(RequirementJudgmentMode judgmentMode) {
    this.judgmentMode = judgmentMode;
  }

  public TechnicalRequirement verificationStatus(RequirementVerificationStatus verificationStatus) {
    this.verificationStatus = verificationStatus;
    return this;
  }

  /**
   * 核验状态
   *
   * @return verificationStatus
   */
  @NotNull
  @Valid
  @Schema(
      name = "verificationStatus",
      description = "核验状态",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("verificationStatus")
  public RequirementVerificationStatus getVerificationStatus() {
    return verificationStatus;
  }

  @JsonProperty("verificationStatus")
  public void setVerificationStatus(RequirementVerificationStatus verificationStatus) {
    this.verificationStatus = verificationStatus;
  }

  public TechnicalRequirement clause(@Nullable String clause) {
    this.clause = clause;
    return this;
  }

  /**
   * 标准原文条款号（溯源）
   *
   * @return clause
   */
  @Schema(
      name = "clause",
      description = "标准原文条款号（溯源）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("clause")
  public @Nullable String getClause() {
    return clause;
  }

  @JsonProperty("clause")
  public void setClause(@Nullable String clause) {
    this.clause = clause;
  }

  public TechnicalRequirement sourcePage(@Nullable Integer sourcePage) {
    this.sourcePage = sourcePage;
    return this;
  }

  /**
   * 标准原文出处页码（溯源）
   *
   * @return sourcePage
   */
  @Schema(
      name = "sourcePage",
      description = "标准原文出处页码（溯源）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("sourcePage")
  public @Nullable Integer getSourcePage() {
    return sourcePage;
  }

  @JsonProperty("sourcePage")
  public void setSourcePage(@Nullable Integer sourcePage) {
    this.sourcePage = sourcePage;
  }

  public TechnicalRequirement sourceHash(@Nullable String sourceHash) {
    this.sourceHash = sourceHash;
    return this;
  }

  /**
   * 来源语料哈希（导入版本比对）
   *
   * @return sourceHash
   */
  @Schema(
      name = "sourceHash",
      description = "来源语料哈希（导入版本比对）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("sourceHash")
  public @Nullable String getSourceHash() {
    return sourceHash;
  }

  @JsonProperty("sourceHash")
  public void setSourceHash(@Nullable String sourceHash) {
    this.sourceHash = sourceHash;
  }

  public TechnicalRequirement brand(@Nullable String brand) {
    this.brand = brand;
    return this;
  }

  /**
   * 适用品牌（逻辑引用 M04 品牌码表；空=不限）
   *
   * @return brand
   */
  @Schema(
      name = "brand",
      description = "适用品牌（逻辑引用 M04 品牌码表；空=不限）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("brand")
  public @Nullable String getBrand() {
    return brand;
  }

  @JsonProperty("brand")
  public void setBrand(@Nullable String brand) {
    this.brand = brand;
  }

  public TechnicalRequirement model(@Nullable String model) {
    this.model = model;
    return this;
  }

  /**
   * 适用型号（逻辑引用 M04 型号码表；空=不限）
   *
   * @return model
   */
  @Schema(
      name = "model",
      description = "适用型号（逻辑引用 M04 型号码表；空=不限）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("model")
  public @Nullable String getModel() {
    return model;
  }

  @JsonProperty("model")
  public void setModel(@Nullable String model) {
    this.model = model;
  }

  public TechnicalRequirement grade(@Nullable String grade) {
    this.grade = grade;
    return this;
  }

  /**
   * 适用等级（逻辑引用 M04 等级码表；空=不限）
   *
   * @return grade
   */
  @Schema(
      name = "grade",
      description = "适用等级（逻辑引用 M04 等级码表；空=不限）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("grade")
  public @Nullable String getGrade() {
    return grade;
  }

  @JsonProperty("grade")
  public void setGrade(@Nullable String grade) {
    this.grade = grade;
  }

  public TechnicalRequirement spec(@Nullable String spec) {
    this.spec = spec;
    return this;
  }

  /**
   * 适用规格（逻辑引用 M04 规格码表；空=不限）
   *
   * @return spec
   */
  @Schema(
      name = "spec",
      description = "适用规格（逻辑引用 M04 规格码表；空=不限）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("spec")
  public @Nullable String getSpec() {
    return spec;
  }

  @JsonProperty("spec")
  public void setSpec(@Nullable String spec) {
    this.spec = spec;
  }

  public TechnicalRequirement sieve(@Nullable String sieve) {
    this.sieve = sieve;
    return this;
  }

  /**
   * 筛孔/筛径等附加维度（如砂筛析）
   *
   * @return sieve
   */
  @Schema(
      name = "sieve",
      description = "筛孔/筛径等附加维度（如砂筛析）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("sieve")
  public @Nullable String getSieve() {
    return sieve;
  }

  @JsonProperty("sieve")
  public void setSieve(@Nullable String sieve) {
    this.sieve = sieve;
  }

  public TechnicalRequirement remark(@Nullable String remark) {
    this.remark = remark;
    return this;
  }

  /**
   * 备注
   *
   * @return remark
   */
  @Schema(name = "remark", description = "备注", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("remark")
  public @Nullable String getRemark() {
    return remark;
  }

  @JsonProperty("remark")
  public void setRemark(@Nullable String remark) {
    this.remark = remark;
  }

  public TechnicalRequirement sortOrder(Integer sortOrder) {
    this.sortOrder = sortOrder;
    return this;
  }

  /**
   * 排序号
   *
   * @return sortOrder
   */
  @NotNull
  @Schema(name = "sortOrder", description = "排序号", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("sortOrder")
  public Integer getSortOrder() {
    return sortOrder;
  }

  @JsonProperty("sortOrder")
  public void setSortOrder(Integer sortOrder) {
    this.sortOrder = sortOrder;
  }

  public TechnicalRequirement createdAt(String createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * 创建时间
   *
   * @return createdAt
   */
  @NotNull
  @Schema(name = "createdAt", description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("createdAt")
  public String getCreatedAt() {
    return createdAt;
  }

  @JsonProperty("createdAt")
  public void setCreatedAt(String createdAt) {
    this.createdAt = createdAt;
  }

  public TechnicalRequirement updatedAt(String updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * 更新时间
   *
   * @return updatedAt
   */
  @NotNull
  @Schema(name = "updatedAt", description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("updatedAt")
  public String getUpdatedAt() {
    return updatedAt;
  }

  @JsonProperty("updatedAt")
  public void setUpdatedAt(String updatedAt) {
    this.updatedAt = updatedAt;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TechnicalRequirement technicalRequirement = (TechnicalRequirement) o;
    return Objects.equals(this.inspectionObjectCode, technicalRequirement.inspectionObjectCode)
        && Objects.equals(
            this.inspectionParameterCode, technicalRequirement.inspectionParameterCode)
        && Objects.equals(this.judgmentStandardCode, technicalRequirement.judgmentStandardCode)
        && Objects.equals(this.conditions, technicalRequirement.conditions)
        && Objects.equals(this.valueType, technicalRequirement.valueType)
        && Objects.equals(this.minValue, technicalRequirement.minValue)
        && Objects.equals(this.maxValue, technicalRequirement.maxValue)
        && Objects.equals(this.targetValue, technicalRequirement.targetValue)
        && Objects.equals(this.expression, technicalRequirement.expression)
        && Objects.equals(this.unit, technicalRequirement.unit)
        && Objects.equals(this.comparison, technicalRequirement.comparison)
        && Objects.equals(this.judgmentMode, technicalRequirement.judgmentMode)
        && Objects.equals(this.verificationStatus, technicalRequirement.verificationStatus)
        && Objects.equals(this.clause, technicalRequirement.clause)
        && Objects.equals(this.sourcePage, technicalRequirement.sourcePage)
        && Objects.equals(this.sourceHash, technicalRequirement.sourceHash)
        && Objects.equals(this.brand, technicalRequirement.brand)
        && Objects.equals(this.model, technicalRequirement.model)
        && Objects.equals(this.grade, technicalRequirement.grade)
        && Objects.equals(this.spec, technicalRequirement.spec)
        && Objects.equals(this.sieve, technicalRequirement.sieve)
        && Objects.equals(this.remark, technicalRequirement.remark)
        && Objects.equals(this.sortOrder, technicalRequirement.sortOrder)
        && Objects.equals(this.createdAt, technicalRequirement.createdAt)
        && Objects.equals(this.updatedAt, technicalRequirement.updatedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        inspectionObjectCode,
        inspectionParameterCode,
        judgmentStandardCode,
        conditions,
        valueType,
        minValue,
        maxValue,
        targetValue,
        expression,
        unit,
        comparison,
        judgmentMode,
        verificationStatus,
        clause,
        sourcePage,
        sourceHash,
        brand,
        model,
        grade,
        spec,
        sieve,
        remark,
        sortOrder,
        createdAt,
        updatedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TechnicalRequirement {\n");
    sb.append("    inspectionObjectCode: ")
        .append(toIndentedString(inspectionObjectCode))
        .append("\n");
    sb.append("    inspectionParameterCode: ")
        .append(toIndentedString(inspectionParameterCode))
        .append("\n");
    sb.append("    judgmentStandardCode: ")
        .append(toIndentedString(judgmentStandardCode))
        .append("\n");
    sb.append("    conditions: ").append(toIndentedString(conditions)).append("\n");
    sb.append("    valueType: ").append(toIndentedString(valueType)).append("\n");
    sb.append("    minValue: ").append(toIndentedString(minValue)).append("\n");
    sb.append("    maxValue: ").append(toIndentedString(maxValue)).append("\n");
    sb.append("    targetValue: ").append(toIndentedString(targetValue)).append("\n");
    sb.append("    expression: ").append(toIndentedString(expression)).append("\n");
    sb.append("    unit: ").append(toIndentedString(unit)).append("\n");
    sb.append("    comparison: ").append(toIndentedString(comparison)).append("\n");
    sb.append("    judgmentMode: ").append(toIndentedString(judgmentMode)).append("\n");
    sb.append("    verificationStatus: ").append(toIndentedString(verificationStatus)).append("\n");
    sb.append("    clause: ").append(toIndentedString(clause)).append("\n");
    sb.append("    sourcePage: ").append(toIndentedString(sourcePage)).append("\n");
    sb.append("    sourceHash: ").append(toIndentedString(sourceHash)).append("\n");
    sb.append("    brand: ").append(toIndentedString(brand)).append("\n");
    sb.append("    model: ").append(toIndentedString(model)).append("\n");
    sb.append("    grade: ").append(toIndentedString(grade)).append("\n");
    sb.append("    spec: ").append(toIndentedString(spec)).append("\n");
    sb.append("    sieve: ").append(toIndentedString(sieve)).append("\n");
    sb.append("    remark: ").append(toIndentedString(remark)).append("\n");
    sb.append("    sortOrder: ").append(toIndentedString(sortOrder)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces (except the first line).
   */
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}
