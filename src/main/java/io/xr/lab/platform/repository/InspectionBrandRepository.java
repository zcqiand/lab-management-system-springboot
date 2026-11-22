package io.xr.lab.platform.repository;

import io.xr.lab.platform.entity.InspectionBrandEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/** V004 — 牌号码表（M04.F09）。 */
public interface InspectionBrandRepository extends JpaRepository<InspectionBrandEntity, String> {

  @Query(
      "SELECT b FROM InspectionBrandEntity b WHERE (:objectCode = '' OR b.inspectionObjectCode = :objectCode)"
          + " AND (:keyword = ''"
          + "   OR LOWER(b.code) LIKE LOWER(CONCAT('%', :keyword, '%'))"
          + "   OR LOWER(b.name) LIKE LOWER(CONCAT('%', :keyword, '%')))"
          + " ORDER BY b.sortOrder, b.code")
  List<InspectionBrandEntity> filter(
      @Param("objectCode") String inspectionObjectCode, @Param("keyword") String keyword);
}
