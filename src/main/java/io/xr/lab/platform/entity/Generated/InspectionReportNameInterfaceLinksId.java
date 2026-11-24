package io.xr.lab.platform.entity.Generated;

import java.io.Serializable;
import java.util.Objects;

/**
 * DB-First 镜像：inspection_report_name_interface_links 复合 PK（ADR-0025/ADR-0033）。 由
 * scripts/scaffold-entities.mjs 从 lab_dev 真库反推生成——纯 POJO 镜像， 手写层 @IdClass 见
 * io.xr.lab.platform.entity。
 */
public class InspectionReportNameInterfaceLinksId implements Serializable {

  private static final long serialVersionUID = 1L;

  private String reportNameCode; // PK 列 report_name_code
  private String reportNameInterfaceCode; // PK 列 report_name_interface_code

  public InspectionReportNameInterfaceLinksId() {}

  public InspectionReportNameInterfaceLinksId(
      String reportNameCode, String reportNameInterfaceCode) {
    this.reportNameCode = reportNameCode;
    this.reportNameInterfaceCode = reportNameInterfaceCode;
  }

  public String getReportNameCode() {
    return reportNameCode;
  }

  public void setReportNameCode(String reportNameCode) {
    this.reportNameCode = reportNameCode;
  }

  public String getReportNameInterfaceCode() {
    return reportNameInterfaceCode;
  }

  public void setReportNameInterfaceCode(String reportNameInterfaceCode) {
    this.reportNameInterfaceCode = reportNameInterfaceCode;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof InspectionReportNameInterfaceLinksId)) return false;
    InspectionReportNameInterfaceLinksId that = (InspectionReportNameInterfaceLinksId) o;
    return Objects.equals(reportNameCode, that.reportNameCode)
        && Objects.equals(reportNameInterfaceCode, that.reportNameInterfaceCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(reportNameCode, reportNameInterfaceCode);
  }
}
