package io.xr.lab.platform.entity;

import java.io.Serializable;
import java.util.Objects;

/**
 * inspection_technical_requirements 复合主键：object + parameter + judgmentStandard （V005）+ 变体族
 * brand/model/spec/grade/sieve（V020，账 11 收链 2026-11-18——DB PK 8 列，'' 哨兵=不限维度）。无
 * tenant_id（2026-11-09 人裁 tech_req 归全局共享——nextjs R6-3 同语义；2026-11-18 账 11 追补摘除）。
 *
 * <p>三键便利构造子默认变体族 ''：GET/PUT/DELETE 三键=精确命中 '' 行（现库变体行全 ''， 行级与族级语义等价；变体行族级语义无消费方，不顺手做）。
 */
public class TechnicalRequirementKey implements Serializable {

  private static final long serialVersionUID = 1L;

  private String inspectionObjectCode;

  private String inspectionParameterCode;

  private String judgmentStandardCode;

  private String brand = "";

  private String model = "";

  private String spec = "";

  private String grade = "";

  private String sieve = "";

  public TechnicalRequirementKey() {}

  public TechnicalRequirementKey(
      String inspectionObjectCode,
      String inspectionParameterCode,
      String judgmentStandardCode) {
    this(inspectionObjectCode, inspectionParameterCode, judgmentStandardCode, "", "", "", "", "");
  }

  public TechnicalRequirementKey(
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

  public void setInspectionObjectCode(String v) {
    this.inspectionObjectCode = v;
  }

  public String getInspectionParameterCode() {
    return inspectionParameterCode;
  }

  public void setInspectionParameterCode(String v) {
    this.inspectionParameterCode = v;
  }

  public String getJudgmentStandardCode() {
    return judgmentStandardCode;
  }

  public void setJudgmentStandardCode(String v) {
    this.judgmentStandardCode = v;
  }

  public String getBrand() {
    return brand;
  }

  public void setBrand(String v) {
    this.brand = v;
  }

  public String getModel() {
    return model;
  }

  public void setModel(String v) {
    this.model = v;
  }

  public String getSpec() {
    return spec;
  }

  public void setSpec(String v) {
    this.spec = v;
  }

  public String getGrade() {
    return grade;
  }

  public void setGrade(String v) {
    this.grade = v;
  }

  public String getSieve() {
    return sieve;
  }

  public void setSieve(String v) {
    this.sieve = v;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof TechnicalRequirementKey that)) {
      return false;
    }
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
