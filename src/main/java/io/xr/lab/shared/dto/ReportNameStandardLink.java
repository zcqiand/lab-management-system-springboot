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

/** 报告名称↔标准关联行（role 区分检测/判定依据） */
@Schema(name = "ReportNameStandardLink", description = "报告名称↔标准关联行（role 区分检测/判定依据）")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class ReportNameStandardLink {

  private String reportNameCode;

  private String inspectionStandardCode;

  private InspectionStandardRole role;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String remark;

  public ReportNameStandardLink() {
    super();
  }

  /** Constructor with only required parameters */
  public ReportNameStandardLink(
      String reportNameCode, String inspectionStandardCode, InspectionStandardRole role) {
    this.reportNameCode = reportNameCode;
    this.inspectionStandardCode = inspectionStandardCode;
    this.role = role;
  }

  public ReportNameStandardLink reportNameCode(String reportNameCode) {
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

  public ReportNameStandardLink inspectionStandardCode(String inspectionStandardCode) {
    this.inspectionStandardCode = inspectionStandardCode;
    return this;
  }

  /**
   * 检测标准 code
   *
   * @return inspectionStandardCode
   */
  @NotNull
  @Schema(
      name = "inspectionStandardCode",
      description = "检测标准 code",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("inspectionStandardCode")
  public String getInspectionStandardCode() {
    return inspectionStandardCode;
  }

  @JsonProperty("inspectionStandardCode")
  public void setInspectionStandardCode(String inspectionStandardCode) {
    this.inspectionStandardCode = inspectionStandardCode;
  }

  public ReportNameStandardLink role(InspectionStandardRole role) {
    this.role = role;
    return this;
  }

  /**
   * 标准角色
   *
   * @return role
   */
  @NotNull
  @Valid
  @Schema(name = "role", description = "标准角色", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("role")
  public InspectionStandardRole getRole() {
    return role;
  }

  @JsonProperty("role")
  public void setRole(InspectionStandardRole role) {
    this.role = role;
  }

  public ReportNameStandardLink remark(@Nullable String remark) {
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
    ReportNameStandardLink reportNameStandardLink = (ReportNameStandardLink) o;
    return Objects.equals(this.reportNameCode, reportNameStandardLink.reportNameCode)
        && Objects.equals(
            this.inspectionStandardCode, reportNameStandardLink.inspectionStandardCode)
        && Objects.equals(this.role, reportNameStandardLink.role)
        && Objects.equals(this.remark, reportNameStandardLink.remark);
  }

  @Override
  public int hashCode() {
    return Objects.hash(reportNameCode, inspectionStandardCode, role, remark);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ReportNameStandardLink {\n");
    sb.append("    reportNameCode: ").append(toIndentedString(reportNameCode)).append("\n");
    sb.append("    inspectionStandardCode: ")
        .append(toIndentedString(inspectionStandardCode))
        .append("\n");
    sb.append("    role: ").append(toIndentedString(role)).append("\n");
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
