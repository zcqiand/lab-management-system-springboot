package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** 品牌码表（M04 四码表之一） */
@Schema(name = "InspectionBrand", description = "品牌码表（M04 四码表之一）")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class InspectionBrand {

  private String code;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String inspectionObjectCode;

  private String name;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String remark;

  private Integer sortOrder;

  private String createdAt;

  private String updatedAt;

  public InspectionBrand() {
    super();
  }

  /** Constructor with only required parameters */
  public InspectionBrand(
      String code, String name, Integer sortOrder, String createdAt, String updatedAt) {
    this.code = code;
    this.name = name;
    this.sortOrder = sortOrder;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public InspectionBrand code(String code) {
    this.code = code;
    return this;
  }

  /**
   * 品牌 code（主键）
   *
   * @return code
   */
  @NotNull
  @Schema(name = "code", description = "品牌 code（主键）", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("code")
  public String getCode() {
    return code;
  }

  @JsonProperty("code")
  public void setCode(String code) {
    this.code = code;
  }

  public InspectionBrand inspectionObjectCode(@Nullable String inspectionObjectCode) {
    this.inspectionObjectCode = inspectionObjectCode;
    return this;
  }

  /**
   * 归属检测对象 code（逻辑 FK → inspection_objects，不强制）
   *
   * @return inspectionObjectCode
   */
  @Schema(
      name = "inspectionObjectCode",
      description = "归属检测对象 code（逻辑 FK → inspection_objects，不强制）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("inspectionObjectCode")
  public @Nullable String getInspectionObjectCode() {
    return inspectionObjectCode;
  }

  @JsonProperty("inspectionObjectCode")
  public void setInspectionObjectCode(@Nullable String inspectionObjectCode) {
    this.inspectionObjectCode = inspectionObjectCode;
  }

  public InspectionBrand name(String name) {
    this.name = name;
    return this;
  }

  /**
   * 品牌名称
   *
   * @return name
   */
  @NotNull
  @Schema(name = "name", description = "品牌名称", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  @JsonProperty("name")
  public void setName(String name) {
    this.name = name;
  }

  public InspectionBrand remark(@Nullable String remark) {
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

  public InspectionBrand sortOrder(Integer sortOrder) {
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

  public InspectionBrand createdAt(String createdAt) {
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

  public InspectionBrand updatedAt(String updatedAt) {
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
    InspectionBrand inspectionBrand = (InspectionBrand) o;
    return Objects.equals(this.code, inspectionBrand.code)
        && Objects.equals(this.inspectionObjectCode, inspectionBrand.inspectionObjectCode)
        && Objects.equals(this.name, inspectionBrand.name)
        && Objects.equals(this.remark, inspectionBrand.remark)
        && Objects.equals(this.sortOrder, inspectionBrand.sortOrder)
        && Objects.equals(this.createdAt, inspectionBrand.createdAt)
        && Objects.equals(this.updatedAt, inspectionBrand.updatedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(code, inspectionObjectCode, name, remark, sortOrder, createdAt, updatedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InspectionBrand {\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    inspectionObjectCode: ")
        .append(toIndentedString(inspectionObjectCode))
        .append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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
