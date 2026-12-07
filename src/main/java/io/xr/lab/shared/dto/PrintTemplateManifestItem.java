package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** 模板清单单条（manifest 四字段；version ≥1）。 */
@Schema(name = "PrintTemplateManifestItem", description = "模板清单单条（manifest 四字段；version ≥1）。")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class PrintTemplateManifestItem {

  private String code;

  private String fileName;

  private String name;

  private Integer version;

  public PrintTemplateManifestItem() {
    super();
  }

  /** Constructor with only required parameters */
  public PrintTemplateManifestItem(String code, String fileName, String name, Integer version) {
    this.code = code;
    this.fileName = fileName;
    this.name = name;
    this.version = version;
  }

  public PrintTemplateManifestItem code(String code) {
    this.code = code;
    return this;
  }

  /**
   * 模板码（渲染面唯一键）
   *
   * @return code
   */
  @NotNull
  @Schema(name = "code", description = "模板码（渲染面唯一键）", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("code")
  public String getCode() {
    return code;
  }

  @JsonProperty("code")
  public void setCode(String code) {
    this.code = code;
  }

  public PrintTemplateManifestItem fileName(String fileName) {
    this.fileName = fileName;
    return this;
  }

  /**
   * 模板 PDF 文件名（RN templatePath 反查键）
   *
   * @return fileName
   */
  @NotNull
  @Schema(
      name = "fileName",
      description = "模板 PDF 文件名（RN templatePath 反查键）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("fileName")
  public String getFileName() {
    return fileName;
  }

  @JsonProperty("fileName")
  public void setFileName(String fileName) {
    this.fileName = fileName;
  }

  public PrintTemplateManifestItem name(String name) {
    this.name = name;
    return this;
  }

  /**
   * 模板显示名
   *
   * @return name
   */
  @NotNull
  @Schema(name = "name", description = "模板显示名", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  @JsonProperty("name")
  public void setName(String name) {
    this.name = name;
  }

  public PrintTemplateManifestItem version(Integer version) {
    this.version = version;
    return this;
  }

  /**
   * 模板版本（manifest 声明，≥1）
   *
   * @return version
   */
  @NotNull
  @Schema(
      name = "version",
      description = "模板版本（manifest 声明，≥1）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("version")
  public Integer getVersion() {
    return version;
  }

  @JsonProperty("version")
  public void setVersion(Integer version) {
    this.version = version;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PrintTemplateManifestItem printTemplateManifestItem = (PrintTemplateManifestItem) o;
    return Objects.equals(this.code, printTemplateManifestItem.code)
        && Objects.equals(this.fileName, printTemplateManifestItem.fileName)
        && Objects.equals(this.name, printTemplateManifestItem.name)
        && Objects.equals(this.version, printTemplateManifestItem.version);
  }

  @Override
  public int hashCode() {
    return Objects.hash(code, fileName, name, version);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PrintTemplateManifestItem {\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    fileName: ").append(toIndentedString(fileName)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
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
