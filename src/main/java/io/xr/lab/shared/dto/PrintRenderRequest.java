package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** render 请求体（A 案：fields 是不透明 map，键对账归服务端 400 对称差 fail-fast）。 */
@Schema(
    name = "PrintRenderRequest",
    description = "render 请求体（A 案：fields 是不透明 map，键对账归服务端 400 对称差 fail-fast）。")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class PrintRenderRequest {

  private String templateCode;

  private Map<String, PrintRenderRequestFieldsValue> fields = new HashMap<>();

  public PrintRenderRequest() {
    super();
  }

  /** Constructor with only required parameters */
  public PrintRenderRequest(
      String templateCode, Map<String, PrintRenderRequestFieldsValue> fields) {
    this.templateCode = templateCode;
    this.fields = fields;
  }

  public PrintRenderRequest templateCode(String templateCode) {
    this.templateCode = templateCode;
    return this;
  }

  /**
   * 模板码（= 模板 PDF 文件名词干，如 \"105\"；未知 → 404 TEMPLATE_NOT_FOUND）
   *
   * @return templateCode
   */
  @NotNull
  @Schema(
      name = "templateCode",
      description = "模板码（= 模板 PDF 文件名词干，如 \"105\"；未知 → 404 TEMPLATE_NOT_FOUND）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("templateCode")
  public String getTemplateCode() {
    return templateCode;
  }

  @JsonProperty("templateCode")
  public void setTemplateCode(String templateCode) {
    this.templateCode = templateCode;
  }

  public PrintRenderRequest fields(Map<String, PrintRenderRequestFieldsValue> fields) {
    this.fields = fields;
    return this;
  }

  public PrintRenderRequest putFieldsItem(String key, PrintRenderRequestFieldsValue fieldsItem) {
    if (this.fields == null) {
      this.fields = new HashMap<>();
    }
    this.fields.put(key, fieldsItem);
    return this;
  }

  /**
   * 字段键值表：值 = string | number | (string|number)[]（值类型 A 案；boolean/null/object → 400）
   *
   * @return fields
   */
  @NotNull
  @Valid
  @Schema(
      name = "fields",
      description =
          "字段键值表：值 = string | number | (string|number)[]（值类型 A 案；boolean/null/object → 400）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("fields")
  public Map<String, PrintRenderRequestFieldsValue> getFields() {
    return fields;
  }

  @JsonProperty("fields")
  public void setFields(Map<String, PrintRenderRequestFieldsValue> fields) {
    this.fields = fields;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PrintRenderRequest printRenderRequest = (PrintRenderRequest) o;
    return Objects.equals(this.templateCode, printRenderRequest.templateCode)
        && Objects.equals(this.fields, printRenderRequest.fields);
  }

  @Override
  public int hashCode() {
    return Objects.hash(templateCode, fields);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PrintRenderRequest {\n");
    sb.append("    templateCode: ").append(toIndentedString(templateCode)).append("\n");
    sb.append("    fields: ").append(toIndentedString(fields)).append("\n");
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
