package io.xr.lab.platform.controller;

import static io.xr.lab.platform.controller.CalculationMethodPayloads.createdBody;
import static io.xr.lab.platform.controller.CalculationMethodPayloads.listOf;
import static io.xr.lab.platform.controller.CalculationMethodPayloads.okBody;
import static io.xr.lab.platform.controller.CalculationMethodPayloads.withDerivedId;

import io.xr.lab.platform.service.CalculationMethodService;
import io.xr.lab.shared.api.CalculationMethodsApi;
import io.xr.lab.shared.dto.CalculationMethod;
import io.xr.lab.shared.dto.CreateCalculationMethodRequest;
import io.xr.lab.shared.dto.UpdateCalculationMethodRequest;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * M06.F05 计算方法 controller（B2）。5 端点。平台级字典（无 tenant_id），不读 JWT claims。
 *
 * <p>V018 三键 PK（object, parameter, testing_standard_code）语义镜像 nextjs：2 段路径作用于 standard
 * 升序首行（R6-1），DELETE 删该 obj+param 全部 standard 行；POST 缺 standard / dup 三键 → 400 VALIDATION_ERROR，成功
 * 201；list 第三参 testingStandardCode 可选过滤 （契约生成面只声明两参且生成物禁改，故经 RequestContextHolder 读取）。
 */
@RestController
public class CalculationMethodController implements CalculationMethodsApi {

  private final CalculationMethodService service;

  public CalculationMethodController(CalculationMethodService service) {
    this.service = service;
  }

  @Override
  public ResponseEntity<List<CalculationMethod>> calculationMethodsListCalculationMethods(
      String inspectionObjectCode, String inspectionParameterCode) {
    String testingStandardCode = null;
    if (RequestContextHolder.getRequestAttributes()
        instanceof ServletRequestAttributes servletAttributes) {
      testingStandardCode = servletAttributes.getRequest().getParameter("testingStandardCode");
    }
    return okBody(
        listOf(service.list(inspectionObjectCode, inspectionParameterCode, testingStandardCode)));
  }

  @Override
  public ResponseEntity<CalculationMethod> calculationMethodsGetCalculationMethod(
      String inspectionObjectCode, String inspectionParameterCode) {
    return okBody(withDerivedId(service.get(inspectionObjectCode, inspectionParameterCode)));
  }

  @Override
  public ResponseEntity<CalculationMethod> calculationMethodsCreateCalculationMethod(
      CreateCalculationMethodRequest createCalculationMethodRequest) {
    return createdBody(withDerivedId(service.create(createCalculationMethodRequest)));
  }

  @Override
  public ResponseEntity<CalculationMethod> calculationMethodsUpdateCalculationMethod(
      String inspectionObjectCode,
      String inspectionParameterCode,
      UpdateCalculationMethodRequest updateCalculationMethodRequest) {
    return okBody(
        withDerivedId(
            service.update(
                inspectionObjectCode, inspectionParameterCode, updateCalculationMethodRequest)));
  }

  @Override
  public ResponseEntity<Void> calculationMethodsDeleteCalculationMethod(
      String inspectionObjectCode, String inspectionParameterCode) {
    service.delete(inspectionObjectCode, inspectionParameterCode);
    return ResponseEntity.noContent().build();
  }
}
