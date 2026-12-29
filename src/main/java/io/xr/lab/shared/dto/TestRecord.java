package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** 检测记录（样品 × 检测参数一条实测记录，动态表单采集原值落 ext） */
@Schema(name = "TestRecord", description = "检测记录（样品 × 检测参数一条实测记录，动态表单采集原值落 ext）")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class TestRecord {

  private String id;

  private String tenantId;

  private String sampleId;

  private String parameterCode;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String standardCode;

  private Map<String, Object> ext = new HashMap<>();

  private String requirement;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> requirementI18n = new HashMap<>();

  private String result;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String verdict;

  private String createdAt;

  private String updatedAt;

  public TestRecord() {
    super();
  }

  /** Constructor with only required parameters */
  public TestRecord(
      String id,
      String tenantId,
      String sampleId,
      String parameterCode,
      Map<String, Object> ext,
      String requirement,
      String result,
      String createdAt,
      String updatedAt) {
    this.id = id;
    this.tenantId = tenantId;
    this.sampleId = sampleId;
    this.parameterCode = parameterCode;
    this.ext = ext;
    this.requirement = requirement;
    this.result = result;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public TestRecord id(String id) {
    this.id = id;
    return this;
  }

  /**
   * 记录 ID
   *
   * @return id
   */
  @NotNull
  @Schema(name = "id", description = "记录 ID", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  @JsonProperty("id")
  public void setId(String id) {
    this.id = id;
  }

  public TestRecord tenantId(String tenantId) {
    this.tenantId = tenantId;
    return this;
  }

  /**
   * 租户 ID
   *
   * @return tenantId
   */
  @NotNull
  @Schema(name = "tenantId", description = "租户 ID", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("tenantId")
  public String getTenantId() {
    return tenantId;
  }

  @JsonProperty("tenantId")
  public void setTenantId(String tenantId) {
    this.tenantId = tenantId;
  }

  public TestRecord sampleId(String sampleId) {
    this.sampleId = sampleId;
    return this;
  }

  /**
   * 所属样品 ID（逻辑 FK → samples）
   *
   * @return sampleId
   */
  @NotNull
  @Schema(
      name = "sampleId",
      description = "所属样品 ID（逻辑 FK → samples）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("sampleId")
  public String getSampleId() {
    return sampleId;
  }

  @JsonProperty("sampleId")
  public void setSampleId(String sampleId) {
    this.sampleId = sampleId;
  }

  public TestRecord parameterCode(String parameterCode) {
    this.parameterCode = parameterCode;
    return this;
  }

  /**
   * 检测参数 code（逻辑引用 M06，不强制）
   *
   * @return parameterCode
   */
  @NotNull
  @Schema(
      name = "parameterCode",
      description = "检测参数 code（逻辑引用 M06，不强制）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("parameterCode")
  public String getParameterCode() {
    return parameterCode;
  }

  @JsonProperty("parameterCode")
  public void setParameterCode(String parameterCode) {
    this.parameterCode = parameterCode;
  }

  public TestRecord standardCode(@Nullable String standardCode) {
    this.standardCode = standardCode;
    return this;
  }

  /**
   * 检测依据标准 code（逻辑引用 M06，不强制）
   *
   * @return standardCode
   */
  @Schema(
      name = "standardCode",
      description = "检测依据标准 code（逻辑引用 M06，不强制）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("standardCode")
  public @Nullable String getStandardCode() {
    return standardCode;
  }

  @JsonProperty("standardCode")
  public void setStandardCode(@Nullable String standardCode) {
    this.standardCode = standardCode;
  }

  public TestRecord ext(Map<String, Object> ext) {
    this.ext = ext;
    return this;
  }

  public TestRecord putExtItem(String key, Object extItem) {
    if (this.ext == null) {
      this.ext = new HashMap<>();
    }
    this.ext.put(key, extItem);
    return this;
  }

  /**
   * 动态表单采集数据（key-value 原值 + 计算产物快照），缺省 {}。
   *
   * @return ext
   */
  @NotNull
  @Schema(
      name = "ext",
      description = "动态表单采集数据（key-value 原值 + 计算产物快照），缺省 {}。",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("ext")
  public Map<String, Object> getExt() {
    return ext;
  }

  @JsonProperty("ext")
  public void setExt(Map<String, Object> ext) {
    this.ext = ext;
  }

  public TestRecord requirement(String requirement) {
    this.requirement = requirement;
    return this;
  }

  /**
   * 技术要求快照（录入时点的要求文案，报告/列表直读）
   *
   * @return requirement
   */
  @NotNull
  @Schema(
      name = "requirement",
      description = "技术要求快照（录入时点的要求文案，报告/列表直读）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("requirement")
  public String getRequirement() {
    return requirement;
  }

  @JsonProperty("requirement")
  public void setRequirement(String requirement) {
    this.requirement = requirement;
  }

  public TestRecord requirementI18n(Map<String, String> requirementI18n) {
    this.requirementI18n = requirementI18n;
    return this;
  }

  public TestRecord putRequirementI18nItem(String key, String requirementI18nItem) {
    if (this.requirementI18n == null) {
      this.requirementI18n = new HashMap<>();
    }
    this.requirementI18n.put(key, requirementI18nItem);
    return this;
  }

  /**
   * 技术要求快照五语孪生（refdata-i18n ①数据孪生：键=locale（en/zh-TW/ja/de/es），值=译文；可空=未灌译文回落基列）
   *
   * @return requirementI18n
   */
  @Schema(
      name = "requirementI18n",
      description = "技术要求快照五语孪生（refdata-i18n ①数据孪生：键=locale（en/zh-TW/ja/de/es），值=译文；可空=未灌译文回落基列）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("requirementI18n")
  public Map<String, String> getRequirementI18n() {
    return requirementI18n;
  }

  @JsonProperty("requirementI18n")
  public void setRequirementI18n(Map<String, String> requirementI18n) {
    this.requirementI18n = requirementI18n;
  }

  public TestRecord result(String result) {
    this.result = result;
    return this;
  }

  /**
   * 实测结果快照
   *
   * @return result
   */
  @NotNull
  @Schema(name = "result", description = "实测结果快照", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("result")
  public String getResult() {
    return result;
  }

  @JsonProperty("result")
  public void setResult(String result) {
    this.result = result;
  }

  public TestRecord verdict(@Nullable String verdict) {
    this.verdict = verdict;
    return this;
  }

  /**
   * 判定结论快照（自动/人工判定产物）
   *
   * @return verdict
   */
  @Schema(
      name = "verdict",
      description = "判定结论快照（自动/人工判定产物）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("verdict")
  public @Nullable String getVerdict() {
    return verdict;
  }

  @JsonProperty("verdict")
  public void setVerdict(@Nullable String verdict) {
    this.verdict = verdict;
  }

  public TestRecord createdAt(String createdAt) {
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

  public TestRecord updatedAt(String updatedAt) {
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
    TestRecord testRecord = (TestRecord) o;
    return Objects.equals(this.id, testRecord.id)
        && Objects.equals(this.tenantId, testRecord.tenantId)
        && Objects.equals(this.sampleId, testRecord.sampleId)
        && Objects.equals(this.parameterCode, testRecord.parameterCode)
        && Objects.equals(this.standardCode, testRecord.standardCode)
        && Objects.equals(this.ext, testRecord.ext)
        && Objects.equals(this.requirement, testRecord.requirement)
        && Objects.equals(this.requirementI18n, testRecord.requirementI18n)
        && Objects.equals(this.result, testRecord.result)
        && Objects.equals(this.verdict, testRecord.verdict)
        && Objects.equals(this.createdAt, testRecord.createdAt)
        && Objects.equals(this.updatedAt, testRecord.updatedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        id,
        tenantId,
        sampleId,
        parameterCode,
        standardCode,
        ext,
        requirement,
        requirementI18n,
        result,
        verdict,
        createdAt,
        updatedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TestRecord {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    tenantId: ").append(toIndentedString(tenantId)).append("\n");
    sb.append("    sampleId: ").append(toIndentedString(sampleId)).append("\n");
    sb.append("    parameterCode: ").append(toIndentedString(parameterCode)).append("\n");
    sb.append("    standardCode: ").append(toIndentedString(standardCode)).append("\n");
    sb.append("    ext: ").append(toIndentedString(ext)).append("\n");
    sb.append("    requirement: ").append(toIndentedString(requirement)).append("\n");
    sb.append("    requirementI18n: ").append(toIndentedString(requirementI18n)).append("\n");
    sb.append("    result: ").append(toIndentedString(result)).append("\n");
    sb.append("    verdict: ").append(toIndentedString(verdict)).append("\n");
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
