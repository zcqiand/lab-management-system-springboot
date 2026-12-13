package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** 检测参数（最小检测粒度，计算方法/技术要求/检测记录的挂靠点） */
@Schema(name = "InspectionParameter", description = "检测参数（最小检测粒度，计算方法/技术要求/检测记录的挂靠点）")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class InspectionParameter {

  private String code;

  private String name;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String unit;

  private InspectionParameterSourceType sourceType;

  private Integer sortOrder;

  private String createdAt;

  private String updatedAt;

  public InspectionParameter() {
    super();
  }

  /** Constructor with only required parameters */
  public InspectionParameter(
      String code,
      String name,
      InspectionParameterSourceType sourceType,
      Integer sortOrder,
      String createdAt,
      String updatedAt) {
    this.code = code;
    this.name = name;
    this.sourceType = sourceType;
    this.sortOrder = sortOrder;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public InspectionParameter code(String code) {
    this.code = code;
    return this;
  }

  /**
   * 参数 code（主键）
   *
   * @return code
   */
  @NotNull
  @Schema(name = "code", description = "参数 code（主键）", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("code")
  public String getCode() {
    return code;
  }

  @JsonProperty("code")
  public void setCode(String code) {
    this.code = code;
  }

  public InspectionParameter name(String name) {
    this.name = name;
    return this;
  }

  /**
   * 参数名称
   *
   * @return name
   */
  @NotNull
  @Schema(name = "name", description = "参数名称", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  @JsonProperty("name")
  public void setName(String name) {
    this.name = name;
  }

  public InspectionParameter unit(@Nullable String unit) {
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

  public InspectionParameter sourceType(InspectionParameterSourceType sourceType) {
    this.sourceType = sourceType;
    return this;
  }

  /**
   * 来源类型（官方/自建）
   *
   * @return sourceType
   */
  @NotNull
  @Valid
  @Schema(
      name = "sourceType",
      description = "来源类型（官方/自建）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("sourceType")
  public InspectionParameterSourceType getSourceType() {
    return sourceType;
  }

  @JsonProperty("sourceType")
  public void setSourceType(InspectionParameterSourceType sourceType) {
    this.sourceType = sourceType;
  }

  public InspectionParameter sortOrder(Integer sortOrder) {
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

  public InspectionParameter createdAt(String createdAt) {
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

  public InspectionParameter updatedAt(String updatedAt) {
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
    InspectionParameter inspectionParameter = (InspectionParameter) o;
    return Objects.equals(this.code, inspectionParameter.code)
        && Objects.equals(this.name, inspectionParameter.name)
        && Objects.equals(this.unit, inspectionParameter.unit)
        && Objects.equals(this.sourceType, inspectionParameter.sourceType)
        && Objects.equals(this.sortOrder, inspectionParameter.sortOrder)
        && Objects.equals(this.createdAt, inspectionParameter.createdAt)
        && Objects.equals(this.updatedAt, inspectionParameter.updatedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(code, name, unit, sourceType, sortOrder, createdAt, updatedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InspectionParameter {\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    unit: ").append(toIndentedString(unit)).append("\n");
    sb.append("    sourceType: ").append(toIndentedString(sourceType)).append("\n");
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
