package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** 接样单（M03 流程主实体，试验流程 8 阶段状态机 + 报告字段并入） */
@Schema(name = "SampleReceipt", description = "接样单（M03 流程主实体，试验流程 8 阶段状态机 + 报告字段并入）")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class SampleReceipt {

  private String id;

  private String tenantId;

  private String contractId;

  private String commissionCode;

  private String commissionDate;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String commissionRegisterCode;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String commissionRegisterDate;

  private String categoryCode;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String projectName;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> projectNameI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String clientUnit;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> clientUnitI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String buildingUnit;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> buildingUnitI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String supervisorUnit;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> supervisorUnitI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String constructionUnit;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> constructionUnitI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String witnessUnit;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> witnessUnitI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String samplingLocation;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> samplingLocationI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String witness;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> witnessI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String witnessPhone;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String inspector;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> inspectorI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String inspectorPhone;

  private String receivedBy;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> receivedByI18n = new HashMap<>();

  private String sampleSource;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> sampleSourceI18n = new HashMap<>();

  private String testCategory;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> testCategoryI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String testEnvironment;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> testEnvironmentI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String mainEquipment;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> mainEquipmentI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String testOperator;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> testOperatorI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String testStartDate;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String testEndDate;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String originalRecordNo;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable RetestMode retestMode;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String remark;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> remarkI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private List<String> judgmentBasis = new ArrayList<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private List<String> testingBasis = new ArrayList<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private List<String> testParameters = new ArrayList<>();

  private FlowStatus flowStatus;

  private List<@Valid FlowHistoryEntry> flowHistory = new ArrayList<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String lastSubmittedBy;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> lastSubmittedByI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String assigneeId;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String assigneeName;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> assigneeNameI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String plannedTestDate;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String reportCode;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String reportDate;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String conclusion;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> conclusionI18n = new HashMap<>();

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable ReceiptResult result;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable String issuedAt;

  private String createdAt;

  private String updatedAt;

  public SampleReceipt() {
    super();
  }

  /** Constructor with only required parameters */
  public SampleReceipt(
      String id,
      String tenantId,
      String contractId,
      String commissionCode,
      String commissionDate,
      String categoryCode,
      String receivedBy,
      String sampleSource,
      String testCategory,
      FlowStatus flowStatus,
      List<@Valid FlowHistoryEntry> flowHistory,
      String createdAt,
      String updatedAt) {
    this.id = id;
    this.tenantId = tenantId;
    this.contractId = contractId;
    this.commissionCode = commissionCode;
    this.commissionDate = commissionDate;
    this.categoryCode = categoryCode;
    this.receivedBy = receivedBy;
    this.sampleSource = sampleSource;
    this.testCategory = testCategory;
    this.flowStatus = flowStatus;
    this.flowHistory = flowHistory;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public SampleReceipt id(String id) {
    this.id = id;
    return this;
  }

  /**
   * 接样单 ID
   *
   * @return id
   */
  @NotNull
  @Schema(name = "id", description = "接样单 ID", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  @JsonProperty("id")
  public void setId(String id) {
    this.id = id;
  }

  public SampleReceipt tenantId(String tenantId) {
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

  public SampleReceipt contractId(String contractId) {
    this.contractId = contractId;
    return this;
  }

  /**
   * 所属合同 ID（逻辑 FK → contracts）
   *
   * @return contractId
   */
  @NotNull
  @Schema(
      name = "contractId",
      description = "所属合同 ID（逻辑 FK → contracts）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("contractId")
  public String getContractId() {
    return contractId;
  }

  @JsonProperty("contractId")
  public void setContractId(String contractId) {
    this.contractId = contractId;
  }

  public SampleReceipt commissionCode(String commissionCode) {
    this.commissionCode = commissionCode;
    return this;
  }

  /**
   * 委托编号
   *
   * @return commissionCode
   */
  @NotNull
  @Schema(
      name = "commissionCode",
      description = "委托编号",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("commissionCode")
  public String getCommissionCode() {
    return commissionCode;
  }

  @JsonProperty("commissionCode")
  public void setCommissionCode(String commissionCode) {
    this.commissionCode = commissionCode;
  }

  public SampleReceipt commissionDate(String commissionDate) {
    this.commissionDate = commissionDate;
    return this;
  }

  /**
   * 委托日期
   *
   * @return commissionDate
   */
  @NotNull
  @Schema(
      name = "commissionDate",
      description = "委托日期",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("commissionDate")
  public String getCommissionDate() {
    return commissionDate;
  }

  @JsonProperty("commissionDate")
  public void setCommissionDate(String commissionDate) {
    this.commissionDate = commissionDate;
  }

  public SampleReceipt commissionRegisterCode(@Nullable String commissionRegisterCode) {
    this.commissionRegisterCode = commissionRegisterCode;
    return this;
  }

  /**
   * 委托登记编号
   *
   * @return commissionRegisterCode
   */
  @Schema(
      name = "commissionRegisterCode",
      description = "委托登记编号",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("commissionRegisterCode")
  public @Nullable String getCommissionRegisterCode() {
    return commissionRegisterCode;
  }

  @JsonProperty("commissionRegisterCode")
  public void setCommissionRegisterCode(@Nullable String commissionRegisterCode) {
    this.commissionRegisterCode = commissionRegisterCode;
  }

  public SampleReceipt commissionRegisterDate(@Nullable String commissionRegisterDate) {
    this.commissionRegisterDate = commissionRegisterDate;
    return this;
  }

  /**
   * 委托登记日期
   *
   * @return commissionRegisterDate
   */
  @Schema(
      name = "commissionRegisterDate",
      description = "委托登记日期",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("commissionRegisterDate")
  public @Nullable String getCommissionRegisterDate() {
    return commissionRegisterDate;
  }

  @JsonProperty("commissionRegisterDate")
  public void setCommissionRegisterDate(@Nullable String commissionRegisterDate) {
    this.commissionRegisterDate = commissionRegisterDate;
  }

  public SampleReceipt categoryCode(String categoryCode) {
    this.categoryCode = categoryCode;
    return this;
  }

  /**
   * 检测类别 code（逻辑引用 M06 报告名称，不强制）
   *
   * @return categoryCode
   */
  @NotNull
  @Schema(
      name = "categoryCode",
      description = "检测类别 code（逻辑引用 M06 报告名称，不强制）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("categoryCode")
  public String getCategoryCode() {
    return categoryCode;
  }

  @JsonProperty("categoryCode")
  public void setCategoryCode(String categoryCode) {
    this.categoryCode = categoryCode;
  }

  public SampleReceipt projectName(@Nullable String projectName) {
    this.projectName = projectName;
    return this;
  }

  /**
   * 工程名称
   *
   * @return projectName
   */
  @Schema(
      name = "projectName",
      description = "工程名称",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("projectName")
  public @Nullable String getProjectName() {
    return projectName;
  }

  @JsonProperty("projectName")
  public void setProjectName(@Nullable String projectName) {
    this.projectName = projectName;
  }

  public SampleReceipt projectNameI18n(Map<String, String> projectNameI18n) {
    this.projectNameI18n = projectNameI18n;
    return this;
  }

  public SampleReceipt putProjectNameI18nItem(String key, String projectNameI18nItem) {
    if (this.projectNameI18n == null) {
      this.projectNameI18n = new HashMap<>();
    }
    this.projectNameI18n.put(key, projectNameI18nItem);
    return this;
  }

  /**
   * 五语孪生（refdata-i18n ①数据孪生：键=locale（en/zh-TW/ja/de/es），值=译文；可空=未灌译文回落基列）
   *
   * @return projectNameI18n
   */
  @Schema(
      name = "projectNameI18n",
      description = "五语孪生（refdata-i18n ①数据孪生：键=locale（en/zh-TW/ja/de/es），值=译文；可空=未灌译文回落基列）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("projectNameI18n")
  public Map<String, String> getProjectNameI18n() {
    return projectNameI18n;
  }

  @JsonProperty("projectNameI18n")
  public void setProjectNameI18n(Map<String, String> projectNameI18n) {
    this.projectNameI18n = projectNameI18n;
  }

  public SampleReceipt clientUnit(@Nullable String clientUnit) {
    this.clientUnit = clientUnit;
    return this;
  }

  /**
   * 委托单位
   *
   * @return clientUnit
   */
  @Schema(
      name = "clientUnit",
      description = "委托单位",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("clientUnit")
  public @Nullable String getClientUnit() {
    return clientUnit;
  }

  @JsonProperty("clientUnit")
  public void setClientUnit(@Nullable String clientUnit) {
    this.clientUnit = clientUnit;
  }

  public SampleReceipt clientUnitI18n(Map<String, String> clientUnitI18n) {
    this.clientUnitI18n = clientUnitI18n;
    return this;
  }

  public SampleReceipt putClientUnitI18nItem(String key, String clientUnitI18nItem) {
    if (this.clientUnitI18n == null) {
      this.clientUnitI18n = new HashMap<>();
    }
    this.clientUnitI18n.put(key, clientUnitI18nItem);
    return this;
  }

  /**
   * clientUnit五语孪生（refdata-i18n ①）
   *
   * @return clientUnitI18n
   */
  @Schema(
      name = "clientUnitI18n",
      description = "clientUnit五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("clientUnitI18n")
  public Map<String, String> getClientUnitI18n() {
    return clientUnitI18n;
  }

  @JsonProperty("clientUnitI18n")
  public void setClientUnitI18n(Map<String, String> clientUnitI18n) {
    this.clientUnitI18n = clientUnitI18n;
  }

  public SampleReceipt buildingUnit(@Nullable String buildingUnit) {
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

  public SampleReceipt buildingUnitI18n(Map<String, String> buildingUnitI18n) {
    this.buildingUnitI18n = buildingUnitI18n;
    return this;
  }

  public SampleReceipt putBuildingUnitI18nItem(String key, String buildingUnitI18nItem) {
    if (this.buildingUnitI18n == null) {
      this.buildingUnitI18n = new HashMap<>();
    }
    this.buildingUnitI18n.put(key, buildingUnitI18nItem);
    return this;
  }

  /**
   * buildingUnit五语孪生（refdata-i18n ①）
   *
   * @return buildingUnitI18n
   */
  @Schema(
      name = "buildingUnitI18n",
      description = "buildingUnit五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("buildingUnitI18n")
  public Map<String, String> getBuildingUnitI18n() {
    return buildingUnitI18n;
  }

  @JsonProperty("buildingUnitI18n")
  public void setBuildingUnitI18n(Map<String, String> buildingUnitI18n) {
    this.buildingUnitI18n = buildingUnitI18n;
  }

  public SampleReceipt supervisorUnit(@Nullable String supervisorUnit) {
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

  public SampleReceipt supervisorUnitI18n(Map<String, String> supervisorUnitI18n) {
    this.supervisorUnitI18n = supervisorUnitI18n;
    return this;
  }

  public SampleReceipt putSupervisorUnitI18nItem(String key, String supervisorUnitI18nItem) {
    if (this.supervisorUnitI18n == null) {
      this.supervisorUnitI18n = new HashMap<>();
    }
    this.supervisorUnitI18n.put(key, supervisorUnitI18nItem);
    return this;
  }

  /**
   * supervisorUnit五语孪生（refdata-i18n ①）
   *
   * @return supervisorUnitI18n
   */
  @Schema(
      name = "supervisorUnitI18n",
      description = "supervisorUnit五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("supervisorUnitI18n")
  public Map<String, String> getSupervisorUnitI18n() {
    return supervisorUnitI18n;
  }

  @JsonProperty("supervisorUnitI18n")
  public void setSupervisorUnitI18n(Map<String, String> supervisorUnitI18n) {
    this.supervisorUnitI18n = supervisorUnitI18n;
  }

  public SampleReceipt constructionUnit(@Nullable String constructionUnit) {
    this.constructionUnit = constructionUnit;
    return this;
  }

  /**
   * 施工单位
   *
   * @return constructionUnit
   */
  @Schema(
      name = "constructionUnit",
      description = "施工单位",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("constructionUnit")
  public @Nullable String getConstructionUnit() {
    return constructionUnit;
  }

  @JsonProperty("constructionUnit")
  public void setConstructionUnit(@Nullable String constructionUnit) {
    this.constructionUnit = constructionUnit;
  }

  public SampleReceipt constructionUnitI18n(Map<String, String> constructionUnitI18n) {
    this.constructionUnitI18n = constructionUnitI18n;
    return this;
  }

  public SampleReceipt putConstructionUnitI18nItem(String key, String constructionUnitI18nItem) {
    if (this.constructionUnitI18n == null) {
      this.constructionUnitI18n = new HashMap<>();
    }
    this.constructionUnitI18n.put(key, constructionUnitI18nItem);
    return this;
  }

  /**
   * constructionUnit五语孪生（refdata-i18n ①）
   *
   * @return constructionUnitI18n
   */
  @Schema(
      name = "constructionUnitI18n",
      description = "constructionUnit五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("constructionUnitI18n")
  public Map<String, String> getConstructionUnitI18n() {
    return constructionUnitI18n;
  }

  @JsonProperty("constructionUnitI18n")
  public void setConstructionUnitI18n(Map<String, String> constructionUnitI18n) {
    this.constructionUnitI18n = constructionUnitI18n;
  }

  public SampleReceipt witnessUnit(@Nullable String witnessUnit) {
    this.witnessUnit = witnessUnit;
    return this;
  }

  /**
   * 见证单位
   *
   * @return witnessUnit
   */
  @Schema(
      name = "witnessUnit",
      description = "见证单位",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("witnessUnit")
  public @Nullable String getWitnessUnit() {
    return witnessUnit;
  }

  @JsonProperty("witnessUnit")
  public void setWitnessUnit(@Nullable String witnessUnit) {
    this.witnessUnit = witnessUnit;
  }

  public SampleReceipt witnessUnitI18n(Map<String, String> witnessUnitI18n) {
    this.witnessUnitI18n = witnessUnitI18n;
    return this;
  }

  public SampleReceipt putWitnessUnitI18nItem(String key, String witnessUnitI18nItem) {
    if (this.witnessUnitI18n == null) {
      this.witnessUnitI18n = new HashMap<>();
    }
    this.witnessUnitI18n.put(key, witnessUnitI18nItem);
    return this;
  }

  /**
   * witnessUnit五语孪生（refdata-i18n ①）
   *
   * @return witnessUnitI18n
   */
  @Schema(
      name = "witnessUnitI18n",
      description = "witnessUnit五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("witnessUnitI18n")
  public Map<String, String> getWitnessUnitI18n() {
    return witnessUnitI18n;
  }

  @JsonProperty("witnessUnitI18n")
  public void setWitnessUnitI18n(Map<String, String> witnessUnitI18n) {
    this.witnessUnitI18n = witnessUnitI18n;
  }

  public SampleReceipt samplingLocation(@Nullable String samplingLocation) {
    this.samplingLocation = samplingLocation;
    return this;
  }

  /**
   * 取样地点
   *
   * @return samplingLocation
   */
  @Schema(
      name = "samplingLocation",
      description = "取样地点",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("samplingLocation")
  public @Nullable String getSamplingLocation() {
    return samplingLocation;
  }

  @JsonProperty("samplingLocation")
  public void setSamplingLocation(@Nullable String samplingLocation) {
    this.samplingLocation = samplingLocation;
  }

  public SampleReceipt samplingLocationI18n(Map<String, String> samplingLocationI18n) {
    this.samplingLocationI18n = samplingLocationI18n;
    return this;
  }

  public SampleReceipt putSamplingLocationI18nItem(String key, String samplingLocationI18nItem) {
    if (this.samplingLocationI18n == null) {
      this.samplingLocationI18n = new HashMap<>();
    }
    this.samplingLocationI18n.put(key, samplingLocationI18nItem);
    return this;
  }

  /**
   * samplingLocation五语孪生（refdata-i18n ①）
   *
   * @return samplingLocationI18n
   */
  @Schema(
      name = "samplingLocationI18n",
      description = "samplingLocation五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("samplingLocationI18n")
  public Map<String, String> getSamplingLocationI18n() {
    return samplingLocationI18n;
  }

  @JsonProperty("samplingLocationI18n")
  public void setSamplingLocationI18n(Map<String, String> samplingLocationI18n) {
    this.samplingLocationI18n = samplingLocationI18n;
  }

  public SampleReceipt witness(@Nullable String witness) {
    this.witness = witness;
    return this;
  }

  /**
   * 见证人
   *
   * @return witness
   */
  @Schema(name = "witness", description = "见证人", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("witness")
  public @Nullable String getWitness() {
    return witness;
  }

  @JsonProperty("witness")
  public void setWitness(@Nullable String witness) {
    this.witness = witness;
  }

  public SampleReceipt witnessI18n(Map<String, String> witnessI18n) {
    this.witnessI18n = witnessI18n;
    return this;
  }

  public SampleReceipt putWitnessI18nItem(String key, String witnessI18nItem) {
    if (this.witnessI18n == null) {
      this.witnessI18n = new HashMap<>();
    }
    this.witnessI18n.put(key, witnessI18nItem);
    return this;
  }

  /**
   * witness五语孪生（refdata-i18n ①）
   *
   * @return witnessI18n
   */
  @Schema(
      name = "witnessI18n",
      description = "witness五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("witnessI18n")
  public Map<String, String> getWitnessI18n() {
    return witnessI18n;
  }

  @JsonProperty("witnessI18n")
  public void setWitnessI18n(Map<String, String> witnessI18n) {
    this.witnessI18n = witnessI18n;
  }

  public SampleReceipt witnessPhone(@Nullable String witnessPhone) {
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

  public SampleReceipt inspector(@Nullable String inspector) {
    this.inspector = inspector;
    return this;
  }

  /**
   * 取样人
   *
   * @return inspector
   */
  @Schema(name = "inspector", description = "取样人", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("inspector")
  public @Nullable String getInspector() {
    return inspector;
  }

  @JsonProperty("inspector")
  public void setInspector(@Nullable String inspector) {
    this.inspector = inspector;
  }

  public SampleReceipt inspectorI18n(Map<String, String> inspectorI18n) {
    this.inspectorI18n = inspectorI18n;
    return this;
  }

  public SampleReceipt putInspectorI18nItem(String key, String inspectorI18nItem) {
    if (this.inspectorI18n == null) {
      this.inspectorI18n = new HashMap<>();
    }
    this.inspectorI18n.put(key, inspectorI18nItem);
    return this;
  }

  /**
   * inspector五语孪生（refdata-i18n ①）
   *
   * @return inspectorI18n
   */
  @Schema(
      name = "inspectorI18n",
      description = "inspector五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("inspectorI18n")
  public Map<String, String> getInspectorI18n() {
    return inspectorI18n;
  }

  @JsonProperty("inspectorI18n")
  public void setInspectorI18n(Map<String, String> inspectorI18n) {
    this.inspectorI18n = inspectorI18n;
  }

  public SampleReceipt inspectorPhone(@Nullable String inspectorPhone) {
    this.inspectorPhone = inspectorPhone;
    return this;
  }

  /**
   * 取样人电话
   *
   * @return inspectorPhone
   */
  @Schema(
      name = "inspectorPhone",
      description = "取样人电话",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("inspectorPhone")
  public @Nullable String getInspectorPhone() {
    return inspectorPhone;
  }

  @JsonProperty("inspectorPhone")
  public void setInspectorPhone(@Nullable String inspectorPhone) {
    this.inspectorPhone = inspectorPhone;
  }

  public SampleReceipt receivedBy(String receivedBy) {
    this.receivedBy = receivedBy;
    return this;
  }

  /**
   * 接样人
   *
   * @return receivedBy
   */
  @NotNull
  @Schema(name = "receivedBy", description = "接样人", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("receivedBy")
  public String getReceivedBy() {
    return receivedBy;
  }

  @JsonProperty("receivedBy")
  public void setReceivedBy(String receivedBy) {
    this.receivedBy = receivedBy;
  }

  public SampleReceipt receivedByI18n(Map<String, String> receivedByI18n) {
    this.receivedByI18n = receivedByI18n;
    return this;
  }

  public SampleReceipt putReceivedByI18nItem(String key, String receivedByI18nItem) {
    if (this.receivedByI18n == null) {
      this.receivedByI18n = new HashMap<>();
    }
    this.receivedByI18n.put(key, receivedByI18nItem);
    return this;
  }

  /**
   * receivedBy五语孪生（refdata-i18n ①）
   *
   * @return receivedByI18n
   */
  @Schema(
      name = "receivedByI18n",
      description = "receivedBy五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("receivedByI18n")
  public Map<String, String> getReceivedByI18n() {
    return receivedByI18n;
  }

  @JsonProperty("receivedByI18n")
  public void setReceivedByI18n(Map<String, String> receivedByI18n) {
    this.receivedByI18n = receivedByI18n;
  }

  public SampleReceipt sampleSource(String sampleSource) {
    this.sampleSource = sampleSource;
    return this;
  }

  /**
   * 样品来源
   *
   * @return sampleSource
   */
  @NotNull
  @Schema(name = "sampleSource", description = "样品来源", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("sampleSource")
  public String getSampleSource() {
    return sampleSource;
  }

  @JsonProperty("sampleSource")
  public void setSampleSource(String sampleSource) {
    this.sampleSource = sampleSource;
  }

  public SampleReceipt sampleSourceI18n(Map<String, String> sampleSourceI18n) {
    this.sampleSourceI18n = sampleSourceI18n;
    return this;
  }

  public SampleReceipt putSampleSourceI18nItem(String key, String sampleSourceI18nItem) {
    if (this.sampleSourceI18n == null) {
      this.sampleSourceI18n = new HashMap<>();
    }
    this.sampleSourceI18n.put(key, sampleSourceI18nItem);
    return this;
  }

  /**
   * sampleSource五语孪生（refdata-i18n ①）
   *
   * @return sampleSourceI18n
   */
  @Schema(
      name = "sampleSourceI18n",
      description = "sampleSource五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("sampleSourceI18n")
  public Map<String, String> getSampleSourceI18n() {
    return sampleSourceI18n;
  }

  @JsonProperty("sampleSourceI18n")
  public void setSampleSourceI18n(Map<String, String> sampleSourceI18n) {
    this.sampleSourceI18n = sampleSourceI18n;
  }

  public SampleReceipt testCategory(String testCategory) {
    this.testCategory = testCategory;
    return this;
  }

  /**
   * 检测类别（业务分类文案）
   *
   * @return testCategory
   */
  @NotNull
  @Schema(
      name = "testCategory",
      description = "检测类别（业务分类文案）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("testCategory")
  public String getTestCategory() {
    return testCategory;
  }

  @JsonProperty("testCategory")
  public void setTestCategory(String testCategory) {
    this.testCategory = testCategory;
  }

  public SampleReceipt testCategoryI18n(Map<String, String> testCategoryI18n) {
    this.testCategoryI18n = testCategoryI18n;
    return this;
  }

  public SampleReceipt putTestCategoryI18nItem(String key, String testCategoryI18nItem) {
    if (this.testCategoryI18n == null) {
      this.testCategoryI18n = new HashMap<>();
    }
    this.testCategoryI18n.put(key, testCategoryI18nItem);
    return this;
  }

  /**
   * testCategory五语孪生（refdata-i18n ①）
   *
   * @return testCategoryI18n
   */
  @Schema(
      name = "testCategoryI18n",
      description = "testCategory五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("testCategoryI18n")
  public Map<String, String> getTestCategoryI18n() {
    return testCategoryI18n;
  }

  @JsonProperty("testCategoryI18n")
  public void setTestCategoryI18n(Map<String, String> testCategoryI18n) {
    this.testCategoryI18n = testCategoryI18n;
  }

  public SampleReceipt testEnvironment(@Nullable String testEnvironment) {
    this.testEnvironment = testEnvironment;
    return this;
  }

  /**
   * 检测环境
   *
   * @return testEnvironment
   */
  @Schema(
      name = "testEnvironment",
      description = "检测环境",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("testEnvironment")
  public @Nullable String getTestEnvironment() {
    return testEnvironment;
  }

  @JsonProperty("testEnvironment")
  public void setTestEnvironment(@Nullable String testEnvironment) {
    this.testEnvironment = testEnvironment;
  }

  public SampleReceipt testEnvironmentI18n(Map<String, String> testEnvironmentI18n) {
    this.testEnvironmentI18n = testEnvironmentI18n;
    return this;
  }

  public SampleReceipt putTestEnvironmentI18nItem(String key, String testEnvironmentI18nItem) {
    if (this.testEnvironmentI18n == null) {
      this.testEnvironmentI18n = new HashMap<>();
    }
    this.testEnvironmentI18n.put(key, testEnvironmentI18nItem);
    return this;
  }

  /**
   * testEnvironment五语孪生（refdata-i18n ①）
   *
   * @return testEnvironmentI18n
   */
  @Schema(
      name = "testEnvironmentI18n",
      description = "testEnvironment五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("testEnvironmentI18n")
  public Map<String, String> getTestEnvironmentI18n() {
    return testEnvironmentI18n;
  }

  @JsonProperty("testEnvironmentI18n")
  public void setTestEnvironmentI18n(Map<String, String> testEnvironmentI18n) {
    this.testEnvironmentI18n = testEnvironmentI18n;
  }

  public SampleReceipt mainEquipment(@Nullable String mainEquipment) {
    this.mainEquipment = mainEquipment;
    return this;
  }

  /**
   * 主要设备
   *
   * @return mainEquipment
   */
  @Schema(
      name = "mainEquipment",
      description = "主要设备",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("mainEquipment")
  public @Nullable String getMainEquipment() {
    return mainEquipment;
  }

  @JsonProperty("mainEquipment")
  public void setMainEquipment(@Nullable String mainEquipment) {
    this.mainEquipment = mainEquipment;
  }

  public SampleReceipt mainEquipmentI18n(Map<String, String> mainEquipmentI18n) {
    this.mainEquipmentI18n = mainEquipmentI18n;
    return this;
  }

  public SampleReceipt putMainEquipmentI18nItem(String key, String mainEquipmentI18nItem) {
    if (this.mainEquipmentI18n == null) {
      this.mainEquipmentI18n = new HashMap<>();
    }
    this.mainEquipmentI18n.put(key, mainEquipmentI18nItem);
    return this;
  }

  /**
   * mainEquipment五语孪生（refdata-i18n ①）
   *
   * @return mainEquipmentI18n
   */
  @Schema(
      name = "mainEquipmentI18n",
      description = "mainEquipment五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("mainEquipmentI18n")
  public Map<String, String> getMainEquipmentI18n() {
    return mainEquipmentI18n;
  }

  @JsonProperty("mainEquipmentI18n")
  public void setMainEquipmentI18n(Map<String, String> mainEquipmentI18n) {
    this.mainEquipmentI18n = mainEquipmentI18n;
  }

  public SampleReceipt testOperator(@Nullable String testOperator) {
    this.testOperator = testOperator;
    return this;
  }

  /**
   * 检测人员
   *
   * @return testOperator
   */
  @Schema(
      name = "testOperator",
      description = "检测人员",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("testOperator")
  public @Nullable String getTestOperator() {
    return testOperator;
  }

  @JsonProperty("testOperator")
  public void setTestOperator(@Nullable String testOperator) {
    this.testOperator = testOperator;
  }

  public SampleReceipt testOperatorI18n(Map<String, String> testOperatorI18n) {
    this.testOperatorI18n = testOperatorI18n;
    return this;
  }

  public SampleReceipt putTestOperatorI18nItem(String key, String testOperatorI18nItem) {
    if (this.testOperatorI18n == null) {
      this.testOperatorI18n = new HashMap<>();
    }
    this.testOperatorI18n.put(key, testOperatorI18nItem);
    return this;
  }

  /**
   * testOperator五语孪生（refdata-i18n ①）
   *
   * @return testOperatorI18n
   */
  @Schema(
      name = "testOperatorI18n",
      description = "testOperator五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("testOperatorI18n")
  public Map<String, String> getTestOperatorI18n() {
    return testOperatorI18n;
  }

  @JsonProperty("testOperatorI18n")
  public void setTestOperatorI18n(Map<String, String> testOperatorI18n) {
    this.testOperatorI18n = testOperatorI18n;
  }

  public SampleReceipt testStartDate(@Nullable String testStartDate) {
    this.testStartDate = testStartDate;
    return this;
  }

  /**
   * 检测开始日期
   *
   * @return testStartDate
   */
  @Schema(
      name = "testStartDate",
      description = "检测开始日期",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("testStartDate")
  public @Nullable String getTestStartDate() {
    return testStartDate;
  }

  @JsonProperty("testStartDate")
  public void setTestStartDate(@Nullable String testStartDate) {
    this.testStartDate = testStartDate;
  }

  public SampleReceipt testEndDate(@Nullable String testEndDate) {
    this.testEndDate = testEndDate;
    return this;
  }

  /**
   * 检测结束日期
   *
   * @return testEndDate
   */
  @Schema(
      name = "testEndDate",
      description = "检测结束日期",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("testEndDate")
  public @Nullable String getTestEndDate() {
    return testEndDate;
  }

  @JsonProperty("testEndDate")
  public void setTestEndDate(@Nullable String testEndDate) {
    this.testEndDate = testEndDate;
  }

  public SampleReceipt originalRecordNo(@Nullable String originalRecordNo) {
    this.originalRecordNo = originalRecordNo;
    return this;
  }

  /**
   * 原始记录编号
   *
   * @return originalRecordNo
   */
  @Schema(
      name = "originalRecordNo",
      description = "原始记录编号",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("originalRecordNo")
  public @Nullable String getOriginalRecordNo() {
    return originalRecordNo;
  }

  @JsonProperty("originalRecordNo")
  public void setOriginalRecordNo(@Nullable String originalRecordNo) {
    this.originalRecordNo = originalRecordNo;
  }

  public SampleReceipt retestMode(@Nullable RetestMode retestMode) {
    this.retestMode = retestMode;
    return this;
  }

  /**
   * 复验方式
   *
   * @return retestMode
   */
  @Valid
  @Schema(
      name = "retestMode",
      description = "复验方式",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("retestMode")
  public @Nullable RetestMode getRetestMode() {
    return retestMode;
  }

  @JsonProperty("retestMode")
  public void setRetestMode(@Nullable RetestMode retestMode) {
    this.retestMode = retestMode;
  }

  public SampleReceipt remark(@Nullable String remark) {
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

  public SampleReceipt remarkI18n(Map<String, String> remarkI18n) {
    this.remarkI18n = remarkI18n;
    return this;
  }

  public SampleReceipt putRemarkI18nItem(String key, String remarkI18nItem) {
    if (this.remarkI18n == null) {
      this.remarkI18n = new HashMap<>();
    }
    this.remarkI18n.put(key, remarkI18nItem);
    return this;
  }

  /**
   * remark五语孪生（refdata-i18n ①）
   *
   * @return remarkI18n
   */
  @Schema(
      name = "remarkI18n",
      description = "remark五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("remarkI18n")
  public Map<String, String> getRemarkI18n() {
    return remarkI18n;
  }

  @JsonProperty("remarkI18n")
  public void setRemarkI18n(Map<String, String> remarkI18n) {
    this.remarkI18n = remarkI18n;
  }

  public SampleReceipt judgmentBasis(List<String> judgmentBasis) {
    this.judgmentBasis = judgmentBasis;
    return this;
  }

  public SampleReceipt addJudgmentBasisItem(String judgmentBasisItem) {
    if (this.judgmentBasis == null) {
      this.judgmentBasis = new ArrayList<>();
    }
    this.judgmentBasis.add(judgmentBasisItem);
    return this;
  }

  /**
   * 判定依据标准 code 数组
   *
   * @return judgmentBasis
   */
  @Schema(
      name = "judgmentBasis",
      description = "判定依据标准 code 数组",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("judgmentBasis")
  public List<String> getJudgmentBasis() {
    return judgmentBasis;
  }

  @JsonProperty("judgmentBasis")
  public void setJudgmentBasis(List<String> judgmentBasis) {
    this.judgmentBasis = judgmentBasis;
  }

  public SampleReceipt testingBasis(List<String> testingBasis) {
    this.testingBasis = testingBasis;
    return this;
  }

  public SampleReceipt addTestingBasisItem(String testingBasisItem) {
    if (this.testingBasis == null) {
      this.testingBasis = new ArrayList<>();
    }
    this.testingBasis.add(testingBasisItem);
    return this;
  }

  /**
   * 检测依据标准 code 数组
   *
   * @return testingBasis
   */
  @Schema(
      name = "testingBasis",
      description = "检测依据标准 code 数组",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("testingBasis")
  public List<String> getTestingBasis() {
    return testingBasis;
  }

  @JsonProperty("testingBasis")
  public void setTestingBasis(List<String> testingBasis) {
    this.testingBasis = testingBasis;
  }

  public SampleReceipt testParameters(List<String> testParameters) {
    this.testParameters = testParameters;
    return this;
  }

  public SampleReceipt addTestParametersItem(String testParametersItem) {
    if (this.testParameters == null) {
      this.testParameters = new ArrayList<>();
    }
    this.testParameters.add(testParametersItem);
    return this;
  }

  /**
   * 检测参数 code 数组
   *
   * @return testParameters
   */
  @Schema(
      name = "testParameters",
      description = "检测参数 code 数组",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("testParameters")
  public List<String> getTestParameters() {
    return testParameters;
  }

  @JsonProperty("testParameters")
  public void setTestParameters(List<String> testParameters) {
    this.testParameters = testParameters;
  }

  public SampleReceipt flowStatus(FlowStatus flowStatus) {
    this.flowStatus = flowStatus;
    return this;
  }

  /**
   * 试验流程状态（8 阶段状态机）
   *
   * @return flowStatus
   */
  @NotNull
  @Valid
  @Schema(
      name = "flowStatus",
      description = "试验流程状态（8 阶段状态机）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("flowStatus")
  public FlowStatus getFlowStatus() {
    return flowStatus;
  }

  @JsonProperty("flowStatus")
  public void setFlowStatus(FlowStatus flowStatus) {
    this.flowStatus = flowStatus;
  }

  public SampleReceipt flowHistory(List<@Valid FlowHistoryEntry> flowHistory) {
    this.flowHistory = flowHistory;
    return this;
  }

  public SampleReceipt addFlowHistoryItem(FlowHistoryEntry flowHistoryItem) {
    if (this.flowHistory == null) {
      this.flowHistory = new ArrayList<>();
    }
    this.flowHistory.add(flowHistoryItem);
    return this;
  }

  /**
   * 流程历史（动作流水，append-only）
   *
   * @return flowHistory
   */
  @NotNull
  @Valid
  @Schema(
      name = "flowHistory",
      description = "流程历史（动作流水，append-only）",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("flowHistory")
  public List<@Valid FlowHistoryEntry> getFlowHistory() {
    return flowHistory;
  }

  @JsonProperty("flowHistory")
  public void setFlowHistory(List<@Valid FlowHistoryEntry> flowHistory) {
    this.flowHistory = flowHistory;
  }

  public SampleReceipt lastSubmittedBy(@Nullable String lastSubmittedBy) {
    this.lastSubmittedBy = lastSubmittedBy;
    return this;
  }

  /**
   * 最近一次提交人
   *
   * @return lastSubmittedBy
   */
  @Schema(
      name = "lastSubmittedBy",
      description = "最近一次提交人",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("lastSubmittedBy")
  public @Nullable String getLastSubmittedBy() {
    return lastSubmittedBy;
  }

  @JsonProperty("lastSubmittedBy")
  public void setLastSubmittedBy(@Nullable String lastSubmittedBy) {
    this.lastSubmittedBy = lastSubmittedBy;
  }

  public SampleReceipt lastSubmittedByI18n(Map<String, String> lastSubmittedByI18n) {
    this.lastSubmittedByI18n = lastSubmittedByI18n;
    return this;
  }

  public SampleReceipt putLastSubmittedByI18nItem(String key, String lastSubmittedByI18nItem) {
    if (this.lastSubmittedByI18n == null) {
      this.lastSubmittedByI18n = new HashMap<>();
    }
    this.lastSubmittedByI18n.put(key, lastSubmittedByI18nItem);
    return this;
  }

  /**
   * lastSubmittedBy五语孪生（refdata-i18n ①）
   *
   * @return lastSubmittedByI18n
   */
  @Schema(
      name = "lastSubmittedByI18n",
      description = "lastSubmittedBy五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("lastSubmittedByI18n")
  public Map<String, String> getLastSubmittedByI18n() {
    return lastSubmittedByI18n;
  }

  @JsonProperty("lastSubmittedByI18n")
  public void setLastSubmittedByI18n(Map<String, String> lastSubmittedByI18n) {
    this.lastSubmittedByI18n = lastSubmittedByI18n;
  }

  public SampleReceipt assigneeId(@Nullable String assigneeId) {
    this.assigneeId = assigneeId;
    return this;
  }

  /**
   * 检测任务负责人 ID
   *
   * @return assigneeId
   */
  @Schema(
      name = "assigneeId",
      description = "检测任务负责人 ID",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("assigneeId")
  public @Nullable String getAssigneeId() {
    return assigneeId;
  }

  @JsonProperty("assigneeId")
  public void setAssigneeId(@Nullable String assigneeId) {
    this.assigneeId = assigneeId;
  }

  public SampleReceipt assigneeName(@Nullable String assigneeName) {
    this.assigneeName = assigneeName;
    return this;
  }

  /**
   * 检测任务负责人姓名
   *
   * @return assigneeName
   */
  @Schema(
      name = "assigneeName",
      description = "检测任务负责人姓名",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("assigneeName")
  public @Nullable String getAssigneeName() {
    return assigneeName;
  }

  @JsonProperty("assigneeName")
  public void setAssigneeName(@Nullable String assigneeName) {
    this.assigneeName = assigneeName;
  }

  public SampleReceipt assigneeNameI18n(Map<String, String> assigneeNameI18n) {
    this.assigneeNameI18n = assigneeNameI18n;
    return this;
  }

  public SampleReceipt putAssigneeNameI18nItem(String key, String assigneeNameI18nItem) {
    if (this.assigneeNameI18n == null) {
      this.assigneeNameI18n = new HashMap<>();
    }
    this.assigneeNameI18n.put(key, assigneeNameI18nItem);
    return this;
  }

  /**
   * assigneeName五语孪生（refdata-i18n ①）
   *
   * @return assigneeNameI18n
   */
  @Schema(
      name = "assigneeNameI18n",
      description = "assigneeName五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("assigneeNameI18n")
  public Map<String, String> getAssigneeNameI18n() {
    return assigneeNameI18n;
  }

  @JsonProperty("assigneeNameI18n")
  public void setAssigneeNameI18n(Map<String, String> assigneeNameI18n) {
    this.assigneeNameI18n = assigneeNameI18n;
  }

  public SampleReceipt plannedTestDate(@Nullable String plannedTestDate) {
    this.plannedTestDate = plannedTestDate;
    return this;
  }

  /**
   * 计划检测日期
   *
   * @return plannedTestDate
   */
  @Schema(
      name = "plannedTestDate",
      description = "计划检测日期",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("plannedTestDate")
  public @Nullable String getPlannedTestDate() {
    return plannedTestDate;
  }

  @JsonProperty("plannedTestDate")
  public void setPlannedTestDate(@Nullable String plannedTestDate) {
    this.plannedTestDate = plannedTestDate;
  }

  public SampleReceipt reportCode(@Nullable String reportCode) {
    this.reportCode = reportCode;
    return this;
  }

  /**
   * 报告编号
   *
   * @return reportCode
   */
  @Schema(
      name = "reportCode",
      description = "报告编号",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("reportCode")
  public @Nullable String getReportCode() {
    return reportCode;
  }

  @JsonProperty("reportCode")
  public void setReportCode(@Nullable String reportCode) {
    this.reportCode = reportCode;
  }

  public SampleReceipt reportDate(@Nullable String reportDate) {
    this.reportDate = reportDate;
    return this;
  }

  /**
   * 报告日期
   *
   * @return reportDate
   */
  @Schema(
      name = "reportDate",
      description = "报告日期",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("reportDate")
  public @Nullable String getReportDate() {
    return reportDate;
  }

  @JsonProperty("reportDate")
  public void setReportDate(@Nullable String reportDate) {
    this.reportDate = reportDate;
  }

  public SampleReceipt conclusion(@Nullable String conclusion) {
    this.conclusion = conclusion;
    return this;
  }

  /**
   * 报告结论
   *
   * @return conclusion
   */
  @Schema(
      name = "conclusion",
      description = "报告结论",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("conclusion")
  public @Nullable String getConclusion() {
    return conclusion;
  }

  @JsonProperty("conclusion")
  public void setConclusion(@Nullable String conclusion) {
    this.conclusion = conclusion;
  }

  public SampleReceipt conclusionI18n(Map<String, String> conclusionI18n) {
    this.conclusionI18n = conclusionI18n;
    return this;
  }

  public SampleReceipt putConclusionI18nItem(String key, String conclusionI18nItem) {
    if (this.conclusionI18n == null) {
      this.conclusionI18n = new HashMap<>();
    }
    this.conclusionI18n.put(key, conclusionI18nItem);
    return this;
  }

  /**
   * conclusion五语孪生（refdata-i18n ①）
   *
   * @return conclusionI18n
   */
  @Schema(
      name = "conclusionI18n",
      description = "conclusion五语孪生（refdata-i18n ①）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("conclusionI18n")
  public Map<String, String> getConclusionI18n() {
    return conclusionI18n;
  }

  @JsonProperty("conclusionI18n")
  public void setConclusionI18n(Map<String, String> conclusionI18n) {
    this.conclusionI18n = conclusionI18n;
  }

  public SampleReceipt result(@Nullable ReceiptResult result) {
    this.result = result;
    return this;
  }

  /**
   * 检测结果（通过/不通过/未评定）
   *
   * @return result
   */
  @Valid
  @Schema(
      name = "result",
      description = "检测结果（通过/不通过/未评定）",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("result")
  public @Nullable ReceiptResult getResult() {
    return result;
  }

  @JsonProperty("result")
  public void setResult(@Nullable ReceiptResult result) {
    this.result = result;
  }

  public SampleReceipt issuedAt(@Nullable String issuedAt) {
    this.issuedAt = issuedAt;
    return this;
  }

  /**
   * 报告签发时间
   *
   * @return issuedAt
   */
  @Schema(
      name = "issuedAt",
      description = "报告签发时间",
      requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("issuedAt")
  public @Nullable String getIssuedAt() {
    return issuedAt;
  }

  @JsonProperty("issuedAt")
  public void setIssuedAt(@Nullable String issuedAt) {
    this.issuedAt = issuedAt;
  }

  public SampleReceipt createdAt(String createdAt) {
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

  public SampleReceipt updatedAt(String updatedAt) {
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
    SampleReceipt sampleReceipt = (SampleReceipt) o;
    return Objects.equals(this.id, sampleReceipt.id)
        && Objects.equals(this.tenantId, sampleReceipt.tenantId)
        && Objects.equals(this.contractId, sampleReceipt.contractId)
        && Objects.equals(this.commissionCode, sampleReceipt.commissionCode)
        && Objects.equals(this.commissionDate, sampleReceipt.commissionDate)
        && Objects.equals(this.commissionRegisterCode, sampleReceipt.commissionRegisterCode)
        && Objects.equals(this.commissionRegisterDate, sampleReceipt.commissionRegisterDate)
        && Objects.equals(this.categoryCode, sampleReceipt.categoryCode)
        && Objects.equals(this.projectName, sampleReceipt.projectName)
        && Objects.equals(this.projectNameI18n, sampleReceipt.projectNameI18n)
        && Objects.equals(this.clientUnit, sampleReceipt.clientUnit)
        && Objects.equals(this.clientUnitI18n, sampleReceipt.clientUnitI18n)
        && Objects.equals(this.buildingUnit, sampleReceipt.buildingUnit)
        && Objects.equals(this.buildingUnitI18n, sampleReceipt.buildingUnitI18n)
        && Objects.equals(this.supervisorUnit, sampleReceipt.supervisorUnit)
        && Objects.equals(this.supervisorUnitI18n, sampleReceipt.supervisorUnitI18n)
        && Objects.equals(this.constructionUnit, sampleReceipt.constructionUnit)
        && Objects.equals(this.constructionUnitI18n, sampleReceipt.constructionUnitI18n)
        && Objects.equals(this.witnessUnit, sampleReceipt.witnessUnit)
        && Objects.equals(this.witnessUnitI18n, sampleReceipt.witnessUnitI18n)
        && Objects.equals(this.samplingLocation, sampleReceipt.samplingLocation)
        && Objects.equals(this.samplingLocationI18n, sampleReceipt.samplingLocationI18n)
        && Objects.equals(this.witness, sampleReceipt.witness)
        && Objects.equals(this.witnessI18n, sampleReceipt.witnessI18n)
        && Objects.equals(this.witnessPhone, sampleReceipt.witnessPhone)
        && Objects.equals(this.inspector, sampleReceipt.inspector)
        && Objects.equals(this.inspectorI18n, sampleReceipt.inspectorI18n)
        && Objects.equals(this.inspectorPhone, sampleReceipt.inspectorPhone)
        && Objects.equals(this.receivedBy, sampleReceipt.receivedBy)
        && Objects.equals(this.receivedByI18n, sampleReceipt.receivedByI18n)
        && Objects.equals(this.sampleSource, sampleReceipt.sampleSource)
        && Objects.equals(this.sampleSourceI18n, sampleReceipt.sampleSourceI18n)
        && Objects.equals(this.testCategory, sampleReceipt.testCategory)
        && Objects.equals(this.testCategoryI18n, sampleReceipt.testCategoryI18n)
        && Objects.equals(this.testEnvironment, sampleReceipt.testEnvironment)
        && Objects.equals(this.testEnvironmentI18n, sampleReceipt.testEnvironmentI18n)
        && Objects.equals(this.mainEquipment, sampleReceipt.mainEquipment)
        && Objects.equals(this.mainEquipmentI18n, sampleReceipt.mainEquipmentI18n)
        && Objects.equals(this.testOperator, sampleReceipt.testOperator)
        && Objects.equals(this.testOperatorI18n, sampleReceipt.testOperatorI18n)
        && Objects.equals(this.testStartDate, sampleReceipt.testStartDate)
        && Objects.equals(this.testEndDate, sampleReceipt.testEndDate)
        && Objects.equals(this.originalRecordNo, sampleReceipt.originalRecordNo)
        && Objects.equals(this.retestMode, sampleReceipt.retestMode)
        && Objects.equals(this.remark, sampleReceipt.remark)
        && Objects.equals(this.remarkI18n, sampleReceipt.remarkI18n)
        && Objects.equals(this.judgmentBasis, sampleReceipt.judgmentBasis)
        && Objects.equals(this.testingBasis, sampleReceipt.testingBasis)
        && Objects.equals(this.testParameters, sampleReceipt.testParameters)
        && Objects.equals(this.flowStatus, sampleReceipt.flowStatus)
        && Objects.equals(this.flowHistory, sampleReceipt.flowHistory)
        && Objects.equals(this.lastSubmittedBy, sampleReceipt.lastSubmittedBy)
        && Objects.equals(this.lastSubmittedByI18n, sampleReceipt.lastSubmittedByI18n)
        && Objects.equals(this.assigneeId, sampleReceipt.assigneeId)
        && Objects.equals(this.assigneeName, sampleReceipt.assigneeName)
        && Objects.equals(this.assigneeNameI18n, sampleReceipt.assigneeNameI18n)
        && Objects.equals(this.plannedTestDate, sampleReceipt.plannedTestDate)
        && Objects.equals(this.reportCode, sampleReceipt.reportCode)
        && Objects.equals(this.reportDate, sampleReceipt.reportDate)
        && Objects.equals(this.conclusion, sampleReceipt.conclusion)
        && Objects.equals(this.conclusionI18n, sampleReceipt.conclusionI18n)
        && Objects.equals(this.result, sampleReceipt.result)
        && Objects.equals(this.issuedAt, sampleReceipt.issuedAt)
        && Objects.equals(this.createdAt, sampleReceipt.createdAt)
        && Objects.equals(this.updatedAt, sampleReceipt.updatedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        id,
        tenantId,
        contractId,
        commissionCode,
        commissionDate,
        commissionRegisterCode,
        commissionRegisterDate,
        categoryCode,
        projectName,
        projectNameI18n,
        clientUnit,
        clientUnitI18n,
        buildingUnit,
        buildingUnitI18n,
        supervisorUnit,
        supervisorUnitI18n,
        constructionUnit,
        constructionUnitI18n,
        witnessUnit,
        witnessUnitI18n,
        samplingLocation,
        samplingLocationI18n,
        witness,
        witnessI18n,
        witnessPhone,
        inspector,
        inspectorI18n,
        inspectorPhone,
        receivedBy,
        receivedByI18n,
        sampleSource,
        sampleSourceI18n,
        testCategory,
        testCategoryI18n,
        testEnvironment,
        testEnvironmentI18n,
        mainEquipment,
        mainEquipmentI18n,
        testOperator,
        testOperatorI18n,
        testStartDate,
        testEndDate,
        originalRecordNo,
        retestMode,
        remark,
        remarkI18n,
        judgmentBasis,
        testingBasis,
        testParameters,
        flowStatus,
        flowHistory,
        lastSubmittedBy,
        lastSubmittedByI18n,
        assigneeId,
        assigneeName,
        assigneeNameI18n,
        plannedTestDate,
        reportCode,
        reportDate,
        conclusion,
        conclusionI18n,
        result,
        issuedAt,
        createdAt,
        updatedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SampleReceipt {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    tenantId: ").append(toIndentedString(tenantId)).append("\n");
    sb.append("    contractId: ").append(toIndentedString(contractId)).append("\n");
    sb.append("    commissionCode: ").append(toIndentedString(commissionCode)).append("\n");
    sb.append("    commissionDate: ").append(toIndentedString(commissionDate)).append("\n");
    sb.append("    commissionRegisterCode: ")
        .append(toIndentedString(commissionRegisterCode))
        .append("\n");
    sb.append("    commissionRegisterDate: ")
        .append(toIndentedString(commissionRegisterDate))
        .append("\n");
    sb.append("    categoryCode: ").append(toIndentedString(categoryCode)).append("\n");
    sb.append("    projectName: ").append(toIndentedString(projectName)).append("\n");
    sb.append("    projectNameI18n: ").append(toIndentedString(projectNameI18n)).append("\n");
    sb.append("    clientUnit: ").append(toIndentedString(clientUnit)).append("\n");
    sb.append("    clientUnitI18n: ").append(toIndentedString(clientUnitI18n)).append("\n");
    sb.append("    buildingUnit: ").append(toIndentedString(buildingUnit)).append("\n");
    sb.append("    buildingUnitI18n: ").append(toIndentedString(buildingUnitI18n)).append("\n");
    sb.append("    supervisorUnit: ").append(toIndentedString(supervisorUnit)).append("\n");
    sb.append("    supervisorUnitI18n: ").append(toIndentedString(supervisorUnitI18n)).append("\n");
    sb.append("    constructionUnit: ").append(toIndentedString(constructionUnit)).append("\n");
    sb.append("    constructionUnitI18n: ")
        .append(toIndentedString(constructionUnitI18n))
        .append("\n");
    sb.append("    witnessUnit: ").append(toIndentedString(witnessUnit)).append("\n");
    sb.append("    witnessUnitI18n: ").append(toIndentedString(witnessUnitI18n)).append("\n");
    sb.append("    samplingLocation: ").append(toIndentedString(samplingLocation)).append("\n");
    sb.append("    samplingLocationI18n: ")
        .append(toIndentedString(samplingLocationI18n))
        .append("\n");
    sb.append("    witness: ").append(toIndentedString(witness)).append("\n");
    sb.append("    witnessI18n: ").append(toIndentedString(witnessI18n)).append("\n");
    sb.append("    witnessPhone: ").append(toIndentedString(witnessPhone)).append("\n");
    sb.append("    inspector: ").append(toIndentedString(inspector)).append("\n");
    sb.append("    inspectorI18n: ").append(toIndentedString(inspectorI18n)).append("\n");
    sb.append("    inspectorPhone: ").append(toIndentedString(inspectorPhone)).append("\n");
    sb.append("    receivedBy: ").append(toIndentedString(receivedBy)).append("\n");
    sb.append("    receivedByI18n: ").append(toIndentedString(receivedByI18n)).append("\n");
    sb.append("    sampleSource: ").append(toIndentedString(sampleSource)).append("\n");
    sb.append("    sampleSourceI18n: ").append(toIndentedString(sampleSourceI18n)).append("\n");
    sb.append("    testCategory: ").append(toIndentedString(testCategory)).append("\n");
    sb.append("    testCategoryI18n: ").append(toIndentedString(testCategoryI18n)).append("\n");
    sb.append("    testEnvironment: ").append(toIndentedString(testEnvironment)).append("\n");
    sb.append("    testEnvironmentI18n: ")
        .append(toIndentedString(testEnvironmentI18n))
        .append("\n");
    sb.append("    mainEquipment: ").append(toIndentedString(mainEquipment)).append("\n");
    sb.append("    mainEquipmentI18n: ").append(toIndentedString(mainEquipmentI18n)).append("\n");
    sb.append("    testOperator: ").append(toIndentedString(testOperator)).append("\n");
    sb.append("    testOperatorI18n: ").append(toIndentedString(testOperatorI18n)).append("\n");
    sb.append("    testStartDate: ").append(toIndentedString(testStartDate)).append("\n");
    sb.append("    testEndDate: ").append(toIndentedString(testEndDate)).append("\n");
    sb.append("    originalRecordNo: ").append(toIndentedString(originalRecordNo)).append("\n");
    sb.append("    retestMode: ").append(toIndentedString(retestMode)).append("\n");
    sb.append("    remark: ").append(toIndentedString(remark)).append("\n");
    sb.append("    remarkI18n: ").append(toIndentedString(remarkI18n)).append("\n");
    sb.append("    judgmentBasis: ").append(toIndentedString(judgmentBasis)).append("\n");
    sb.append("    testingBasis: ").append(toIndentedString(testingBasis)).append("\n");
    sb.append("    testParameters: ").append(toIndentedString(testParameters)).append("\n");
    sb.append("    flowStatus: ").append(toIndentedString(flowStatus)).append("\n");
    sb.append("    flowHistory: ").append(toIndentedString(flowHistory)).append("\n");
    sb.append("    lastSubmittedBy: ").append(toIndentedString(lastSubmittedBy)).append("\n");
    sb.append("    lastSubmittedByI18n: ")
        .append(toIndentedString(lastSubmittedByI18n))
        .append("\n");
    sb.append("    assigneeId: ").append(toIndentedString(assigneeId)).append("\n");
    sb.append("    assigneeName: ").append(toIndentedString(assigneeName)).append("\n");
    sb.append("    assigneeNameI18n: ").append(toIndentedString(assigneeNameI18n)).append("\n");
    sb.append("    plannedTestDate: ").append(toIndentedString(plannedTestDate)).append("\n");
    sb.append("    reportCode: ").append(toIndentedString(reportCode)).append("\n");
    sb.append("    reportDate: ").append(toIndentedString(reportDate)).append("\n");
    sb.append("    conclusion: ").append(toIndentedString(conclusion)).append("\n");
    sb.append("    conclusionI18n: ").append(toIndentedString(conclusionI18n)).append("\n");
    sb.append("    result: ").append(toIndentedString(result)).append("\n");
    sb.append("    issuedAt: ").append(toIndentedString(issuedAt)).append("\n");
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
