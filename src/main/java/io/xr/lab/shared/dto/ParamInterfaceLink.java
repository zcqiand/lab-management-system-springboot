package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** 参数↔界面关联行（可选挂报告名称与检测依据） */
@Schema(name = "ParamInterfaceLink", description = "参数↔界面关联行（可选挂报告名称与检测依据）")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class ParamInterfaceLink {

  private String inspectionParameterCode;

  private String paramInterfaceCode;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String reportNameCode;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String inspectionStandardCode;

  public ParamInterfaceLink() {
    super();
  }

  /** Constructor with only required parameters */
  public ParamInterfaceLink(String inspectionParameterCode, String paramInterfaceCode) {
    this.inspectionParameterCode = inspectionParameterCode;
    this.paramInterfaceCode = paramInterfaceCode;
  }

  public ParamInterfaceLink inspectionParameterCode(String inspectionParameterCode) {
    this.inspectionParameterCode = inspectionParameterCode;
    return this;
  }

  /**
   * 检测参数 code
   *
   * @return inspectionParameterCode
   */
  @NotNull
  @Schema(
      name = "inspectionParameterCode",
      description = "检测参数 code",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("inspectionParameterCode")
  public String getInspectionParameterCode() {
    return inspectionParameterCode;
  }

  @JsonProperty("inspectionParameterCode")
  public void setInspectionParameterCode(String inspectionParameterCode) {
    this.inspectionParameterCode = inspectionParameterCode;
  }

  public ParamInterfaceLink paramInterfaceCode(String paramInterfaceCode) {
    this.paramInterfaceCode = paramInterfaceCode;
    return this;
  }

  /**
   * 参数界面 code
   *
   * @return paramInterfaceCode
   */
  @NotNull
  @Schema(
      name = "paramInterfaceCode",
      description = "参数界面 code",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("paramInterfaceCode")
  public String getParamInterfaceCode() {
    return paramInterfaceCode;
  }

  @JsonProperty("paramInterfaceCode")
  public void setParamInterfaceCode(String paramInterfaceCode) {
    this.paramInterfaceCode = paramInterfaceCode;
  }

  public ParamInterfaceLink reportNameCode(@Nullable String reportNameCode) {
    this.reportNameCode = reportNameCode;
    return this;
  }

  /**
   * 关联报告名称 code（可空）
   *
   * @return reportNameCode
   */
  @Schema(
      name = "reportNameCode",
      description = "关联报告名称 code（可空）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("reportNameCode")
  public @Nullable String getReportNameCode() {
    return reportNameCode;
  }

  @JsonProperty("reportNameCode")
  public void setReportNameCode(@Nullable String reportNameCode) {
    this.reportNameCode = reportNameCode;
  }

  public ParamInterfaceLink inspectionStandardCode(@Nullable String inspectionStandardCode) {
    this.inspectionStandardCode = inspectionStandardCode;
    return this;
  }

  /**
   * 绑定的检测依据 code，可空=不限依据。
   *
   * @return inspectionStandardCode
   */
  @Schema(
      name = "inspectionStandardCode",
      description = "绑定的检测依据 code，可空=不限依据。",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("inspectionStandardCode")
  public @Nullable String getInspectionStandardCode() {
    return inspectionStandardCode;
  }

  @JsonProperty("inspectionStandardCode")
  public void setInspectionStandardCode(@Nullable String inspectionStandardCode) {
    this.inspectionStandardCode = inspectionStandardCode;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ParamInterfaceLink paramInterfaceLink = (ParamInterfaceLink) o;
    return Objects.equals(this.inspectionParameterCode, paramInterfaceLink.inspectionParameterCode)
        && Objects.equals(this.paramInterfaceCode, paramInterfaceLink.paramInterfaceCode)
        && Objects.equals(this.reportNameCode, paramInterfaceLink.reportNameCode)
        && Objects.equals(this.inspectionStandardCode, paramInterfaceLink.inspectionStandardCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        inspectionParameterCode, paramInterfaceCode, reportNameCode, inspectionStandardCode);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ParamInterfaceLink {\n");
    sb.append("    inspectionParameterCode: ")
        .append(toIndentedString(inspectionParameterCode))
        .append("\n");
    sb.append("    paramInterfaceCode: ").append(toIndentedString(paramInterfaceCode)).append("\n");
    sb.append("    reportNameCode: ").append(toIndentedString(reportNameCode)).append("\n");
    sb.append("    inspectionStandardCode: ")
        .append(toIndentedString(inspectionStandardCode))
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
