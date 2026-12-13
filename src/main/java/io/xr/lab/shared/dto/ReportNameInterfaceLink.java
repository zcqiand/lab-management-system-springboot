package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** 报告名称↔界面关联行 */
@Schema(name = "ReportNameInterfaceLink", description = "报告名称↔界面关联行")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class ReportNameInterfaceLink {

  private String reportNameCode;

  private String reportNameInterfaceCode;

  public ReportNameInterfaceLink() {
    super();
  }

  /** Constructor with only required parameters */
  public ReportNameInterfaceLink(String reportNameCode, String reportNameInterfaceCode) {
    this.reportNameCode = reportNameCode;
    this.reportNameInterfaceCode = reportNameInterfaceCode;
  }

  public ReportNameInterfaceLink reportNameCode(String reportNameCode) {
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

  public ReportNameInterfaceLink reportNameInterfaceCode(String reportNameInterfaceCode) {
    this.reportNameInterfaceCode = reportNameInterfaceCode;
    return this;
  }

  /**
   * 报告名称界面 code
   *
   * @return reportNameInterfaceCode
   */
  @NotNull
  @Schema(
      name = "reportNameInterfaceCode",
      description = "报告名称界面 code",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("reportNameInterfaceCode")
  public String getReportNameInterfaceCode() {
    return reportNameInterfaceCode;
  }

  @JsonProperty("reportNameInterfaceCode")
  public void setReportNameInterfaceCode(String reportNameInterfaceCode) {
    this.reportNameInterfaceCode = reportNameInterfaceCode;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ReportNameInterfaceLink reportNameInterfaceLink = (ReportNameInterfaceLink) o;
    return Objects.equals(this.reportNameCode, reportNameInterfaceLink.reportNameCode)
        && Objects.equals(
            this.reportNameInterfaceCode, reportNameInterfaceLink.reportNameInterfaceCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(reportNameCode, reportNameInterfaceCode);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ReportNameInterfaceLink {\n");
    sb.append("    reportNameCode: ").append(toIndentedString(reportNameCode)).append("\n");
    sb.append("    reportNameInterfaceCode: ")
        .append(toIndentedString(reportNameInterfaceCode))
        .append("\n");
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
