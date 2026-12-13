package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** 项目↔报告名称关联行 */
@Schema(name = "ObjectReportNameLink", description = "项目↔报告名称关联行")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class ObjectReportNameLink {

  private String inspectionObjectCode;

  private String reportNameCode;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String remark;

  public ObjectReportNameLink() {
    super();
  }

  /** Constructor with only required parameters */
  public ObjectReportNameLink(String inspectionObjectCode, String reportNameCode) {
    this.inspectionObjectCode = inspectionObjectCode;
    this.reportNameCode = reportNameCode;
  }

  public ObjectReportNameLink inspectionObjectCode(String inspectionObjectCode) {
    this.inspectionObjectCode = inspectionObjectCode;
    return this;
  }

  /**
   * 检测项目 code
   *
   * @return inspectionObjectCode
   */
  @NotNull
  @Schema(
      name = "inspectionObjectCode",
      description = "检测项目 code",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("inspectionObjectCode")
  public String getInspectionObjectCode() {
    return inspectionObjectCode;
  }

  @JsonProperty("inspectionObjectCode")
  public void setInspectionObjectCode(String inspectionObjectCode) {
    this.inspectionObjectCode = inspectionObjectCode;
  }

  public ObjectReportNameLink reportNameCode(String reportNameCode) {
    this.reportNameCode = reportNameCode;
    return this;
  }

  /**
   * 报告名称 code
   *
   * @return reportNameCode
   */
  @NotNull
  @Schema(
      name = "reportNameCode",
      description = "报告名称 code",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("reportNameCode")
  public String getReportNameCode() {
    return reportNameCode;
  }

  @JsonProperty("reportNameCode")
  public void setReportNameCode(String reportNameCode) {
    this.reportNameCode = reportNameCode;
  }

  public ObjectReportNameLink remark(@Nullable String remark) {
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

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ObjectReportNameLink objectReportNameLink = (ObjectReportNameLink) o;
    return Objects.equals(this.inspectionObjectCode, objectReportNameLink.inspectionObjectCode)
        && Objects.equals(this.reportNameCode, objectReportNameLink.reportNameCode)
        && Objects.equals(this.remark, objectReportNameLink.remark);
  }

  @Override
  public int hashCode() {
    return Objects.hash(inspectionObjectCode, reportNameCode, remark);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ObjectReportNameLink {\n");
    sb.append("    inspectionObjectCode: ")
        .append(toIndentedString(inspectionObjectCode))
        .append("\n");
    sb.append("    reportNameCode: ").append(toIndentedString(reportNameCode)).append("\n");
    sb.append("    remark: ").append(toIndentedString(remark)).append("\n");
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
