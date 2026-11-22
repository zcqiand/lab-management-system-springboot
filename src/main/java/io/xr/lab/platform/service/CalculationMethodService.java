package io.xr.lab.platform.service;

import io.xr.lab.platform.entity.CalculationMethodEntity;
import io.xr.lab.platform.entity.CalculationMethodKey;
import io.xr.lab.platform.mapper.CalculationMethodMapper;
import io.xr.lab.platform.repository.CalculationMethodRepository;
import io.xr.lab.shared.dto.CalculationMethod;
import io.xr.lab.shared.dto.CreateCalculationMethodRequest;
import io.xr.lab.shared.dto.UpdateCalculationMethodRequest;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * M06.F05 计算方法。平台级字典（无 tenant_id，per V012 备注）。
 *
 * <p>V018 三键 PK（object, parameter, testing_standard_code）而契约路径只 2 段 —— 语义镜像 nextjs（形状真源
 * db-queries-calc-techreq.ts）：GET/PUT 作用于 standard 升序 首行（R6-1），DELETE 删该 obj+param 全部 standard
 * 行，POST 缺 standard / dup 三键 → 400 VALIDATION_ERROR（R6-2 fail-fast，修 live 23502 → 500 实锤）。
 */
@Service
public class CalculationMethodService {

  private final CalculationMethodRepository repo;

  public CalculationMethodService(CalculationMethodRepository repo) {
    this.repo = repo;
  }

  public List<CalculationMethod> list(
      String inspectionObjectCode, String inspectionParameterCode, String testingStandardCode) {
    return repo.filter(inspectionObjectCode, inspectionParameterCode, testingStandardCode).stream()
        .map(CalculationMethodMapper::toDto)
        .toList();
  }

  public CalculationMethod get(String inspectionObjectCode, String inspectionParameterCode) {
    return CalculationMethodMapper.toDto(
        firstRowOrThrow(inspectionObjectCode, inspectionParameterCode));
  }

  public CalculationMethod create(CreateCalculationMethodRequest req) {
    String standard = req.getTestingStandardCode();
    // R6-2：库列 NN 且 PK 成员 + FK，缺 standard 无法落库——400 指名（禁兜底，修 live 500）
    if (standard == null || standard.isBlank()) {
      throw new DomainValidationException("testingStandardCode 必填（库列非空且为主键成员）");
    }
    CalculationMethodKey key =
        new CalculationMethodKey(
            req.getInspectionObjectCode(), req.getInspectionParameterCode(), standard);
    if (repo.findById(key).isPresent()) {
      throw new DomainValidationException("计算方法已存在（object+parameter+standard）");
    }
    String now = nowIso();
    return CalculationMethodMapper.toDto(repo.save(CalculationMethodMapper.fromCreate(req, now)));
  }

  public CalculationMethod update(
      String inspectionObjectCode,
      String inspectionParameterCode,
      UpdateCalculationMethodRequest req) {
    CalculationMethodEntity entity = firstRowOrThrow(inspectionObjectCode, inspectionParameterCode);
    CalculationMethodMapper.applyUpdate(entity, req, nowIso());
    return CalculationMethodMapper.toDto(repo.save(entity));
  }

  @Transactional
  public void delete(String inspectionObjectCode, String inspectionParameterCode) {
    // 镜像 nextjs deleteCalcMethodDb：删该 obj+param 全部 standard 行；未命中 → 404
    int deleted = repo.deleteByObjectAndParameter(inspectionObjectCode, inspectionParameterCode);
    if (deleted == 0) {
      throw new NoSuchElementException(
          "CalculationMethod not found: " + inspectionObjectCode + "/" + inspectionParameterCode);
    }
  }

  private CalculationMethodEntity firstRowOrThrow(String obj, String param) {
    return repo.findFirstByInspectionObjectCodeAndInspectionParameterCodeOrderByTestingStandardCodeAsc(
            obj, param)
        .orElseThrow(
            () -> new NoSuchElementException("CalculationMethod not found: " + obj + "/" + param));
  }

  private static String nowIso() {
    return java.time.OffsetDateTime.now(java.time.ZoneOffset.UTC)
        .format(java.time.format.DateTimeFormatter.ISO_OFFSET_DATE_TIME);
  }
}
