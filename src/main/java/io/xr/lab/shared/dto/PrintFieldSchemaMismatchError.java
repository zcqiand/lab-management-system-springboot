package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** 字段键对账失败（缺键/多键对称差；400 锁形，附缺失键清单）。 */
@Schema(name = "PrintFieldSchemaMismatchError", description = "字段键对账失败（缺键/多键对称差；400 锁形，附缺失键清单）。")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class PrintFieldSchemaMismatchError {

  /** Gets or Sets code */
  public enum CodeEnum {
    FIELD_SCHEMA_MISMATCH("FIELD_SCHEMA_MISMATCH");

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

  private String message;

  private List<String> missingKeys = new ArrayList<>();

  public PrintFieldSchemaMismatchError() {
    super();
  }

  /** Constructor with only required parameters */
  public PrintFieldSchemaMismatchError(CodeEnum code, String message, List<String> missingKeys) {
    this.code = code;
    this.message = message;
    this.missingKeys = missingKeys;
  }

  public PrintFieldSchemaMismatchError code(CodeEnum code) {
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

  public PrintFieldSchemaMismatchError message(String message) {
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

  public PrintFieldSchemaMismatchError missingKeys(List<String> missingKeys) {
    this.missingKeys = missingKeys;
    return this;
  }

  public PrintFieldSchemaMismatchError addMissingKeysItem(String missingKeysItem) {
    if (this.missingKeys == null) {
      this.missingKeys = new ArrayList<>();
    }
    this.missingKeys.add(missingKeysItem);
    return this;
  }

  /**
   * 缺失键全量清单（fail-fast 先于渲染给全量对账）
   *
   * @return missingKeys
   */
  @NotNull
  @Schema(
      name = "missingKeys",
      description = "缺失键全量清单（fail-fast 先于渲染给全量对账）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("missingKeys")
  public List<String> getMissingKeys() {
    return missingKeys;
  }

  @JsonProperty("missingKeys")
  public void setMissingKeys(List<String> missingKeys) {
    this.missingKeys = missingKeys;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PrintFieldSchemaMismatchError printFieldSchemaMismatchError = (PrintFieldSchemaMismatchError) o;
    return Objects.equals(this.code, printFieldSchemaMismatchError.code)
        && Objects.equals(this.message, printFieldSchemaMismatchError.message)
        && Objects.equals(this.missingKeys, printFieldSchemaMismatchError.missingKeys);
  }

  @Override
  public int hashCode() {
    return Objects.hash(code, message, missingKeys);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PrintFieldSchemaMismatchError {\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    missingKeys: ").append(toIndentedString(missingKeys)).append("\n");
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
