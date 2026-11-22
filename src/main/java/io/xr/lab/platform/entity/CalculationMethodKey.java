package io.xr.lab.platform.entity;

import java.io.Serializable;
import java.util.Objects;

/**
 * inspection_calculation_methods 复合主键：object + parameter + testing_standard_code（V018 三键
 * PK，standard 为 PK 成员身份）。平台级（无 tenant_id）。
 */
public class CalculationMethodKey implements Serializable {

  private static final long serialVersionUID = 1L;

  private String inspectionObjectCode;

  private String inspectionParameterCode;

  private String testingStandardCode;

  public CalculationMethodKey() {}

  public CalculationMethodKey(
      String inspectionObjectCode, String inspectionParameterCode, String testingStandardCode) {
    this.inspectionObjectCode = inspectionObjectCode;
    this.inspectionParameterCode = inspectionParameterCode;
    this.testingStandardCode = testingStandardCode;
  }

  public String getInspectionObjectCode() {
    return inspectionObjectCode;
  }

  public void setInspectionObjectCode(String v) {
    this.inspectionObjectCode = v;
  }

  public String getInspectionParameterCode() {
    return inspectionParameterCode;
  }

  public void setInspectionParameterCode(String v) {
    this.inspectionParameterCode = v;
  }

  public String getTestingStandardCode() {
    return testingStandardCode;
  }

  public void setTestingStandardCode(String v) {
    this.testingStandardCode = v;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof CalculationMethodKey that)) {
      return false;
    }
    return Objects.equals(inspectionObjectCode, that.inspectionObjectCode)
        && Objects.equals(inspectionParameterCode, that.inspectionParameterCode)
        && Objects.equals(testingStandardCode, that.testingStandardCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(inspectionObjectCode, inspectionParameterCode, testingStandardCode);
  }
}
