package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** 报告名称级样品扩展属性界面（schema 驱动动态表单，采集数据落 samples.ext） */
@Schema(
    name = "ReportNameInterface",
    description = "报告名称级样品扩展属性界面（schema 驱动动态表单，采集数据落 samples.ext）")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class ReportNameInterface {

  private String code;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String name;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String description;

  private Integer version;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, Object> config = new HashMap<>();

  private String createdAt;

  private String updatedAt;

  public ReportNameInterface() {
    super();
  }

  /** Constructor with only required parameters */
  public ReportNameInterface(String code, Integer version, String createdAt, String updatedAt) {
    this.code = code;
    this.version = version;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public ReportNameInterface code(String code) {
    this.code = code;
    return this;
  }

  /**
   * 界面 code（主键）
   *
   * @return code
   */
  @NotNull
  @Schema(name = "code", description = "界面 code（主键）", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("code")
  public String getCode() {
    return code;
  }

  @JsonProperty("code")
  public void setCode(String code) {
    this.code = code;
  }

  public ReportNameInterface name(@Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * 界面名称
   *
   * @return name
   */
  @Schema(name = "name", description = "界面名称", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("name")
  public @Nullable String getName() {
    return name;
  }

  @JsonProperty("name")
  public void setName(@Nullable String name) {
    this.name = name;
  }

  public ReportNameInterface description(@Nullable String description) {
    this.description = description;
    return this;
  }

  /**
   * 描述
   *
   * @return description
   */
  @Schema(name = "description", description = "描述", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("description")
  public @Nullable String getDescription() {
    return description;
  }

  @JsonProperty("description")
  public void setDescription(@Nullable String description) {
    this.description = description;
  }

  public ReportNameInterface version(Integer version) {
    this.version = version;
    return this;
  }

  /**
   * 表单结构版本，结构迭代升级用，服务端管理，缺省 1。
   *
   * @return version
   */
  @NotNull
  @Schema(
      name = "version",
      description = "表单结构版本，结构迭代升级用，服务端管理，缺省 1。",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("version")
  public Integer getVersion() {
    return version;
  }

  @JsonProperty("version")
  public void setVersion(Integer version) {
    this.version = version;
  }

  public ReportNameInterface config(Map<String, Object> config) {
    this.config = config;
    return this;
  }

  public ReportNameInterface putConfigItem(String key, Object configItem) {
    if (this.config == null) {
      this.config = new HashMap<>();
    }
    this.config.put(key, configItem);
    return this;
  }

  /**
   * 表单结构定义（Schema）：{ title?, fields[], computed?, params? }。
   *
   * @return config
   */
  @Schema(
      name = "config",
      description = "表单结构定义（Schema）：{ title?, fields[], computed?, params? }。",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("config")
  public Map<String, Object> getConfig() {
    return config;
  }

  @JsonProperty("config")
  public void setConfig(Map<String, Object> config) {
    this.config = config;
  }

  public ReportNameInterface createdAt(String createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * 创建时间
   *
   * @return createdAt
   */
  @NotNull
  @Schema(name = "createdAt", description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("createdAt")
  public String getCreatedAt() {
    return createdAt;
  }

  @JsonProperty("createdAt")
  public void setCreatedAt(String createdAt) {
    this.createdAt = createdAt;
  }

  public ReportNameInterface updatedAt(String updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * 更新时间
   *
   * @return updatedAt
   */
  @NotNull
  @Schema(name = "updatedAt", description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("updatedAt")
  public String getUpdatedAt() {
    return updatedAt;
  }

  @JsonProperty("updatedAt")
  public void setUpdatedAt(String updatedAt) {
    this.updatedAt = updatedAt;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ReportNameInterface reportNameInterface = (ReportNameInterface) o;
    return Objects.equals(this.code, reportNameInterface.code)
        && Objects.equals(this.name, reportNameInterface.name)
        && Objects.equals(this.description, reportNameInterface.description)
        && Objects.equals(this.version, reportNameInterface.version)
        && Objects.equals(this.config, reportNameInterface.config)
        && Objects.equals(this.createdAt, reportNameInterface.createdAt)
        && Objects.equals(this.updatedAt, reportNameInterface.updatedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(code, name, description, version, config, createdAt, updatedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ReportNameInterface {\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
    sb.append("    config: ").append(toIndentedString(config)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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
