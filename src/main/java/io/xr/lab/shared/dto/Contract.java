package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** 检测委托合同（M02 委托登记主实体） */
@Schema(name = "Contract", description = "检测委托合同（M02 委托登记主实体）")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class Contract {

  private String id;

  private String tenantId;

  private String contractCode;

  private String clientUnit;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> clientUnitI18n = new HashMap<>();

  private String projectName;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> projectNameI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String projectLocation;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> projectLocationI18n = new HashMap<>();

  private String constructionUnit;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> constructionUnitI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String inspectionSpecialtyCode;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String buildingUnit;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> buildingUnitI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String supervisorUnit;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> supervisorUnitI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String inspectionPerson;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> inspectionPersonI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String inspectionPhone;

  private String witnessUnit;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> witnessUnitI18n = new HashMap<>();

  private String witness;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> witnessI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String witnessPhone;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String contactPerson;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> contactPersonI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String contactPhone;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String entrustedDate;

  private ContractStatus status;

  private String createdAt;

  private String updatedAt;

  public Contract() {
    super();
  }

  /** Constructor with only required parameters */
  public Contract(
      String id,
      String tenantId,
      String contractCode,
      String clientUnit,
      String projectName,
      String constructionUnit,
      String witnessUnit,
      String witness,
      ContractStatus status,
      String createdAt,
      String updatedAt) {
    this.id = id;
    this.tenantId = tenantId;
    this.contractCode = contractCode;
    this.clientUnit = clientUnit;
    this.projectName = projectName;
    this.constructionUnit = constructionUnit;
    this.witnessUnit = witnessUnit;
    this.witness = witness;
    this.status = status;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public Contract id(String id) {
    this.id = id;
    return this;
  }

  /**
   * 合同 ID
   *
   * @return id
   */
  @NotNull
  @Schema(name = "id", description = "合同 ID", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  @JsonProperty("id")
  public void setId(String id) {
    this.id = id;
  }

  public Contract tenantId(String tenantId) {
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

  public Contract contractCode(String contractCode) {
    this.contractCode = contractCode;
    return this;
  }

  /**
   * 合同编号
   *
   * @return contractCode
   */
  @NotNull
  @Schema(name = "contractCode", description = "合同编号", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("contractCode")
  public String getContractCode() {
    return contractCode;
  }

  @JsonProperty("contractCode")
  public void setContractCode(String contractCode) {
    this.contractCode = contractCode;
  }

  public Contract clientUnit(String clientUnit) {
    this.clientUnit = clientUnit;
    return this;
  }

  /**
   * 委托单位
   *
   * @return clientUnit
   */
  @NotNull
  @Schema(name = "clientUnit", description = "委托单位", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("clientUnit")
  public String getClientUnit() {
    return clientUnit;
  }

  @JsonProperty("clientUnit")
  public void setClientUnit(String clientUnit) {
    this.clientUnit = clientUnit;
  }

  public Contract clientUnitI18n(Map<String, String> clientUnitI18n) {
    this.clientUnitI18n = clientUnitI18n;
    return this;
  }

  public Contract putClientUnitI18nItem(String key, String clientUnitI18nItem) {
    if (this.clientUnitI18n == null) {
      this.clientUnitI18n = new HashMap<>();
    }
    this.clientUnitI18n.put(key, clientUnitI18nItem);
    return this;
  }

  /**
   * 委托单位五语孪生（refdata-i18n ①数据孪生：键=locale（en/zh-TW/ja/de/es），值=译文；可空=未灌译文回落基列）
   *
   * @return clientUnitI18n
   */
  @Schema(
      name = "clientUnitI18n",
      description = "委托单位五语孪生（refdata-i18n ①数据孪生：键=locale（en/zh-TW/ja/de/es），值=译文；可空=未灌译文回落基列）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("clientUnitI18n")
  public Map<String, String> getClientUnitI18n() {
    return clientUnitI18n;
  }

  @JsonProperty("clientUnitI18n")
  public void setClientUnitI18n(Map<String, String> clientUnitI18n) {
    this.clientUnitI18n = clientUnitI18n;
  }

  public Contract projectName(String projectName) {
    this.projectName = projectName;
    return this;
  }

  /**
   * 工程名称
   *
   * @return projectName
   */
  @NotNull
  @Schema(name = "projectName", description = "工程名称", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("projectName")
  public String getProjectName() {
    return projectName;
  }

  @JsonProperty("projectName")
  public void setProjectName(String projectName) {
    this.projectName = projectName;
  }

  public Contract projectNameI18n(Map<String, String> projectNameI18n) {
    this.projectNameI18n = projectNameI18n;
    return this;
  }

  public Contract putProjectNameI18nItem(String key, String projectNameI18nItem) {
    if (this.projectNameI18n == null) {
      this.projectNameI18n = new HashMap<>();
    }
    this.projectNameI18n.put(key, projectNameI18nItem);
    return this;
  }

  /**
   * 工程名称五语孪生（refdata-i18n ①）
   *
   * @return projectNameI18n
   */
  @Schema(
      name = "projectNameI18n",
      description = "工程名称五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("projectNameI18n")
  public Map<String, String> getProjectNameI18n() {
    return projectNameI18n;
  }

  @JsonProperty("projectNameI18n")
  public void setProjectNameI18n(Map<String, String> projectNameI18n) {
    this.projectNameI18n = projectNameI18n;
  }

  public Contract projectLocation(@Nullable String projectLocation) {
    this.projectLocation = projectLocation;
    return this;
  }

  /**
   * 工程地点
   *
   * @return projectLocation
   */
  @Schema(
      name = "projectLocation",
      description = "工程地点",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("projectLocation")
  public @Nullable String getProjectLocation() {
    return projectLocation;
  }

  @JsonProperty("projectLocation")
  public void setProjectLocation(@Nullable String projectLocation) {
    this.projectLocation = projectLocation;
  }

  public Contract projectLocationI18n(Map<String, String> projectLocationI18n) {
    this.projectLocationI18n = projectLocationI18n;
    return this;
  }

  public Contract putProjectLocationI18nItem(String key, String projectLocationI18nItem) {
    if (this.projectLocationI18n == null) {
      this.projectLocationI18n = new HashMap<>();
    }
    this.projectLocationI18n.put(key, projectLocationI18nItem);
    return this;
  }

  /**
   * 工程地点五语孪生（refdata-i18n ①）
   *
   * @return projectLocationI18n
   */
  @Schema(
      name = "projectLocationI18n",
      description = "工程地点五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("projectLocationI18n")
  public Map<String, String> getProjectLocationI18n() {
    return projectLocationI18n;
  }

  @JsonProperty("projectLocationI18n")
  public void setProjectLocationI18n(Map<String, String> projectLocationI18n) {
    this.projectLocationI18n = projectLocationI18n;
  }

  public Contract constructionUnit(String constructionUnit) {
    this.constructionUnit = constructionUnit;
    return this;
  }

  /**
   * 施工单位
   *
   * @return constructionUnit
   */
  @NotNull
  @Schema(
      name = "constructionUnit",
      description = "施工单位",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("constructionUnit")
  public String getConstructionUnit() {
    return constructionUnit;
  }

  @JsonProperty("constructionUnit")
  public void setConstructionUnit(String constructionUnit) {
    this.constructionUnit = constructionUnit;
  }

  public Contract constructionUnitI18n(Map<String, String> constructionUnitI18n) {
    this.constructionUnitI18n = constructionUnitI18n;
    return this;
  }

  public Contract putConstructionUnitI18nItem(String key, String constructionUnitI18nItem) {
    if (this.constructionUnitI18n == null) {
      this.constructionUnitI18n = new HashMap<>();
    }
    this.constructionUnitI18n.put(key, constructionUnitI18nItem);
    return this;
  }

  /**
   * 施工单位五语孪生（refdata-i18n ①）
   *
   * @return constructionUnitI18n
   */
  @Schema(
      name = "constructionUnitI18n",
      description = "施工单位五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("constructionUnitI18n")
  public Map<String, String> getConstructionUnitI18n() {
    return constructionUnitI18n;
  }

  @JsonProperty("constructionUnitI18n")
  public void setConstructionUnitI18n(Map<String, String> constructionUnitI18n) {
    this.constructionUnitI18n = constructionUnitI18n;
  }

  public Contract inspectionSpecialtyCode(@Nullable String inspectionSpecialtyCode) {
    this.inspectionSpecialtyCode = inspectionSpecialtyCode;
    return this;
  }

  /**
   * 检测专项 code（逻辑引用 M06 检测专项，不强制）
   *
   * @return inspectionSpecialtyCode
   */
  @Schema(
      name = "inspectionSpecialtyCode",
      description = "检测专项 code（逻辑引用 M06 检测专项，不强制）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("inspectionSpecialtyCode")
  public @Nullable String getInspectionSpecialtyCode() {
    return inspectionSpecialtyCode;
  }

  @JsonProperty("inspectionSpecialtyCode")
  public void setInspectionSpecialtyCode(@Nullable String inspectionSpecialtyCode) {
    this.inspectionSpecialtyCode = inspectionSpecialtyCode;
  }

  public Contract buildingUnit(@Nullable String buildingUnit) {
    this.buildingUnit = buildingUnit;
    return this;
  }

  /**
   * 建设单位
   *
   * @return buildingUnit
   */
  @Schema(
      name = "buildingUnit",
      description = "建设单位",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("buildingUnit")
  public @Nullable String getBuildingUnit() {
    return buildingUnit;
  }

  @JsonProperty("buildingUnit")
  public void setBuildingUnit(@Nullable String buildingUnit) {
    this.buildingUnit = buildingUnit;
  }

  public Contract buildingUnitI18n(Map<String, String> buildingUnitI18n) {
    this.buildingUnitI18n = buildingUnitI18n;
    return this;
  }

  public Contract putBuildingUnitI18nItem(String key, String buildingUnitI18nItem) {
    if (this.buildingUnitI18n == null) {
      this.buildingUnitI18n = new HashMap<>();
    }
    this.buildingUnitI18n.put(key, buildingUnitI18nItem);
    return this;
  }

  /**
   * 建设单位五语孪生（refdata-i18n ①）
   *
   * @return buildingUnitI18n
   */
  @Schema(
      name = "buildingUnitI18n",
      description = "建设单位五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("buildingUnitI18n")
  public Map<String, String> getBuildingUnitI18n() {
    return buildingUnitI18n;
  }

  @JsonProperty("buildingUnitI18n")
  public void setBuildingUnitI18n(Map<String, String> buildingUnitI18n) {
    this.buildingUnitI18n = buildingUnitI18n;
  }

  public Contract supervisorUnit(@Nullable String supervisorUnit) {
    this.supervisorUnit = supervisorUnit;
    return this;
  }

  /**
   * 监理单位
   *
   * @return supervisorUnit
   */
  @Schema(
      name = "supervisorUnit",
      description = "监理单位",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("supervisorUnit")
  public @Nullable String getSupervisorUnit() {
    return supervisorUnit;
  }

  @JsonProperty("supervisorUnit")
  public void setSupervisorUnit(@Nullable String supervisorUnit) {
    this.supervisorUnit = supervisorUnit;
  }

  public Contract supervisorUnitI18n(Map<String, String> supervisorUnitI18n) {
    this.supervisorUnitI18n = supervisorUnitI18n;
    return this;
  }

  public Contract putSupervisorUnitI18nItem(String key, String supervisorUnitI18nItem) {
    if (this.supervisorUnitI18n == null) {
      this.supervisorUnitI18n = new HashMap<>();
    }
    this.supervisorUnitI18n.put(key, supervisorUnitI18nItem);
    return this;
  }

  /**
   * 监理单位五语孪生（refdata-i18n ①）
   *
   * @return supervisorUnitI18n
   */
  @Schema(
      name = "supervisorUnitI18n",
      description = "监理单位五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("supervisorUnitI18n")
  public Map<String, String> getSupervisorUnitI18n() {
    return supervisorUnitI18n;
  }

  @JsonProperty("supervisorUnitI18n")
  public void setSupervisorUnitI18n(Map<String, String> supervisorUnitI18n) {
    this.supervisorUnitI18n = supervisorUnitI18n;
  }

  public Contract inspectionPerson(@Nullable String inspectionPerson) {
    this.inspectionPerson = inspectionPerson;
    return this;
  }

  /**
   * 送样人员
   *
   * @return inspectionPerson
   */
  @Schema(
      name = "inspectionPerson",
      description = "送样人员",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("inspectionPerson")
  public @Nullable String getInspectionPerson() {
    return inspectionPerson;
  }

  @JsonProperty("inspectionPerson")
  public void setInspectionPerson(@Nullable String inspectionPerson) {
    this.inspectionPerson = inspectionPerson;
  }

  public Contract inspectionPersonI18n(Map<String, String> inspectionPersonI18n) {
    this.inspectionPersonI18n = inspectionPersonI18n;
    return this;
  }

  public Contract putInspectionPersonI18nItem(String key, String inspectionPersonI18nItem) {
    if (this.inspectionPersonI18n == null) {
      this.inspectionPersonI18n = new HashMap<>();
    }
    this.inspectionPersonI18n.put(key, inspectionPersonI18nItem);
    return this;
  }

  /**
   * 送样人员五语孪生（refdata-i18n ①）
   *
   * @return inspectionPersonI18n
   */
  @Schema(
      name = "inspectionPersonI18n",
      description = "送样人员五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("inspectionPersonI18n")
  public Map<String, String> getInspectionPersonI18n() {
    return inspectionPersonI18n;
  }

  @JsonProperty("inspectionPersonI18n")
  public void setInspectionPersonI18n(Map<String, String> inspectionPersonI18n) {
    this.inspectionPersonI18n = inspectionPersonI18n;
  }

  public Contract inspectionPhone(@Nullable String inspectionPhone) {
    this.inspectionPhone = inspectionPhone;
    return this;
  }

  /**
   * 送样人员电话
   *
   * @return inspectionPhone
   */
  @Schema(
      name = "inspectionPhone",
      description = "送样人员电话",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("inspectionPhone")
  public @Nullable String getInspectionPhone() {
    return inspectionPhone;
  }

  @JsonProperty("inspectionPhone")
  public void setInspectionPhone(@Nullable String inspectionPhone) {
    this.inspectionPhone = inspectionPhone;
  }

  public Contract witnessUnit(String witnessUnit) {
    this.witnessUnit = witnessUnit;
    return this;
  }

  /**
   * 见证单位
   *
   * @return witnessUnit
   */
  @NotNull
  @Schema(name = "witnessUnit", description = "见证单位", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("witnessUnit")
  public String getWitnessUnit() {
    return witnessUnit;
  }

  @JsonProperty("witnessUnit")
  public void setWitnessUnit(String witnessUnit) {
    this.witnessUnit = witnessUnit;
  }

  public Contract witnessUnitI18n(Map<String, String> witnessUnitI18n) {
    this.witnessUnitI18n = witnessUnitI18n;
    return this;
  }

  public Contract putWitnessUnitI18nItem(String key, String witnessUnitI18nItem) {
    if (this.witnessUnitI18n == null) {
      this.witnessUnitI18n = new HashMap<>();
    }
    this.witnessUnitI18n.put(key, witnessUnitI18nItem);
    return this;
  }

  /**
   * 见证单位五语孪生（refdata-i18n ①）
   *
   * @return witnessUnitI18n
   */
  @Schema(
      name = "witnessUnitI18n",
      description = "见证单位五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("witnessUnitI18n")
  public Map<String, String> getWitnessUnitI18n() {
    return witnessUnitI18n;
  }

  @JsonProperty("witnessUnitI18n")
  public void setWitnessUnitI18n(Map<String, String> witnessUnitI18n) {
    this.witnessUnitI18n = witnessUnitI18n;
  }

  public Contract witness(String witness) {
    this.witness = witness;
    return this;
  }

  /**
   * 见证人
   *
   * @return witness
   */
  @NotNull
  @Schema(name = "witness", description = "见证人", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("witness")
  public String getWitness() {
    return witness;
  }

  @JsonProperty("witness")
  public void setWitness(String witness) {
    this.witness = witness;
  }

  public Contract witnessI18n(Map<String, String> witnessI18n) {
    this.witnessI18n = witnessI18n;
    return this;
  }

  public Contract putWitnessI18nItem(String key, String witnessI18nItem) {
    if (this.witnessI18n == null) {
      this.witnessI18n = new HashMap<>();
    }
    this.witnessI18n.put(key, witnessI18nItem);
    return this;
  }

  /**
   * 见证人五语孪生（refdata-i18n ①）
   *
   * @return witnessI18n
   */
  @Schema(
      name = "witnessI18n",
      description = "见证人五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("witnessI18n")
  public Map<String, String> getWitnessI18n() {
    return witnessI18n;
  }

  @JsonProperty("witnessI18n")
  public void setWitnessI18n(Map<String, String> witnessI18n) {
    this.witnessI18n = witnessI18n;
  }

  public Contract witnessPhone(@Nullable String witnessPhone) {
    this.witnessPhone = witnessPhone;
    return this;
  }

  /**
   * 见证人电话
   *
   * @return witnessPhone
   */
  @Schema(
      name = "witnessPhone",
      description = "见证人电话",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("witnessPhone")
  public @Nullable String getWitnessPhone() {
    return witnessPhone;
  }

  @JsonProperty("witnessPhone")
  public void setWitnessPhone(@Nullable String witnessPhone) {
    this.witnessPhone = witnessPhone;
  }

  public Contract contactPerson(@Nullable String contactPerson) {
    this.contactPerson = contactPerson;
    return this;
  }

  /**
   * 联系人
   *
   * @return contactPerson
   */
  @Schema(
      name = "contactPerson",
      description = "联系人",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("contactPerson")
  public @Nullable String getContactPerson() {
    return contactPerson;
  }

  @JsonProperty("contactPerson")
  public void setContactPerson(@Nullable String contactPerson) {
    this.contactPerson = contactPerson;
  }

  public Contract contactPersonI18n(Map<String, String> contactPersonI18n) {
    this.contactPersonI18n = contactPersonI18n;
    return this;
  }

  public Contract putContactPersonI18nItem(String key, String contactPersonI18nItem) {
    if (this.contactPersonI18n == null) {
      this.contactPersonI18n = new HashMap<>();
    }
    this.contactPersonI18n.put(key, contactPersonI18nItem);
    return this;
  }

  /**
   * 联系人五语孪生（refdata-i18n ①）
   *
   * @return contactPersonI18n
   */
  @Schema(
      name = "contactPersonI18n",
      description = "联系人五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("contactPersonI18n")
  public Map<String, String> getContactPersonI18n() {
    return contactPersonI18n;
  }

  @JsonProperty("contactPersonI18n")
  public void setContactPersonI18n(Map<String, String> contactPersonI18n) {
    this.contactPersonI18n = contactPersonI18n;
  }

  public Contract contactPhone(@Nullable String contactPhone) {
    this.contactPhone = contactPhone;
    return this;
  }

  /**
   * 联系电话
   *
   * @return contactPhone
   */
  @Schema(
      name = "contactPhone",
      description = "联系电话",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("contactPhone")
  public @Nullable String getContactPhone() {
    return contactPhone;
  }

  @JsonProperty("contactPhone")
  public void setContactPhone(@Nullable String contactPhone) {
    this.contactPhone = contactPhone;
  }

  public Contract entrustedDate(@Nullable String entrustedDate) {
    this.entrustedDate = entrustedDate;
    return this;
  }

  /**
   * 签订日期
   *
   * @return entrustedDate
   */
  @Schema(
      name = "entrustedDate",
      description = "签订日期",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("entrustedDate")
  public @Nullable String getEntrustedDate() {
    return entrustedDate;
  }

  @JsonProperty("entrustedDate")
  public void setEntrustedDate(@Nullable String entrustedDate) {
    this.entrustedDate = entrustedDate;
  }

  public Contract status(ContractStatus status) {
    this.status = status;
    return this;
  }

  /**
   * 合同状态
   *
   * @return status
   */
  @NotNull
  @Valid
  @Schema(name = "status", description = "合同状态", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("status")
  public ContractStatus getStatus() {
    return status;
  }

  @JsonProperty("status")
  public void setStatus(ContractStatus status) {
    this.status = status;
  }

  public Contract createdAt(String createdAt) {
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

  public Contract updatedAt(String updatedAt) {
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
    Contract contract = (Contract) o;
    return Objects.equals(this.id, contract.id)
        && Objects.equals(this.tenantId, contract.tenantId)
        && Objects.equals(this.contractCode, contract.contractCode)
        && Objects.equals(this.clientUnit, contract.clientUnit)
        && Objects.equals(this.clientUnitI18n, contract.clientUnitI18n)
        && Objects.equals(this.projectName, contract.projectName)
        && Objects.equals(this.projectNameI18n, contract.projectNameI18n)
        && Objects.equals(this.projectLocation, contract.projectLocation)
        && Objects.equals(this.projectLocationI18n, contract.projectLocationI18n)
        && Objects.equals(this.constructionUnit, contract.constructionUnit)
        && Objects.equals(this.constructionUnitI18n, contract.constructionUnitI18n)
        && Objects.equals(this.inspectionSpecialtyCode, contract.inspectionSpecialtyCode)
        && Objects.equals(this.buildingUnit, contract.buildingUnit)
        && Objects.equals(this.buildingUnitI18n, contract.buildingUnitI18n)
        && Objects.equals(this.supervisorUnit, contract.supervisorUnit)
        && Objects.equals(this.supervisorUnitI18n, contract.supervisorUnitI18n)
        && Objects.equals(this.inspectionPerson, contract.inspectionPerson)
        && Objects.equals(this.inspectionPersonI18n, contract.inspectionPersonI18n)
        && Objects.equals(this.inspectionPhone, contract.inspectionPhone)
        && Objects.equals(this.witnessUnit, contract.witnessUnit)
        && Objects.equals(this.witnessUnitI18n, contract.witnessUnitI18n)
        && Objects.equals(this.witness, contract.witness)
        && Objects.equals(this.witnessI18n, contract.witnessI18n)
        && Objects.equals(this.witnessPhone, contract.witnessPhone)
        && Objects.equals(this.contactPerson, contract.contactPerson)
        && Objects.equals(this.contactPersonI18n, contract.contactPersonI18n)
        && Objects.equals(this.contactPhone, contract.contactPhone)
        && Objects.equals(this.entrustedDate, contract.entrustedDate)
        && Objects.equals(this.status, contract.status)
        && Objects.equals(this.createdAt, contract.createdAt)
        && Objects.equals(this.updatedAt, contract.updatedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        id,
        tenantId,
        contractCode,
        clientUnit,
        clientUnitI18n,
        projectName,
        projectNameI18n,
        projectLocation,
        projectLocationI18n,
        constructionUnit,
        constructionUnitI18n,
        inspectionSpecialtyCode,
        buildingUnit,
        buildingUnitI18n,
        supervisorUnit,
        supervisorUnitI18n,
        inspectionPerson,
        inspectionPersonI18n,
        inspectionPhone,
        witnessUnit,
        witnessUnitI18n,
        witness,
        witnessI18n,
        witnessPhone,
        contactPerson,
        contactPersonI18n,
        contactPhone,
        entrustedDate,
        status,
        createdAt,
        updatedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Contract {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    tenantId: ").append(toIndentedString(tenantId)).append("\n");
    sb.append("    contractCode: ").append(toIndentedString(contractCode)).append("\n");
    sb.append("    clientUnit: ").append(toIndentedString(clientUnit)).append("\n");
    sb.append("    clientUnitI18n: ").append(toIndentedString(clientUnitI18n)).append("\n");
    sb.append("    projectName: ").append(toIndentedString(projectName)).append("\n");
    sb.append("    projectNameI18n: ").append(toIndentedString(projectNameI18n)).append("\n");
    sb.append("    projectLocation: ").append(toIndentedString(projectLocation)).append("\n");
    sb.append("    projectLocationI18n: ")
        .append(toIndentedString(projectLocationI18n))
        .append("\n");
    sb.append("    constructionUnit: ").append(toIndentedString(constructionUnit)).append("\n");
    sb.append("    constructionUnitI18n: ")
        .append(toIndentedString(constructionUnitI18n))
        .append("\n");
    sb.append("    inspectionSpecialtyCode: ")
        .append(toIndentedString(inspectionSpecialtyCode))
        .append("\n");
    sb.append("    buildingUnit: ").append(toIndentedString(buildingUnit)).append("\n");
    sb.append("    buildingUnitI18n: ").append(toIndentedString(buildingUnitI18n)).append("\n");
    sb.append("    supervisorUnit: ").append(toIndentedString(supervisorUnit)).append("\n");
    sb.append("    supervisorUnitI18n: ").append(toIndentedString(supervisorUnitI18n)).append("\n");
    sb.append("    inspectionPerson: ").append(toIndentedString(inspectionPerson)).append("\n");
    sb.append("    inspectionPersonI18n: ")
        .append(toIndentedString(inspectionPersonI18n))
        .append("\n");
    sb.append("    inspectionPhone: ").append(toIndentedString(inspectionPhone)).append("\n");
    sb.append("    witnessUnit: ").append(toIndentedString(witnessUnit)).append("\n");
    sb.append("    witnessUnitI18n: ").append(toIndentedString(witnessUnitI18n)).append("\n");
    sb.append("    witness: ").append(toIndentedString(witness)).append("\n");
    sb.append("    witnessI18n: ").append(toIndentedString(witnessI18n)).append("\n");
    sb.append("    witnessPhone: ").append(toIndentedString(witnessPhone)).append("\n");
    sb.append("    contactPerson: ").append(toIndentedString(contactPerson)).append("\n");
    sb.append("    contactPersonI18n: ").append(toIndentedString(contactPersonI18n)).append("\n");
    sb.append("    contactPhone: ").append(toIndentedString(contactPhone)).append("\n");
    sb.append("    entrustedDate: ").append(toIndentedString(entrustedDate)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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
