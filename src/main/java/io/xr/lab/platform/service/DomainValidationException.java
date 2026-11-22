package io.xr.lab.platform.service;

/**
 * 业务校验失败（缺必填/键冲突等）→ 400 VALIDATION_ERROR。
 *
 * <p>镜像 nextjs route 层 fail-fast 语义（R6-2：契约可空 × 库 NN+PK 的张力不兜底，缺列直接 400 指名，绝不让 23502 落成
 * 500）。GlobalExceptionHandler 负责映射。
 */
public class DomainValidationException extends RuntimeException {

  private static final long serialVersionUID = 1L;

  public DomainValidationException(String message) {
    super(message);
  }
}
