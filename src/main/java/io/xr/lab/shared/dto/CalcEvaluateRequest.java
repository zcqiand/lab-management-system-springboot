package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** CalcEvaluateRequest */
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class CalcEvaluateRequest {

  private String parameterCode;

  private String judgmentStandardCode;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String testingStandardCode;

  private List<Map<String, Double>> contexts = new ArrayList<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable CalcSampleContext sample;

  public CalcEvaluateRequest() {
    super();
  }

  /** Constructor with only required parameters */
  public CalcEvaluateRequest(
      String parameterCode, String judgmentStandardCode, List<Map<String, Double>> contexts) {
    this.parameterCode = parameterCode;
    this.judgmentStandardCode = judgmentStandardCode;
    this.contexts = contexts;
  }

  public CalcEvaluateRequest parameterCode(String parameterCode) {
    this.parameterCode = parameterCode;
    return this;
  }

  /**
   * 检测参数码（calc_methods.inspection_parameter_code，服务端选行键之一）
   *
   * @return parameterCode
   */
  @NotNull
  @Schema(
      name = "parameterCode",
      description = "检测参数码（calc_methods.inspection_parameter_code，服务端选行键之一）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("parameterCode")
  public String getParameterCode() {
    return parameterCode;
  }

  @JsonProperty("parameterCode")
  public void setParameterCode(String parameterCode) {
    this.parameterCode = parameterCode;
  }

  public CalcEvaluateRequest judgmentStandardCode(String judgmentStandardCode) {
    this.judgmentStandardCode = judgmentStandardCode;
    return this;
  }

  /**
   * 判定依据标准码（tech_req.judgment_standard_code 选行键；2026-11-25 人裁：判定依据必填，缺省 400）
   *
   * @return judgmentStandardCode
   */
  @NotNull
  @Schema(
      name = "judgmentStandardCode",
      description = "判定依据标准码（tech_req.judgment_standard_code 选行键；2026-11-25 人裁：判定依据必填，缺省 400）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("judgmentStandardCode")
  public String getJudgmentStandardCode() {
    return judgmentStandardCode;
  }

  @JsonProperty("judgmentStandardCode")
  public void setJudgmentStandardCode(String judgmentStandardCode) {
    this.judgmentStandardCode = judgmentStandardCode;
  }

  public CalcEvaluateRequest testingStandardCode(@Nullable String testingStandardCode) {
    this.testingStandardCode = testingStandardCode;
    return this;
  }

  /**
   * 检测依据标准码（calc_methods.testing_standard_code 选行键；2026-11-25 人裁：可空——空时服务端按参数选行，obj 升序首个）
   *
   * @return testingStandardCode
   */
  @Schema(
      name = "testingStandardCode",
      description =
          "检测依据标准码（calc_methods.testing_standard_code 选行键；2026-11-25 人裁：可空——空时服务端按参数选行，obj 升序首个）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("testingStandardCode")
  public @Nullable String getTestingStandardCode() {
    return testingStandardCode;
  }

  @JsonProperty("testingStandardCode")
  public void setTestingStandardCode(@Nullable String testingStandardCode) {
    this.testingStandardCode = testingStandardCode;
  }

  public CalcEvaluateRequest contexts(List<Map<String, Double>> contexts) {
    this.contexts = contexts;
    return this;
  }

  public CalcEvaluateRequest addContextsItem(Map<String, Double> contextsItem) {
    if (this.contexts == null) {
      this.contexts = new ArrayList<>();
    }
    this.contexts.add(contextsItem);
    return this;
  }

  /**
   * 每组试件一个上下文（实测值键值集）
   *
   * @return contexts
   */
  @NotNull
  @Valid
  @Schema(
      name = "contexts",
      description = "每组试件一个上下文（实测值键值集）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("contexts")
  public List<Map<String, Double>> getContexts() {
    return contexts;
  }

  @JsonProperty("contexts")
  public void setContexts(List<Map<String, Double>> contexts) {
    this.contexts = contexts;
  }

  public CalcEvaluateRequest sample(@Nullable CalcSampleContext sample) {
    this.sample = sample;
    return this;
  }

  /**
   * 样品属性上下文（裁定 3：techReq 行属性过滤）；缺省=零过滤
   *
   * @return sample
   */
  @Valid
  @Schema(
      name = "sample",
      description = "样品属性上下文（裁定 3：techReq 行属性过滤）；缺省=零过滤",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("sample")
  public @Nullable CalcSampleContext getSample() {
    return sample;
  }

  @JsonProperty("sample")
  public void setSample(@Nullable CalcSampleContext sample) {
    this.sample = sample;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CalcEvaluateRequest calcEvaluateRequest = (CalcEvaluateRequest) o;
    return Objects.equals(this.parameterCode, calcEvaluateRequest.parameterCode)
        && Objects.equals(this.judgmentStandardCode, calcEvaluateRequest.judgmentStandardCode)
        && Objects.equals(this.testingStandardCode, calcEvaluateRequest.testingStandardCode)
        && Objects.equals(this.contexts, calcEvaluateRequest.contexts)
        && Objects.equals(this.sample, calcEvaluateRequest.sample);
  }

  @Override
  public int hashCode() {
    return Objects.hash(parameterCode, judgmentStandardCode, testingStandardCode, contexts, sample);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CalcEvaluateRequest {\n");
    sb.append("    parameterCode: ").append(toIndentedString(parameterCode)).append("\n");
    sb.append("    judgmentStandardCode: ")
        .append(toIndentedString(judgmentStandardCode))
        .append("\n");
    sb.append("    testingStandardCode: ")
        .append(toIndentedString(testingStandardCode))
        .append("\n");
    sb.append("    contexts: ").append(toIndentedString(contexts)).append("\n");
    sb.append("    sample: ").append(toIndentedString(sample)).append("\n");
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
