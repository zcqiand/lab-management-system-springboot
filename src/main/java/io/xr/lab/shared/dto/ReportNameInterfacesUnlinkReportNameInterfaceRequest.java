package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** ReportNameInterfacesUnlinkReportNameInterfaceRequest */
@JsonTypeName("ReportNameInterfaces_unlinkReportNameInterface_request")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class ReportNameInterfacesUnlinkReportNameInterfaceRequest {

  private String reportNameCode;

  private String reportNameInterfaceCode;

  public ReportNameInterfacesUnlinkReportNameInterfaceRequest() {
    super();
  }

  /** Constructor with only required parameters */
  public ReportNameInterfacesUnlinkReportNameInterfaceRequest(
      String reportNameCode, String reportNameInterfaceCode) {
    this.reportNameCode = reportNameCode;
    this.reportNameInterfaceCode = reportNameInterfaceCode;
  }

  public ReportNameInterfacesUnlinkReportNameInterfaceRequest reportNameCode(
      String reportNameCode) {
    this.reportNameCode = reportNameCode;
    return this;
  }

  /**
   * Get reportNameCode
   *
   * @return reportNameCode
   */
  @NotNull
  @Schema(name = "reportNameCode", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("reportNameCode")
  public String getReportNameCode() {
    return reportNameCode;
  }

  @JsonProperty("reportNameCode")
  public void setReportNameCode(String reportNameCode) {
    this.reportNameCode = reportNameCode;
  }

  public ReportNameInterfacesUnlinkReportNameInterfaceRequest reportNameInterfaceCode(
      String reportNameInterfaceCode) {
    this.reportNameInterfaceCode = reportNameInterfaceCode;
    return this;
  }

  /**
   * Get reportNameInterfaceCode
   *
   * @return reportNameInterfaceCode
   */
  @NotNull
  @Schema(name = "reportNameInterfaceCode", requiredMode = Schema.RequiredMode.REQUIRED)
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
    ReportNameInterfacesUnlinkReportNameInterfaceRequest
        reportNameInterfacesUnlinkReportNameInterfaceRequest =
            (ReportNameInterfacesUnlinkReportNameInterfaceRequest) o;
    return Objects.equals(
            this.reportNameCode,
            reportNameInterfacesUnlinkReportNameInterfaceRequest.reportNameCode)
        && Objects.equals(
            this.reportNameInterfaceCode,
            reportNameInterfacesUnlinkReportNameInterfaceRequest.reportNameInterfaceCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(reportNameCode, reportNameInterfaceCode);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ReportNameInterfacesUnlinkReportNameInterfaceRequest {\n");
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
