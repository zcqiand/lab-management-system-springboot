package io.xr.lab.platform.repository;

import io.xr.lab.platform.entity.CalculationMethodEntity;
import io.xr.lab.platform.entity.CalculationMethodKey;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * V009 — 计算方法（M06.F05）。平台级字典（无 tenant_id）。
 *
 * <p>V018 三键 PK（object, parameter, testing_standard_code）：list 三参独立等值过滤、 ORDER BY standard asc（镜像
 * nextjs db-queries-calc-techreq.listCalcMethodsDb）； 2 键寻址取 standard 升序首行（R6-1）；DELETE 按 obj+param
 * 删全部 standard 行。
 */
public interface CalculationMethodRepository
    extends JpaRepository<CalculationMethodEntity, CalculationMethodKey> {

  @Query(
      "SELECT r FROM CalculationMethodEntity r"
          + " WHERE (:objectCode IS NULL OR r.inspectionObjectCode = :objectCode)"
          + " AND (:parameterCode IS NULL OR r.inspectionParameterCode = :parameterCode)"
          + " AND (:standardCode IS NULL OR r.testingStandardCode = :standardCode)"
          + " ORDER BY r.testingStandardCode")
  List<CalculationMethodEntity> filter(
      @Param("objectCode") String inspectionObjectCode,
      @Param("parameterCode") String inspectionParameterCode,
      @Param("standardCode") String testingStandardCode);

  /** 2 键路径 = standard 升序首行（R6-1，镜像 nextjs getCalcMethodDb/updateCalcMethodDb）。 */
  Optional<CalculationMethodEntity>
      findFirstByInspectionObjectCodeAndInspectionParameterCodeOrderByTestingStandardCodeAsc(
          String inspectionObjectCode, String inspectionParameterCode);

  /** DELETE 2 键路径 = 删该 obj+param 全部 standard 行，返回行数（镜像 nextjs deleteCalcMethodDb）。 */
  @Modifying
  @Query(
      "DELETE FROM CalculationMethodEntity r"
          + " WHERE r.inspectionObjectCode = :objectCode"
          + " AND r.inspectionParameterCode = :parameterCode")
  int deleteByObjectAndParameter(
      @Param("objectCode") String inspectionObjectCode,
      @Param("parameterCode") String inspectionParameterCode);
}
