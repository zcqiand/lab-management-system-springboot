package io.xr.lab.platform.entity.Generated;

import java.io.Serializable;
import java.util.Objects;

/**
 * DB-First 镜像：inspection_technical_requirements 复合 PK（ADR-0025/ADR-0033）。 由
 * scripts/scaffold-entities.mjs 从 lab_dev 真库反推生成——纯 POJO 镜像， 手写层 @IdClass 见
 * io.xr.lab.platform.entity。
 */
public class InspectionTechnicalRequirementsId implements Serializable {

  private static final long serialVersionUID = 1L;

  private String inspectionObjectCode; // PK 列 inspection_object_code
  private String inspectionParameterCode; // PK 列 inspection_parameter_code
  private String judgmentStandardCode; // PK 列 judgment_standard_code
  private String brand; // PK 列 brand
  private String model; // PK 列 model
  private String spec; // PK 列 spec
  private String grade; // PK 列 grade
  private String sieve; // PK 列 sieve

  public InspectionTechnicalRequirementsId() {}

  public InspectionTechnicalRequirementsId(
      String inspectionObjectCode,
      String inspectionParameterCode,
      String judgmentStandardCode,
      String brand,
      String model,
      String spec,
      String grade,
      String sieve) {
    this.inspectionObjectCode = inspectionObjectCode;
    this.inspectionParameterCode = inspectionParameterCode;
    this.judgmentStandardCode = judgmentStandardCode;
    this.brand = brand;
    this.model = model;
    this.spec = spec;
    this.grade = grade;
    this.sieve = sieve;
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

  public String getJudgmentStandardCode() {
    return judgmentStandardCode;
  }

  public void setJudgmentStandardCode(String judgmentStandardCode) {
    this.judgmentStandardCode = judgmentStandardCode;
  }

  public String getBrand() {
    return brand;
  }

  public void setBrand(String brand) {
    this.brand = brand;
  }

  public String getModel() {
    return model;
  }

  public void setModel(String model) {
    this.model = model;
  }

  public String getSpec() {
    return spec;
  }

  public void setSpec(String spec) {
    this.spec = spec;
  }

  public String getGrade() {
    return grade;
  }

  public void setGrade(String grade) {
    this.grade = grade;
  }

  public String getSieve() {
    return sieve;
  }

  public void setSieve(String sieve) {
    this.sieve = sieve;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof InspectionTechnicalRequirementsId)) return false;
    InspectionTechnicalRequirementsId that = (InspectionTechnicalRequirementsId) o;
    return Objects.equals(inspectionObjectCode, that.inspectionObjectCode)
        && Objects.equals(inspectionParameterCode, that.inspectionParameterCode)
        && Objects.equals(judgmentStandardCode, that.judgmentStandardCode)
        && Objects.equals(brand, that.brand)
        && Objects.equals(model, that.model)
        && Objects.equals(spec, that.spec)
        && Objects.equals(grade, that.grade)
        && Objects.equals(sieve, that.sieve);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        inspectionObjectCode,
        inspectionParameterCode,
        judgmentStandardCode,
        brand,
        model,
        spec,
        grade,
        sieve);
  }
}
