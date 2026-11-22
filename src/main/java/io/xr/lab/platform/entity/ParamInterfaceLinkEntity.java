package io.xr.lab.platform.entity;

import io.xr.lab.platform.entity.enums.ParamInterfaceLinkKey;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

/** V010 — 参数↔界面 junction（M06.F08）。PK = (parameter_code, interface_code)。config 走 jsonb。 */
@Entity
@Table(name = "inspection_param_interface_links")
@IdClass(ParamInterfaceLinkKey.class)
public class ParamInterfaceLinkEntity {

  @Id
  @Column(name = "inspection_parameter_code", length = 64, nullable = false)
  private String inspectionParameterCode;

  @Id
  @Column(name = "param_interface_code", length = 64, nullable = false)
  private String paramInterfaceCode;

  @Column(name = "report_name_code", length = 64)
  private String reportNameCode;

  @Column(name = "created_at", nullable = false)
  @Convert(converter = TimestamptzStringConverter.class)
  private String createdAt = "";

  @Column(name = "updated_at", nullable = false)
  @Convert(converter = TimestamptzStringConverter.class)
  private String updatedAt = "";

  public String getInspectionParameterCode() {
    return inspectionParameterCode;
  }

  public void setInspectionParameterCode(String v) {
    this.inspectionParameterCode = v;
  }

  public String getParamInterfaceCode() {
    return paramInterfaceCode;
  }

  public void setParamInterfaceCode(String v) {
    this.paramInterfaceCode = v;
  }

  public String getReportNameCode() {
    return reportNameCode;
  }

  public void setReportNameCode(String v) {
    this.reportNameCode = v;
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
