package io.xr.lab.platform.entity.Generated;

import java.io.Serializable;
import java.util.Objects;

/**
 * DB-First 镜像：inspection_calculation_methods 复合 PK（ADR-0025/ADR-0033）。 由
 * scripts/scaffold-entities.mjs 从 lab_dev 真库反推生成——纯 POJO 镜像， 手写层 @IdClass 见
 * io.xr.lab.platform.entity。
 */
public class InspectionCalculationMethodsId implements Serializable {

  private static final long serialVersionUID = 1L;

  private String inspectionObjectCode; // PK 列 inspection_object_code
  private String inspectionParameterCode; // PK 列 inspection_parameter_code
  private String testingStandardCode; // PK 列 testing_standard_code

  public InspectionCalculationMethodsId() {}

  public InspectionCalculationMethodsId(
      String inspectionObjectCode, String inspectionParameterCode, String testingStandardCode) {
    this.inspectionObjectCode = inspectionObjectCode;
    this.inspectionParameterCode = inspectionParameterCode;
    this.testingStandardCode = testingStandardCode;
  }

  public String getInspectionObjectCode() {
    return inspectionObjectCode;
  }

  public void setInspectionObjectCode(String inspectionObjectCode) {
    this.inspectionObjectCode = inspectionObjectCode;
  }

  public String getInspectionParameterCode() {
    return inspectionParameterCode;
  }

  public void setInspectionParameterCode(String inspectionParameterCode) {
    this.inspectionParameterCode = inspectionParameterCode;
  }

  public String getTestingStandardCode() {
    return testingStandardCode;
  }

  public void setTestingStandardCode(String testingStandardCode) {
    this.testingStandardCode = testingStandardCode;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof InspectionCalculationMethodsId)) return false;
    InspectionCalculationMethodsId that = (InspectionCalculationMethodsId) o;
    return Objects.equals(inspectionObjectCode, that.inspectionObjectCode)
        && Objects.equals(inspectionParameterCode, that.inspectionParameterCode)
        && Objects.equals(testingStandardCode, that.testingStandardCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(inspectionObjectCode, inspectionParameterCode, testingStandardCode);
  }
}
