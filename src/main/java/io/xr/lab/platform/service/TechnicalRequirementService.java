package io.xr.lab.platform.service;

import io.xr.lab.platform.entity.TechnicalRequirementEntity;
import io.xr.lab.platform.entity.TechnicalRequirementKey;
import io.xr.lab.platform.mapper.TechnicalRequirementMapper;
import io.xr.lab.platform.repository.TechnicalRequirementRepository;
import io.xr.lab.shared.dto.CreateTechnicalRequirementRequest;
import io.xr.lab.shared.dto.RequirementVerificationStatus;
import io.xr.lab.shared.dto.TechnicalRequirement;
import io.xr.lab.shared.dto.UpdateTechnicalRequirementRequest;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;

/**
 * M06.F06 技术要求。PK 是业务三键 + V020 变体族 8 列；无 tenant_id（2026-11-09 人裁
 * tech_req 归全局共享——nextjs R6-3 同语义；2026-11-18 账 11 追补摘除）。
 *
 * <p>list 支持 4 过滤（object/parameter/standard/status）；get/delete 按业务三键。
 */
@Service
public class TechnicalRequirementService {

  private final TechnicalRequirementRepository repo;

  public TechnicalRequirementService(TechnicalRequirementRepository repo) {
    this.repo = repo;
  }

  public List<TechnicalRequirement> list(
      String inspectionObjectCode,
      String inspectionParameterCode,
      String judgmentStandardCode,
      RequirementVerificationStatus status) {
    return repo
        .filter(inspectionObjectCode, inspectionParameterCode, judgmentStandardCode, status)
        .stream()
        .map(TechnicalRequirementMapper::toDto)
        .toList();
  }

  public TechnicalRequirement get(
      String inspectionObjectCode,
      String inspectionParameterCode,
      String judgmentStandardCode) {
    TechnicalRequirementKey key =
        new TechnicalRequirementKey(
            inspectionObjectCode, inspectionParameterCode, judgmentStandardCode);
    return TechnicalRequirementMapper.toDto(
        repo.findById(key)
            .orElseThrow(
                () ->
                    new NoSuchElementException(
                        "TechnicalRequirement not found: "
                            + inspectionObjectCode
                            + "/"
                            + inspectionParameterCode
                            + "/"
                            + judgmentStandardCode)));
  }

  public TechnicalRequirement create(CreateTechnicalRequirementRequest req) {
    String now = nowIso();
    return TechnicalRequirementMapper.toDto(
        repo.save(TechnicalRequirementMapper.fromCreate(req, now)));
  }

  public TechnicalRequirement update(
      String inspectionObjectCode,
      String inspectionParameterCode,
      String judgmentStandardCode,
      UpdateTechnicalRequirementRequest req) {
    TechnicalRequirementEntity entity =
        repo.findById(
                new TechnicalRequirementKey(
                    inspectionObjectCode, inspectionParameterCode, judgmentStandardCode))
            .orElseThrow(
                () ->
                    new NoSuchElementException(
                        "TechnicalRequirement not found: "
                            + inspectionObjectCode
                            + "/"
                            + inspectionParameterCode
                            + "/"
                            + judgmentStandardCode));
    TechnicalRequirementMapper.applyUpdate(entity, req, nowIso());
    return TechnicalRequirementMapper.toDto(repo.save(entity));
  }

  public void delete(
      String inspectionObjectCode,
      String inspectionParameterCode,
      String judgmentStandardCode) {
    TechnicalRequirementKey key =
        new TechnicalRequirementKey(
            inspectionObjectCode, inspectionParameterCode, judgmentStandardCode);
    if (!repo.existsById(key)) {
      throw new NoSuchElementException(
          "TechnicalRequirement not found: "
              + inspectionObjectCode
              + "/"
              + inspectionParameterCode
              + "/"
              + judgmentStandardCode);
    }
    repo.deleteById(key);
  }

  private static String nowIso() {
    return java.time.OffsetDateTime.now(java.time.ZoneOffset.UTC)
        .format(java.time.format.DateTimeFormatter.ISO_OFFSET_DATE_TIME);
  }
}
