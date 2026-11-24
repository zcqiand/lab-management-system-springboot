package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** CalcError */
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class CalcError {

  /** Gets or Sets code */
  public enum CodeEnum {
    FORMULA_PARSE_ERROR("FORMULA_PARSE_ERROR"),

    CONTEXT_KEY_MISSING("CONTEXT_KEY_MISSING"),

    DIVIDE_BY_ZERO("DIVIDE_BY_ZERO"),

    NEGATIVE_RESULT("NEGATIVE_RESULT");

    private final String value;

    CodeEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static CodeEnum fromValue(String value) {
      for (CodeEnum b : CodeEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private CodeEnum code;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable Integer position;

  private String message;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable Integer group;

  public CalcError() {
    super();
  }

  /** Constructor with only required parameters */
  public CalcError(CodeEnum code, String message) {
    this.code = code;
    this.message = message;
  }

  public CalcError code(CodeEnum code) {
    this.code = code;
    return this;
  }

  /**
   * Get code
   *
   * @return code
   */
  @NotNull
  @Schema(name = "code", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("code")
  public CodeEnum getCode() {
    return code;
  }

  @JsonProperty("code")
  public void setCode(CodeEnum code) {
    this.code = code;
  }

  public CalcError position(@Nullable Integer position) {
    this.position = position;
    return this;
  }

  /**
   * 语法错位置（FORMULA_PARSE_ERROR 专用）
   *
   * @return position
   */
  @Schema(
      name = "position",
      description = "语法错位置（FORMULA_PARSE_ERROR 专用）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("position")
  public @Nullable Integer getPosition() {
    return position;
  }

  @JsonProperty("position")
  public void setPosition(@Nullable Integer position) {
    this.position = position;
  }

  public CalcError message(String message) {
    this.message = message;
    return this;
  }

  /**
   * Get message
   *
   * @return message
   */
  @NotNull
  @Schema(name = "message", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("message")
  public String getMessage() {
    return message;
  }

  @JsonProperty("message")
  public void setMessage(String message) {
    this.message = message;
  }

  public CalcError group(@Nullable Integer group) {
    this.group = group;
    return this;
  }

  /**
   * 试件组序（逐组错误专用）
   *
   * @return group
   */
  @Schema(
      name = "group",
      description = "试件组序（逐组错误专用）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("group")
  public @Nullable Integer getGroup() {
    return group;
  }

  @JsonProperty("group")
  public void setGroup(@Nullable Integer group) {
    this.group = group;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CalcError calcError = (CalcError) o;
    return Objects.equals(this.code, calcError.code)
        && Objects.equals(this.position, calcError.position)
        && Objects.equals(this.message, calcError.message)
        && Objects.equals(this.group, calcError.group);
  }

  @Override
  public int hashCode() {
    return Objects.hash(code, position, message, group);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CalcError {\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    position: ").append(toIndentedString(position)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    group: ").append(toIndentedString(group)).append("\n");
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
