package io.xr.lab.platform.controller;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.xr.lab.platform.service.AuthService;
import io.xr.lab.shared.dto.LoginRequest;
import io.xr.lab.shared.dto.LoginResponse;
import org.junit.jupiter.api.Test;

/**
 * M01.F05.I06 原生登录端点单测（REQ-2026-023）： AuthController.authNativeLogin 与 web 登录（authLogin）同源——都委派
 * {@link AuthService#login}（同一凭据校验、同一 lab JWT 签发路径）。 service 层语义（saas 4xx→401 / 5xx→502 / 身份租户映射）已在
 * AuthServiceTest 全量覆盖（I01/I06 同源），此处锚定端点层委派契约。
 */
class AuthControllerTest {

  @Test
  void authNativeLogin_delegatesToSameServiceLoginAsWebLogin() {
    AuthService service = mock(AuthService.class);
    LoginRequest request = new LoginRequest().username("alice").password("dev123456");
    LoginResponse response = new LoginResponse();
    when(service.login(request)).thenReturn(response);

    LoginResponse actual = new AuthController(service).authNativeLogin(request).getBody();

    assertSame(response, actual);
    verify(service).login(request);
  }

  /** 1.B⑯②：refresh 端点透传 Authorization 头（保留链链 1 源头，RequestContextHolder 缝）。 */
  @Test
  void authRefresh_passesAuthorizationHeaderToService() {
    AuthService service = mock(AuthService.class);
    io.xr.lab.shared.dto.RefreshTokenRequest request =
        new io.xr.lab.shared.dto.RefreshTokenRequest().refreshToken("rt-1");
    LoginResponse response = new LoginResponse();
    org.springframework.mock.web.MockHttpServletRequest servletRequest =
        new org.springframework.mock.web.MockHttpServletRequest();
    servletRequest.addHeader("Authorization", "Bearer stale-access-token");
    org.springframework.web.context.request.RequestContextHolder.setRequestAttributes(
        new org.springframework.web.context.request.ServletRequestAttributes(servletRequest));
    when(service.refresh(request, "Bearer stale-access-token")).thenReturn(response);
    try {
      LoginResponse actual = new AuthController(service).authRefresh(request).getBody();
      assertSame(response, actual);
      verify(service).refresh(request, "Bearer stale-access-token");
    } finally {
      org.springframework.web.context.request.RequestContextHolder.resetRequestAttributes();
    }
  }

  /** B 案镜像（2026-12-29）：Accept-Language 首主子标签 → appCodeForLocale 挑键（en 头 → en 孪生键）。 */
  @Test
  void authGetMenus_appCodeFromAcceptLanguageHeader_en() {
    AuthService service = mock(AuthService.class);
    org.springframework.mock.web.MockHttpServletRequest servletRequest =
        new org.springframework.mock.web.MockHttpServletRequest();
    servletRequest.addHeader("Accept-Language", "en-US,en;q=0.9");
    org.springframework.web.context.request.RequestContextHolder.setRequestAttributes(
        new org.springframework.web.context.request.ServletRequestAttributes(servletRequest));
    when(service.menus(java.util.Map.of(), "lab-management-en")).thenReturn(java.util.List.of());
    try {
      new AuthController(service).authGetMenus();
      verify(service).menus(java.util.Map.of(), "lab-management-en");
    } finally {
      org.springframework.web.context.request.RequestContextHolder.resetRequestAttributes();
    }
  }

  /** B 案镜像：无 Accept-Language 头 → base 键（zh 全兼容，响应形状不变）。 */
  @Test
  void authGetMenus_noHeader_fallsBackToBaseAppCode() {
    AuthService service = mock(AuthService.class);
    when(service.menus(java.util.Map.of(), "lab-management")).thenReturn(java.util.List.of());
    new AuthController(service).authGetMenus();
    verify(service).menus(java.util.Map.of(), "lab-management");
  }
}
