package io.xr.lab.platform.controller;

import io.xr.lab.platform.service.TechnicalRequirementService;
import io.xr.lab.shared.api.TechnicalRequirementsApi;
import io.xr.lab.shared.dto.CreateTechnicalRequirementRequest;
import io.xr.lab.shared.dto.RequirementVerificationStatus;
import io.xr.lab.shared.dto.TechnicalRequirement;
import io.xr.lab.shared.dto.UpdateTechnicalRequirementRequest;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 * M06.F06 技术要求 controller（B2）。5 端点。无 tenant_id（2026-11-09 人裁 tech_req 归全局
 * 共享——nextjs R6-3 同语义：认证但不过滤；2026-11-18 账 11 追补摘除）。
 */
@RestController
public class TechnicalRequirementController implements TechnicalRequirementsApi {

  private final TechnicalRequirementService service;

  public TechnicalRequirementController(TechnicalRequirementService service) {
    this.service = service;
  }

  @Override
  public ResponseEntity<List<TechnicalRequirement>> technicalRequirementsListTechnicalRequirements(
      String inspectionObjectCode,
      String inspectionParameterCode,
      String judgmentStandardCode,
      RequirementVerificationStatus verificationStatus) {
    return ResponseEntity.ok(
        service.list(
            inspectionObjectCode,
            inspectionParameterCode,
            judgmentStandardCode,
            verificationStatus));
  }

  @Override
  public ResponseEntity<TechnicalRequirement> technicalRequirementsGetTechnicalRequirement(
      String inspectionObjectCode, String inspectionParameterCode, String judgmentStandardCode) {
    return ResponseEntity.ok(
        service.get(inspectionObjectCode, inspectionParameterCode, judgmentStandardCode));
  }

  @Override
  public ResponseEntity<TechnicalRequirement> technicalRequirementsCreateTechnicalRequirement(
      CreateTechnicalRequirementRequest createTechnicalRequirementRequest) {
    return ResponseEntity.ok(service.create(createTechnicalRequirementRequest));
  }

  @Override
  public ResponseEntity<TechnicalRequirement> technicalRequirementsUpdateTechnicalRequirement(
      String inspectionObjectCode,
      String inspectionParameterCode,
      String judgmentStandardCode,
      UpdateTechnicalRequirementRequest updateTechnicalRequirementRequest) {
    return ResponseEntity.ok(
        service.update(
            inspectionObjectCode,
            inspectionParameterCode,
            judgmentStandardCode,
            updateTechnicalRequirementRequest));
  }

  @Override
  public ResponseEntity<Void> technicalRequirementsDeleteTechnicalRequirement(
      String inspectionObjectCode, String inspectionParameterCode, String judgmentStandardCode) {
    service.delete(inspectionObjectCode, inspectionParameterCode, judgmentStandardCode);
    return ResponseEntity.noContent().build();
  }
}
