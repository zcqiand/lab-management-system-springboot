package io.xr.lab.platform.repository;

import io.xr.lab.platform.entity.TechnicalRequirementEntity;
import io.xr.lab.platform.entity.TechnicalRequirementKey;
import io.xr.lab.shared.dto.RequirementVerificationStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * V005 — 技术要求（M06.F06）。无 tenant_id（2026-11-09 人裁 tech_req 归全局共享——nextjs R6-3 同语义；2026-11-18 账 11
 * 追补摘除）；list 支持 4 过滤（object/parameter/standard/status）。
 *
 * <p>PK 是业务三键 + V020 变体族 8 列。
 */
public interface TechnicalRequirementRepository
    extends JpaRepository<TechnicalRequirementEntity, TechnicalRequirementKey> {

  @Query(
      "SELECT t FROM TechnicalRequirementEntity t"
          + " WHERE (:objectCode IS NULL OR t.inspectionObjectCode = :objectCode)"
          + " AND (:parameterCode IS NULL OR t.inspectionParameterCode = :parameterCode)"
          + " AND (:standardCode IS NULL OR t.judgmentStandardCode = :standardCode)"
          + " AND (:status IS NULL OR t.verificationStatus = :status)"
          + " ORDER BY t.sortOrder, t.inspectionObjectCode,"
          + " t.inspectionParameterCode, t.judgmentStandardCode,"
          + " t.brand, t.model, t.spec, t.grade, t.sieve")
  List<TechnicalRequirementEntity> filter(
      @Param("objectCode") String inspectionObjectCode,
      @Param("parameterCode") String inspectionParameterCode,
      @Param("standardCode") String judgmentStandardCode,
      @Param("status") RequirementVerificationStatus status);
}
