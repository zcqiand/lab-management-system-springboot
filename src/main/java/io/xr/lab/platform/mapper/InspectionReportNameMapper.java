package io.xr.lab.platform.mapper;

import io.xr.lab.platform.entity.InspectionReportNameEntity;
import io.xr.lab.shared.dto.CreateInspectionReportNameRequest;
import io.xr.lab.shared.dto.InspectionReportName;
import io.xr.lab.shared.dto.UpdateInspectionReportNameRequest;

/** 报告名称（M06.F07）DTO ↔ Entity。ext_fields 已随契约摘除（DTO 不再携带，Entity 列不再写入）。 */
public final class InspectionReportNameMapper {

  private InspectionReportNameMapper() {}

  public static InspectionReportName toDto(InspectionReportNameEntity e) {
    return new InspectionReportName()
        .code(e.getCode())
        .name(e.getName())
        .fullName(e.getFullName())
        .templatePath(e.getTemplatePath())
        .summaryName(e.getSummaryName())
        .description(e.getDescription())
        .sortOrder(e.getSortOrder())
        .createdAt(e.getCreatedAt())
        .updatedAt(e.getUpdatedAt());
  }

  public static InspectionReportNameEntity fromCreate(
      CreateInspectionReportNameRequest req, String now) {
    if (req.getCode() == null || req.getName() == null) {
      throw new IllegalArgumentException("code and name are required");
    }
    InspectionReportNameEntity e = new InspectionReportNameEntity();
    e.setCode(req.getCode());
    e.setName(req.getName());
    e.setFullName(req.getFullName());
    e.setTemplatePath(req.getTemplatePath());
    e.setSummaryName(req.getSummaryName());
    e.setDescription(req.getDescription());
    Integer sort = req.getSortOrder();
    e.setSortOrder(sort != null ? sort : 0);
    e.setCreatedAt(now);
    e.setUpdatedAt(now);
    return e;
  }

  public static void applyUpdate(
      InspectionReportNameEntity e, UpdateInspectionReportNameRequest req, String now) {
    if (req.getName() != null) {
      e.setName(req.getName());
    }
    if (req.getFullName() != null) {
      e.setFullName(req.getFullName());
    }
    if (req.getTemplatePath() != null) {
      e.setTemplatePath(req.getTemplatePath());
    }
    if (req.getSummaryName() != null) {
      e.setSummaryName(req.getSummaryName());
    }
    if (req.getDescription() != null) {
      e.setDescription(req.getDescription());
    }
    if (req.getSortOrder() != null) {
      e.setSortOrder(req.getSortOrder());
    }
    e.setUpdatedAt(now);
  }
}
