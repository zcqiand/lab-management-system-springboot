package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** 模板字段键面（schema 端点响应；fieldKeys 启动期从 PDF AcroForm text 域派生，升序）。 */
@Schema(
    name = "PrintTemplateSchema",
    description = "模板字段键面（schema 端点响应；fieldKeys 启动期从 PDF AcroForm text 域派生，升序）。")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class PrintTemplateSchema {

  private String code;

  private List<String> fieldKeys = new ArrayList<>();

  public PrintTemplateSchema() {
    super();
  }

  /** Constructor with only required parameters */
  public PrintTemplateSchema(String code, List<String> fieldKeys) {
    this.code = code;
    this.fieldKeys = fieldKeys;
  }

  public PrintTemplateSchema code(String code) {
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
  public String getCode() {
    return code;
  }

  @JsonProperty("code")
  public void setCode(String code) {
    this.code = code;
  }

  public PrintTemplateSchema fieldKeys(List<String> fieldKeys) {
    this.fieldKeys = fieldKeys;
    return this;
  }

  public PrintTemplateSchema addFieldKeysItem(String fieldKeysItem) {
    if (this.fieldKeys == null) {
      this.fieldKeys = new ArrayList<>();
    }
    this.fieldKeys.add(fieldKeysItem);
    return this;
  }

  /**
   * Get fieldKeys
   *
   * @return fieldKeys
   */
  @NotNull
  @Schema(name = "fieldKeys", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("fieldKeys")
  public List<String> getFieldKeys() {
    return fieldKeys;
  }

  @JsonProperty("fieldKeys")
  public void setFieldKeys(List<String> fieldKeys) {
    this.fieldKeys = fieldKeys;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PrintTemplateSchema printTemplateSchema = (PrintTemplateSchema) o;
    return Objects.equals(this.code, printTemplateSchema.code)
        && Objects.equals(this.fieldKeys, printTemplateSchema.fieldKeys);
  }

  @Override
  public int hashCode() {
    return Objects.hash(code, fieldKeys);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PrintTemplateSchema {\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    fieldKeys: ").append(toIndentedString(fieldKeys)).append("\n");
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
