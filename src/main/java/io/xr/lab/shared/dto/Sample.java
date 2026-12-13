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

/** 样品（挂在接样单下，数据录入与检测记录的载体） */
@Schema(name = "Sample", description = "样品（挂在接样单下，数据录入与检测记录的载体）")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class Sample {

  private String id;

  private String tenantId;

  private String receiptId;

  private String sampleCode;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String sampleName;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String model;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String specification;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String grade;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String brand;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String manufacturer;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String structuralPart;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String representQuantity;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String sampleQuantity;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String batchNumber;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String supplyUnit;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String arrivalDate;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String samplingDate;

  private Map<String, String> ext = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String remark;

  private String createdAt;

  private String updatedAt;

  public Sample() {
    super();
  }

  /** Constructor with only required parameters */
  public Sample(
      String id,
      String tenantId,
      String receiptId,
      String sampleCode,
      Map<String, String> ext,
      String createdAt,
      String updatedAt) {
    this.id = id;
    this.tenantId = tenantId;
    this.receiptId = receiptId;
    this.sampleCode = sampleCode;
    this.ext = ext;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public Sample id(String id) {
    this.id = id;
    return this;
  }

  /**
   * 样品 ID
   *
   * @return id
   */
  @NotNull
  @Schema(name = "id", description = "样品 ID", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  @JsonProperty("id")
  public void setId(String id) {
    this.id = id;
  }

  public Sample tenantId(String tenantId) {
    this.tenantId = tenantId;
    return this;
  }

  /**
   * 租户 ID
   *
   * @return tenantId
   */
  @NotNull
  @Schema(name = "tenantId", description = "租户 ID", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("tenantId")
  public String getTenantId() {
    return tenantId;
  }

  @JsonProperty("tenantId")
  public void setTenantId(String tenantId) {
    this.tenantId = tenantId;
  }

  public Sample receiptId(String receiptId) {
    this.receiptId = receiptId;
    return this;
  }

  /**
   * 所属接样单 ID（逻辑 FK → sample_receipts）
   *
   * @return receiptId
   */
  @NotNull
  @Schema(
      name = "receiptId",
      description = "所属接样单 ID（逻辑 FK → sample_receipts）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("receiptId")
  public String getReceiptId() {
    return receiptId;
  }

  @JsonProperty("receiptId")
  public void setReceiptId(String receiptId) {
    this.receiptId = receiptId;
  }

  public Sample sampleCode(String sampleCode) {
    this.sampleCode = sampleCode;
    return this;
  }

  /**
   * 样品编号（业务唯一标识，如 YP-2026-0001）
   *
   * @return sampleCode
   */
  @NotNull
  @Schema(
      name = "sampleCode",
      description = "样品编号（业务唯一标识，如 YP-2026-0001）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("sampleCode")
  public String getSampleCode() {
    return sampleCode;
  }

  @JsonProperty("sampleCode")
  public void setSampleCode(String sampleCode) {
    this.sampleCode = sampleCode;
  }

  public Sample sampleName(@Nullable String sampleName) {
    this.sampleName = sampleName;
    return this;
  }

  /**
   * 样品名称
   *
   * @return sampleName
   */
  @Schema(
      name = "sampleName",
      description = "样品名称",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("sampleName")
  public @Nullable String getSampleName() {
    return sampleName;
  }

  @JsonProperty("sampleName")
  public void setSampleName(@Nullable String sampleName) {
    this.sampleName = sampleName;
  }

  public Sample model(@Nullable String model) {
    this.model = model;
    return this;
  }

  /**
   * 型号（逻辑引用 M04 检测字典型号码表，不强制）
   *
   * @return model
   */
  @Schema(
      name = "model",
      description = "型号（逻辑引用 M04 检测字典型号码表，不强制）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("model")
  public @Nullable String getModel() {
    return model;
  }

  @JsonProperty("model")
  public void setModel(@Nullable String model) {
    this.model = model;
  }

  public Sample specification(@Nullable String specification) {
    this.specification = specification;
    return this;
  }

  /**
   * 规格（逻辑引用 M04 规格码表）
   *
   * @return specification
   */
  @Schema(
      name = "specification",
      description = "规格（逻辑引用 M04 规格码表）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("specification")
  public @Nullable String getSpecification() {
    return specification;
  }

  @JsonProperty("specification")
  public void setSpecification(@Nullable String specification) {
    this.specification = specification;
  }

  public Sample grade(@Nullable String grade) {
    this.grade = grade;
    return this;
  }

  /**
   * 等级（逻辑引用 M04 等级码表）
   *
   * @return grade
   */
  @Schema(
      name = "grade",
      description = "等级（逻辑引用 M04 等级码表）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("grade")
  public @Nullable String getGrade() {
    return grade;
  }

  @JsonProperty("grade")
  public void setGrade(@Nullable String grade) {
    this.grade = grade;
  }

  public Sample brand(@Nullable String brand) {
    this.brand = brand;
    return this;
  }

  /**
   * 品牌（逻辑引用 M04 品牌码表）
   *
   * @return brand
   */
  @Schema(
      name = "brand",
      description = "品牌（逻辑引用 M04 品牌码表）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("brand")
  public @Nullable String getBrand() {
    return brand;
  }

  @JsonProperty("brand")
  public void setBrand(@Nullable String brand) {
    this.brand = brand;
  }

  public Sample manufacturer(@Nullable String manufacturer) {
    this.manufacturer = manufacturer;
    return this;
  }

  /**
   * 生产单位
   *
   * @return manufacturer
   */
  @Schema(
      name = "manufacturer",
      description = "生产单位",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("manufacturer")
  public @Nullable String getManufacturer() {
    return manufacturer;
  }

  @JsonProperty("manufacturer")
  public void setManufacturer(@Nullable String manufacturer) {
    this.manufacturer = manufacturer;
  }

  public Sample structuralPart(@Nullable String structuralPart) {
    this.structuralPart = structuralPart;
    return this;
  }

  /**
   * 结构部位
   *
   * @return structuralPart
   */
  @Schema(
      name = "structuralPart",
      description = "结构部位",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("structuralPart")
  public @Nullable String getStructuralPart() {
    return structuralPart;
  }

  @JsonProperty("structuralPart")
  public void setStructuralPart(@Nullable String structuralPart) {
    this.structuralPart = structuralPart;
  }

  public Sample representQuantity(@Nullable String representQuantity) {
    this.representQuantity = representQuantity;
    return this;
  }

  /**
   * 代表数量（该样品代表的工程量，如 250 m³）
   *
   * @return representQuantity
   */
  @Schema(
      name = "representQuantity",
      description = "代表数量（该样品代表的工程量，如 250 m³）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("representQuantity")
  public @Nullable String getRepresentQuantity() {
    return representQuantity;
  }

  @JsonProperty("representQuantity")
  public void setRepresentQuantity(@Nullable String representQuantity) {
    this.representQuantity = representQuantity;
  }

  public Sample sampleQuantity(@Nullable String sampleQuantity) {
    this.sampleQuantity = sampleQuantity;
    return this;
  }

  /**
   * 样品数量
   *
   * @return sampleQuantity
   */
  @Schema(
      name = "sampleQuantity",
      description = "样品数量",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("sampleQuantity")
  public @Nullable String getSampleQuantity() {
    return sampleQuantity;
  }

  @JsonProperty("sampleQuantity")
  public void setSampleQuantity(@Nullable String sampleQuantity) {
    this.sampleQuantity = sampleQuantity;
  }

  public Sample batchNumber(@Nullable String batchNumber) {
    this.batchNumber = batchNumber;
    return this;
  }

  /**
   * 批号
   *
   * @return batchNumber
   */
  @Schema(name = "batchNumber", description = "批号", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("batchNumber")
  public @Nullable String getBatchNumber() {
    return batchNumber;
  }

  @JsonProperty("batchNumber")
  public void setBatchNumber(@Nullable String batchNumber) {
    this.batchNumber = batchNumber;
  }

  public Sample supplyUnit(@Nullable String supplyUnit) {
    this.supplyUnit = supplyUnit;
    return this;
  }

  /**
   * 供应单位
   *
   * @return supplyUnit
   */
  @Schema(
      name = "supplyUnit",
      description = "供应单位",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("supplyUnit")
  public @Nullable String getSupplyUnit() {
    return supplyUnit;
  }

  @JsonProperty("supplyUnit")
  public void setSupplyUnit(@Nullable String supplyUnit) {
    this.supplyUnit = supplyUnit;
  }

  public Sample arrivalDate(@Nullable String arrivalDate) {
    this.arrivalDate = arrivalDate;
    return this;
  }

  /**
   * 进场日期
   *
   * @return arrivalDate
   */
  @Schema(
      name = "arrivalDate",
      description = "进场日期",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("arrivalDate")
  public @Nullable String getArrivalDate() {
    return arrivalDate;
  }

  @JsonProperty("arrivalDate")
  public void setArrivalDate(@Nullable String arrivalDate) {
    this.arrivalDate = arrivalDate;
  }

  public Sample samplingDate(@Nullable String samplingDate) {
    this.samplingDate = samplingDate;
    return this;
  }

  /**
   * 取样日期
   *
   * @return samplingDate
   */
  @Schema(
      name = "samplingDate",
      description = "取样日期",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("samplingDate")
  public @Nullable String getSamplingDate() {
    return samplingDate;
  }

  @JsonProperty("samplingDate")
  public void setSamplingDate(@Nullable String samplingDate) {
    this.samplingDate = samplingDate;
  }

  public Sample ext(Map<String, String> ext) {
    this.ext = ext;
    return this;
  }

  public Sample putExtItem(String key, String extItem) {
    if (this.ext == null) {
      this.ext = new HashMap<>();
    }
    this.ext.put(key, extItem);
    return this;
  }

  /**
   * 扩展属性（jsonb；报告名称级界面 ReportNameInterface 采集面落此）
   *
   * @return ext
   */
  @NotNull
  @Schema(
      name = "ext",
      description = "扩展属性（jsonb；报告名称级界面 ReportNameInterface 采集面落此）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("ext")
  public Map<String, String> getExt() {
    return ext;
  }

  @JsonProperty("ext")
  public void setExt(Map<String, String> ext) {
    this.ext = ext;
  }

  public Sample remark(@Nullable String remark) {
    this.remark = remark;
    return this;
  }

  /**
   * 备注
   *
   * @return remark
   */
  @Schema(name = "remark", description = "备注", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("remark")
  public @Nullable String getRemark() {
    return remark;
  }

  @JsonProperty("remark")
  public void setRemark(@Nullable String remark) {
    this.remark = remark;
  }

  public Sample createdAt(String createdAt) {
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

  public Sample updatedAt(String updatedAt) {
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
    Sample sample = (Sample) o;
    return Objects.equals(this.id, sample.id)
        && Objects.equals(this.tenantId, sample.tenantId)
        && Objects.equals(this.receiptId, sample.receiptId)
        && Objects.equals(this.sampleCode, sample.sampleCode)
        && Objects.equals(this.sampleName, sample.sampleName)
        && Objects.equals(this.model, sample.model)
        && Objects.equals(this.specification, sample.specification)
        && Objects.equals(this.grade, sample.grade)
        && Objects.equals(this.brand, sample.brand)
        && Objects.equals(this.manufacturer, sample.manufacturer)
        && Objects.equals(this.structuralPart, sample.structuralPart)
        && Objects.equals(this.representQuantity, sample.representQuantity)
        && Objects.equals(this.sampleQuantity, sample.sampleQuantity)
        && Objects.equals(this.batchNumber, sample.batchNumber)
        && Objects.equals(this.supplyUnit, sample.supplyUnit)
        && Objects.equals(this.arrivalDate, sample.arrivalDate)
        && Objects.equals(this.samplingDate, sample.samplingDate)
        && Objects.equals(this.ext, sample.ext)
        && Objects.equals(this.remark, sample.remark)
        && Objects.equals(this.createdAt, sample.createdAt)
        && Objects.equals(this.updatedAt, sample.updatedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        id,
        tenantId,
        receiptId,
        sampleCode,
        sampleName,
        model,
        specification,
        grade,
        brand,
        manufacturer,
        structuralPart,
        representQuantity,
        sampleQuantity,
        batchNumber,
        supplyUnit,
        arrivalDate,
        samplingDate,
        ext,
        remark,
        createdAt,
        updatedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Sample {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    tenantId: ").append(toIndentedString(tenantId)).append("\n");
    sb.append("    receiptId: ").append(toIndentedString(receiptId)).append("\n");
    sb.append("    sampleCode: ").append(toIndentedString(sampleCode)).append("\n");
    sb.append("    sampleName: ").append(toIndentedString(sampleName)).append("\n");
    sb.append("    model: ").append(toIndentedString(model)).append("\n");
    sb.append("    specification: ").append(toIndentedString(specification)).append("\n");
    sb.append("    grade: ").append(toIndentedString(grade)).append("\n");
    sb.append("    brand: ").append(toIndentedString(brand)).append("\n");
    sb.append("    manufacturer: ").append(toIndentedString(manufacturer)).append("\n");
    sb.append("    structuralPart: ").append(toIndentedString(structuralPart)).append("\n");
    sb.append("    representQuantity: ").append(toIndentedString(representQuantity)).append("\n");
    sb.append("    sampleQuantity: ").append(toIndentedString(sampleQuantity)).append("\n");
    sb.append("    batchNumber: ").append(toIndentedString(batchNumber)).append("\n");
    sb.append("    supplyUnit: ").append(toIndentedString(supplyUnit)).append("\n");
    sb.append("    arrivalDate: ").append(toIndentedString(arrivalDate)).append("\n");
    sb.append("    samplingDate: ").append(toIndentedString(samplingDate)).append("\n");
    sb.append("    ext: ").append(toIndentedString(ext)).append("\n");
    sb.append("    remark: ").append(toIndentedString(remark)).append("\n");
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
