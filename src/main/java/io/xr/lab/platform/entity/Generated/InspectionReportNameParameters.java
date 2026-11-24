package io.xr.lab.platform.entity.Generated;

import java.time.OffsetDateTime;

/**
 * DB-First 镜像：inspection_report_name_parameters（ADR-0025/ADR-0033）。 由 scripts/scaffold-entities.mjs
 * 从 lab_dev 真库反推生成——<b>纯 POJO 镜像， 无 &#64;Entity，不参与运行时</b>；手写运行时 entity 见上级
 * io.xr.lab.platform.entity（带 &#64;Convert 业务枚举，Hibernate ddl-auto=validate 对真库持续校验）。
 *
 * <p>漂移防线：bash scripts/scaffold-entities.sh 对 git diff 检测本目录， DB 真演进时产物变化 → 显式 commit（DB-First
 * 标准工作流）。 字段含义见 lab-management-system-shared/src/db/schema.ts inspectionReportNameParameters。 真库复合
 * PK：(report_name_code, inspection_parameter_code)——手写层对应 @IdClass。
 */
public class InspectionReportNameParameters {

  private String reportNameCode; // PK, NOT NULL
  private String inspectionParameterCode; // PK, NOT NULL
  private String remark;
  private OffsetDateTime createdAt; // NOT NULL, timestamp with time zone
  private OffsetDateTime updatedAt; // NOT NULL, timestamp with time zone

  public String getReportNameCode() {
    return reportNameCode;
  }

  public void setReportNameCode(String reportNameCode) {
    this.reportNameCode = reportNameCode;
  }

  public String getInspectionParameterCode() {
    return inspectionParameterCode;
  }

  public void setInspectionParameterCode(String inspectionParameterCode) {
    this.inspectionParameterCode = inspectionParameterCode;
  }

  public String getRemark() {
    return remark;
  }

  public void setRemark(String remark) {
    this.remark = remark;
  }

  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }
}
