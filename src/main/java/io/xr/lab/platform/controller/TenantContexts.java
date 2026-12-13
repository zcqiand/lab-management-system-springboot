package io.xr.lab.platform.controller;

import io.xr.lab.platform.directory.ConfigUserDirectory;
import java.util.Map;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

/**
 * tenant claim 读取 helper（REQ-2026-044 批② ADR-0061：原挂 InspectionCatalogController 的两个静态方法随 M04
 * 摘面退役，B3 五 controller 仍依赖，拆出单挂——语义 verbatim 保留）。
 */
public final class TenantContexts {

  private TenantContexts() {}

  static Map<String, Object> currentClaims() {
    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    if (auth instanceof JwtAuthenticationToken token && token.getToken() != null) {
      Jwt jwt = token.getToken();
      return jwt.getClaims();
    }
    return Map.of();
  }

  /** 静态访问 helper：其它 controller 复用，从 SecurityContext 读 tenant_id claim 缺省回退 directory 默认租户。 */
  public static String currentTenantIdOrDefaultStatic(ConfigUserDirectory directory) {
    Map<String, Object> claims = currentClaims();
    Object t = claims.get("tenant_id");
    if (t != null && !t.toString().isEmpty()) {
      return t.toString();
    }
    return directory.defaultTenant().getTenantId();
  }
}
