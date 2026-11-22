package io.xr.lab.platform.entity;

// @impl M06.F08.I01 — book anchor (xr-know-007)

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * V010__init_param_interfaces.sql — 参数界面（M06.F08）。PK = code。平台级字典（无 tenant_id，per V012 备注）。 config
 * 是 jsonb（Map<String,Object>），写库时序列化 JSON 字符串。
 */
@Entity
@Table(name = "inspection_param_interfaces")
public class ParamInterfaceEntity {

  @Id
  @Column(name = "code", length = 64, nullable = false)
  private String code;

  @Column(name = "name")
  private String name;

  @Column(name = "description")
  private String description;

  @JdbcTypeCode(SqlTypes.JSON)
  @Column(name = "config", columnDefinition = "jsonb")
  private String config;

  @Column(name = "created_at", nullable = false)
  @Convert(converter = TimestamptzStringConverter.class)
  private String createdAt = "";

  @Column(name = "updated_at", nullable = false)
  @Convert(converter = TimestamptzStringConverter.class)
  private String updatedAt = "";

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  public String getName() {
    return name;
  }

  public void setName(String v) {
    this.name = v;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String v) {
    this.description = v;
  }

  public String getConfig() {
    return config;
  }

  public void setConfig(String v) {
    this.config = v;
  }

  public String getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(String v) {
    this.createdAt = v;
  }

  public String getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(String v) {
    this.updatedAt = v;
  }
}
