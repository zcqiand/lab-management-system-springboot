package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.lang.Nullable;

/** CalcEvaluationResult */
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class CalcEvaluationResult {

  private List<Double> strengths = new ArrayList<>();

  private JsonNullable<Double> mean = JsonNullable.<Double>undefined();

  private List<@Valid CalcError> errors = new ArrayList<>();

  private String verdict;

  public CalcEvaluationResult() {
    super();
  }

  /** Constructor with only required parameters */
  public CalcEvaluationResult(
      List<Double> strengths, Double mean, List<@Valid CalcError> errors, String verdict) {
    this.strengths = strengths;
    this.mean = JsonNullable.of(mean);
    this.errors = errors;
    this.verdict = verdict;
  }

  public CalcEvaluationResult strengths(List<Double> strengths) {
    this.strengths = strengths;
    return this;
  }

  public CalcEvaluationResult addStrengthsItem(Double strengthsItem) {
    if (this.strengths == null) {
      this.strengths = new ArrayList<>();
    }
    this.strengths.add(strengthsItem);
    return this;
  }

  /**
   * 逐组结果；无效组 = null（非 0，不兜 0）
   *
   * @return strengths
   */
  @NotNull
  @Schema(
      name = "strengths",
      description = "逐组结果；无效组 = null（非 0，不兜 0）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("strengths")
  public List<Double> getStrengths() {
    return strengths;
  }

  @JsonProperty("strengths")
  public void setStrengths(List<Double> strengths) {
    this.strengths = strengths;
  }

  public CalcEvaluationResult mean(Double mean) {
    this.mean = JsonNullable.of(mean);
    return this;
  }

  /**
   * 有效组全精度均值；无有效组 = null（引擎不修约，展示口径归调用侧）
   *
   * @return mean
   */
  @NotNull
  @Schema(
      name = "mean",
      description = "有效组全精度均值；无有效组 = null（引擎不修约，展示口径归调用侧）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("mean")
  public JsonNullable<Double> getMean() {
    return mean;
  }

  @JsonProperty("mean")
  public void setMean(JsonNullable<Double> mean) {
    this.mean = mean;
  }

  public CalcEvaluationResult errors(List<@Valid CalcError> errors) {
    this.errors = errors;
    return this;
  }

  public CalcEvaluationResult addErrorsItem(CalcError errorsItem) {
    if (this.errors == null) {
      this.errors = new ArrayList<>();
    }
    this.errors.add(errorsItem);
    return this;
  }

  /**
   * Get errors
   *
   * @return errors
   */
  @NotNull
  @Valid
  @Schema(name = "errors", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("errors")
  public List<@Valid CalcError> getErrors() {
    return errors;
  }

  @JsonProperty("errors")
  public void setErrors(List<@Valid CalcError> errors) {
    this.errors = errors;
  }

  public CalcEvaluationResult verdict(String verdict) {
    this.verdict = verdict;
    return this;
  }

  /**
   * \"合格\" | \"不合格\" | \"\"（mean null / techReq 缺失 / comparison 不命中 → \"\"）
   *
   * @return verdict
   */
  @NotNull
  @Schema(
      name = "verdict",
      description = "\"合格\" | \"不合格\" | \"\"（mean null / techReq 缺失 / comparison 不命中 → \"\"）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("verdict")
  public String getVerdict() {
    return verdict;
  }

  @JsonProperty("verdict")
  public void setVerdict(String verdict) {
    this.verdict = verdict;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CalcEvaluationResult calcEvaluationResult = (CalcEvaluationResult) o;
    return Objects.equals(this.strengths, calcEvaluationResult.strengths)
        && Objects.equals(this.mean, calcEvaluationResult.mean)
        && Objects.equals(this.errors, calcEvaluationResult.errors)
        && Objects.equals(this.verdict, calcEvaluationResult.verdict);
  }

  @Override
  public int hashCode() {
    return Objects.hash(strengths, mean, errors, verdict);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CalcEvaluationResult {\n");
    sb.append("    strengths: ").append(toIndentedString(strengths)).append("\n");
    sb.append("    mean: ").append(toIndentedString(mean)).append("\n");
    sb.append("    errors: ").append(toIndentedString(errors)).append("\n");
    sb.append("    verdict: ").append(toIndentedString(verdict)).append("\n");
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
