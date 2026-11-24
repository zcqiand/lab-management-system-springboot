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

  private String formula;

  private List<Map<String, Double>> contexts = new ArrayList<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable CalcTechReqRef techReq;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable Boolean resultNonNegative;

  public CalcEvaluateRequest() {
    super();
  }

  /** Constructor with only required parameters */
  public CalcEvaluateRequest(String formula, List<Map<String, Double>> contexts) {
    this.formula = formula;
    this.contexts = contexts;
  }

  public CalcEvaluateRequest formula(String formula) {
    this.formula = formula;
    return this;
  }

  /**
   * calc 表 formula 列原文
   *
   * @return formula
   */
  @NotNull
  @Schema(
      name = "formula",
      description = "calc 表 formula 列原文",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("formula")
  public String getFormula() {
    return formula;
  }

  @JsonProperty("formula")
  public void setFormula(String formula) {
    this.formula = formula;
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
   * 每组试件一个上下文（装配器产物）
   *
   * @return contexts
   */
  @NotNull
  @Valid
  @Schema(
      name = "contexts",
      description = "每组试件一个上下文（装配器产物）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("contexts")
  public List<Map<String, Double>> getContexts() {
    return contexts;
  }

  @JsonProperty("contexts")
  public void setContexts(List<Map<String, Double>> contexts) {
    this.contexts = contexts;
  }

  public CalcEvaluateRequest techReq(@Nullable CalcTechReqRef techReq) {
    this.techReq = techReq;
    return this;
  }

  /**
   * 判定参照；缺省 = 不产 verdict（返回 \"\"）
   *
   * @return techReq
   */
  @Valid
  @Schema(
      name = "techReq",
      description = "判定参照；缺省 = 不产 verdict（返回 \"\"）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("techReq")
  public @Nullable CalcTechReqRef getTechReq() {
    return techReq;
  }

  @JsonProperty("techReq")
  public void setTechReq(@Nullable CalcTechReqRef techReq) {
    this.techReq = techReq;
  }

  public CalcEvaluateRequest resultNonNegative(@Nullable Boolean resultNonNegative) {
    this.resultNonNegative = resultNonNegative;
    return this;
  }

  /**
   * 计算方法行 conditions 携带的物理非负旗标（2026-11-24 spec 裁定 3：true 时 mean<0 ⇒ errors 追加 NEGATIVE_RESULT 且
   * verdict=\"\"——物理有效性守卫； 缺省/false 不守卫，禁兜底只认 === true）
   *
   * @return resultNonNegative
   */
  @Schema(
      name = "resultNonNegative",
      description =
          "计算方法行 conditions 携带的物理非负旗标（2026-11-24 spec 裁定 3：true 时 mean<0 ⇒ errors 追加 NEGATIVE_RESULT 且 verdict=\"\"——物理有效性守卫； 缺省/false 不守卫，禁兜底只认 === true）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("resultNonNegative")
  public @Nullable Boolean getResultNonNegative() {
    return resultNonNegative;
  }

  @JsonProperty("resultNonNegative")
  public void setResultNonNegative(@Nullable Boolean resultNonNegative) {
    this.resultNonNegative = resultNonNegative;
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
    return Objects.equals(this.formula, calcEvaluateRequest.formula)
        && Objects.equals(this.contexts, calcEvaluateRequest.contexts)
        && Objects.equals(this.techReq, calcEvaluateRequest.techReq)
        && Objects.equals(this.resultNonNegative, calcEvaluateRequest.resultNonNegative);
  }

  @Override
  public int hashCode() {
    return Objects.hash(formula, contexts, techReq, resultNonNegative);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CalcEvaluateRequest {\n");
    sb.append("    formula: ").append(toIndentedString(formula)).append("\n");
    sb.append("    contexts: ").append(toIndentedString(contexts)).append("\n");
    sb.append("    techReq: ").append(toIndentedString(techReq)).append("\n");
    sb.append("    resultNonNegative: ").append(toIndentedString(resultNonNegative)).append("\n");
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
