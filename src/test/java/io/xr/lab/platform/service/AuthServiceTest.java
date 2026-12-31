package io.xr.lab.platform.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.xr.harness.junit.Fn;
import io.xr.lab.platform.auth.jwt.LabJwtSigner;
import io.xr.lab.platform.auth.jwt.NimbusLabJwtDecoderFactory;
import io.xr.lab.platform.auth.sso.MenuSnapshotCache;
import io.xr.lab.platform.auth.sso.SaasAuthClient;
import io.xr.lab.platform.auth.sso.SaasAuthException;
import io.xr.lab.platform.auth.sso.SaasMeClient;
import io.xr.lab.platform.auth.sso.SaasMenuMapper;
import io.xr.lab.platform.config.LabConfig;
import io.xr.lab.platform.directory.ConfigUserDirectory;
import io.xr.lab.shared.dto.CurrentUserSession;
import io.xr.lab.shared.dto.LoginRequest;
import io.xr.lab.shared.dto.LoginResponse;
import io.xr.lab.shared.dto.MenuNode;
import io.xr.lab.shared.dto.SwitchTenantRequest;
import java.util.Base64;
import java.util.Map;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;
import org.springframework.security.oauth2.jwt.JwtDecoder;

/**
 * AuthService 单测（B1 认证域 9 I 级，真后端）。
 *
 * <p>用 noop saas 测试替身（{@link NoopSaasClients.NoopSaasAuthClient} + NoopSaasMeClient，原
 * SsoBeansConfig Noop 内部类迁移件），无需 saas 联通。JWT 走真 HMAC HS256 签发，SecretKey ≥32B 满足。
 */
class AuthServiceTest {

  private static final String SECRET =
      "test-lab-jwt-secret-test-lab-jwt-secret-test-lab-jwt-secret"; // ≥32B

  private final LabConfig labConfig =
      new LabConfig(
          new LabConfig.Jwt("lab-test", 3600, 604800),
          new LabConfig.Sso(
              "http://localhost:3000",
              null, // loginUrl 空 → effectiveLoginUrl 回落 saasBase（同旧行为）
              "test-client-id",
              "test-client-secret",
              "00000000-0000-0000-0000-000000000001",
              "http://localhost:5202/api/auth/sso/callback",
              "alice", // 服务账号（密码登录拉菜单快照用，noop saas 下不触网）
              "dev123456",
              "lab-management")); // 5.33：服务账号登录 clientId（LoginRequest 契约必填）

  private final LabJwtSigner jwt = new LabJwtSigner(SECRET, "lab-test", 3600, 604800);
  private final SaasAuthClient saasAuth = new NoopSaasClients.NoopSaasAuthClient();
  private final SaasMeClient saasMe = new NoopSaasClients.NoopSaasMeClient();

  private final AuthService service =
      new AuthService(
          new ConfigUserDirectory(),
          jwt,
          saasAuth,
          saasMe,
          labConfig,
          new MenuSnapshotCache(),
          new SaasMenuMapper());

  @Test
  @Fn({"M01.F05.I01"})
  void login_success_returnsSessionWithTenants() {
    LoginResponse resp = service.login(new LoginRequest().username("alice").password("dev123456"));
    assertNotNull(resp.getToken());
    assertNotNull(resp.getRefreshToken());
    assertEquals("USER-A", resp.getUser().getId());
    assertEquals(3, resp.getTenants().size());
  }

  @Test
  @Fn({"M01.F05.I01"})
  void login_blankFields_throwsBadRequest() {
    assertThrows(
        IllegalArgumentException.class,
        () -> service.login(new LoginRequest().username("").password("x")));
  }

  @Test
  @Fn({"M01.F05.I01"})
  void login_badPassword_throwsUnauthorized() {
    // REQ-2026-023：错凭证由 saas 4xx 拒绝映射 401 INVALID_CREDENTIALS
    // （本地 checkPassword 路径已随代理化退役）。
    AuthService svc =
        new AuthService(
            new ConfigUserDirectory(),
            jwt,
            new NoopSaasClients.NoopSaasAuthClient() {
              @Override
              public SaasAuthClient.LoginBody userLogin(String username, String password) {
                throw new SaasAuthException.InvalidGrant("saas 401 wrong password");
              }
            },
            saasMe,
            labConfig,
            new MenuSnapshotCache(),
            new SaasMenuMapper());
    assertThrows(
        SecurityException.class,
        () -> svc.login(new LoginRequest().username("alice").password("wrong")));
  }

  @Test
  @Fn({"M01.F05.I02"})
  void ssoAuthorize_returnsAuthorizeUrlAndEchoesState() {
    AuthService.SsoAuthResult result =
        service.ssoAuthorize("http://localhost:5201/login", "frontend-csrf-state");
    assertNotNull(result.redirect().getAuthorizeUrl());
    // 2026-08-29 standardized: lab backend no longer pre-fetches code from saas authorize.
    assertTrue(
        result.redirect().getAuthorizeUrl().contains("/login?redirect_uri="),
        "expected 302 to saas login with redirect_uri, got " + result.redirect().getAuthorizeUrl());
    assertTrue(
        result.redirect().getAuthorizeUrl().contains("state=frontend-csrf-state"),
        "expected state echo in authorize url");
    // RFC 6749 §10.12：前端 state 原样透传 saas 回显，前端比对
    assertEquals("frontend-csrf-state", result.redirect().getState());
  }

  /**
   * 2026-09-23 跨前端事故：ssoAuthorize 忽略调用方 redirect_uri、硬用 env LAB_SSO_CALLBACK_REDIRECT（值=lab-react
   * :5202），lab-nextjs(:5201) 选 springboot 时 saas 把 code 送去了 lab-react → 本前端永远拿不到 token → 全部鉴权请求
   * 401、接样管理空列表。 对齐 aspnetcore AuthService.SsoAuthorize：回显调用方 redirect_uri 且 URL 编码。
   */
  @Test
  @Fn({"M01.F05.I02"})
  void ssoAuthorize_echoesCallerRedirectUri_urlEncoded() {
    AuthService.SsoAuthResult result =
        service.ssoAuthorize("http://localhost:5201/login", "frontend-csrf-state");
    String url = result.redirect().getAuthorizeUrl();
    assertTrue(
        url.contains("redirect_uri=http%3A%2F%2Flocalhost%3A5201%2Flogin"),
        "expected caller redirect_uri echoed URL-encoded, got " + url);
    assertFalse(
        url.contains("redirect_uri=http://localhost:5202"),
        "must not leak configured callback base into authorize url, got " + url);
  }

  /** ADR-0019 禁兜底：redirect_uri 缺失必须 throw（aspnetcore 同款），不许静默落 env 值。 */
  @Test
  @Fn({"M01.F05.I02"})
  void ssoAuthorize_blankRedirectUri_throws() {
    assertThrows(
        IllegalArgumentException.class, () -> service.ssoAuthorize("", "frontend-csrf-state"));
  }

  @Test
  @Fn({"M01.F05.I03"})
  void ssoCallback_returnsSaasSession() {
    io.xr.lab.shared.dto.SsoCallbackRequest body =
        new io.xr.lab.shared.dto.SsoCallbackRequest()
            .grantType(io.xr.lab.shared.dto.OAuthGrantType.AUTHORIZATION_CODE)
            .code("dev-code")
            .redirectUri("http://localhost:5202/api/auth/sso/callback")
            .state("frontend-csrf-state");

    LoginResponse resp = service.ssoCallback(body);

    // 2026-09-03 Noop saas fixture 改 UUID 体系：SSO 用户是 upsert 的 saas 身份，
    // 租户来自 saas memberships（1 条 UUID），非 demo TENANT-00x。
    // 2026-10-20 租户标识=tenant_key（人裁「对外交互用 key」）：tenantId=tenantKey（acme）。
    assertEquals("00000000-0000-0000-0000-b00000000001", resp.getUser().getId());
    assertEquals(1, resp.getTenants().size());
    assertEquals("acme", resp.getTenants().get(0).getTenantId());
    assertNotNull(resp.getToken());
    // refresh token 嵌 saas refresh token
    String refreshPayload =
        new String(
            Base64.getUrlDecoder().decode(resp.getRefreshToken().split("\\.")[1]),
            java.nio.charset.StandardCharsets.UTF_8);
    assertTrue(refreshPayload.contains("\"saas_refresh_token\":\"dev-refresh-token\""));
  }

  @Test
  @Fn({"M01.F05.I04"})
  void refresh_roundTripsNewToken() {
    LoginResponse first = service.login(new LoginRequest().username("alice").password("dev123456"));
    LoginResponse second =
        service.refresh(
            new io.xr.lab.shared.dto.RefreshTokenRequest().refreshToken(first.getRefreshToken()));
    assertNotNull(second.getToken());
    // 2026-09-03 Noop fixture UUID 体系：refresh 走 saas 链 upsert，用户是 saas 身份
    assertEquals("00000000-0000-0000-0000-b00000000001", second.getUser().getId());
  }

  @Test
  @Fn({"M01.F05.I04"})
  void refresh_malformedToken_throws() {
    assertThrows(
        SecurityException.class,
        () -> service.refresh(new io.xr.lab.shared.dto.RefreshTokenRequest().refreshToken("junk")));
  }

  // === 1.B⑯ 三缺陷批② refresh 租户保留链（nextjs 6517279 / rails c2e263b 镜像） ===

  private org.springframework.security.oauth2.jwt.JwtDecoder rtDecoder() {
    return NimbusLabJwtDecoderFactory.build(jwt);
  }

  @Test
  @Fn({"M01.F05.I04"})
  void refresh_loginRtEmbedsSelectedTenant() {
    // 发 RT 即嵌已选租户：login 响应 RT payload 带 tenant_id（修前 issueRefresh 两参恒空）
    LoginResponse first = service.login(new LoginRequest().username("alice").password("dev123456"));
    assertEquals(
        "TENANT-001", rtDecoder().decode(first.getRefreshToken()).getClaimAsString("tenant_id"));
  }

  @Test
  @Fn({"M01.F05.I04"})
  void refresh_prefersAuthorizationHeaderClaim() {
    // 链 1 头链优先：Authorization 头 access claim ∈ 快照时压过 RT claim（RT 带异租户）
    LoginResponse first = service.login(new LoginRequest().username("alice").password("dev123456"));
    // 手工造 RT：claim TENANT-999（∉ refresh 链快照 [acme]）；头链 access claim acme
    String rt = jwt.issueRefresh("USER-A", "dev-refresh-token", "TENANT-999");
    String headerToken = jwt.issue("USER-A", "acme");
    LoginResponse second =
        service.refresh(
            new io.xr.lab.shared.dto.RefreshTokenRequest().refreshToken(rt),
            "Bearer " + headerToken);
    assertEquals("acme", rtDecoder().decode(second.getToken()).getClaimAsString("tenant_id"));
    assertEquals(
        "acme", rtDecoder().decode(second.getRefreshToken()).getClaimAsString("tenant_id"));
    assertNotNull(first.getRefreshToken());
  }

  @Test
  @Fn({"M01.F05.I04"})
  void refresh_ghostClaimFallsBackToSnapshotFirst() {
    // 链 3 membership 校验：RT claim ∉ 快照 → 弃用落快照首租户（修前 claim 直接透传）
    String rt = jwt.issueRefresh("USER-A", "dev-refresh-token", "TENANT-999");
    LoginResponse second =
        service.refresh(new io.xr.lab.shared.dto.RefreshTokenRequest().refreshToken(rt), null);
    assertEquals("acme", rtDecoder().decode(second.getToken()).getClaimAsString("tenant_id"));
    assertEquals(
        "acme", rtDecoder().decode(second.getRefreshToken()).getClaimAsString("tenant_id"));
  }

  @Test
  @Fn({"M01.F05.I05"})
  void logout_isNoOp() {
    service.logout(new io.xr.lab.shared.dto.AuthLogoutRequest().token("any"));
    // 无异常即通过
  }

  @Test
  @Fn({"M00.F01.I01"})
  void me_withTenantClaim_respectsClaim() {
    CurrentUserSessionImpl(Map.of("sub", "USER-A", "tenant_id", "TENANT-002"));
  }

  @Test
  @Fn({"M00.F01.I01"})
  void me_withoutTenantClaim_defaultsToFirstTenant() {
    CurrentUserSessionImpl(Map.of("sub", "USER-A"));
  }

  private void CurrentUserSessionImpl(Map<String, Object> claims) {
    io.xr.lab.shared.dto.CurrentUserSession session = service.me(claims);
    assertEquals("USER-A", session.getUser().getId());
    assertEquals(3, session.getTenants().size());
    Object expectedTenant =
        claims.containsKey("tenant_id") ? claims.get("tenant_id") : "TENANT-001";
    assertEquals(expectedTenant, session.getCurrentTenantId());
  }

  @Test
  @Fn({"M00.F02.I01"})
  void switchTenant_issuesTokenWithTenantClaim() {
    LoginResponse resp =
        service.switchTenant(
            Map.of("sub", "USER-A"), new SwitchTenantRequest().tenantId("TENANT-003"));
    assertNotNull(resp.getToken());
    // 真 HMAC 签发：验签 claim 里的 tenant_id
    JwtDecoder decoder = NimbusLabJwtDecoderFactory.build(jwt);
    String tenantClaim = decoder.decode(resp.getToken()).getClaim("tenant_id");
    assertEquals("TENANT-003", tenantClaim);
  }

  @Test
  @Fn({"M00.F02.I01"})
  void switchTenant_unknownTenant_throws404() {
    assertThrows(
        NoSuchElementException.class,
        () ->
            service.switchTenant(
                Map.of("sub", "USER-A"), new SwitchTenantRequest().tenantId("TENANT-999")));
  }

  @Test
  @Fn({"M01.F04.I01"})
  void menus_cacheMiss_throwsMenusUnavailable() {
    // 2026-08-27 起 demo 兜底删除：无 saas 快照（快照过期/拉取失败/重启）→
    // MenusUnavailableException（GlobalExceptionHandler 映射 503），前端回退静态菜单
    assertThrows(
        MenusUnavailableException.class,
        () -> service.menus(Map.of("sub", "USER-A"), "lab-management"));
  }

  @Test
  @Fn({"M01.F04.I01"})
  void menus_cacheHit_returnsSaasSnapshot() {
    // 预填快照：SSO 登录用户的菜单来自缓存（saas 快照映射结果）
    MenuSnapshotCache cache = new MenuSnapshotCache();
    cache.put(
        "USER-A",
        java.util.Map.of(
            "lab-management",
            java.util.List.of(
                new MenuNode().id("m-lab-dash").label("总览").path("/dashboard"),
                new MenuNode().id("grp-res").label("资源管理").icon("resource"))));
    AuthService ssoService =
        new AuthService(
            new ConfigUserDirectory(),
            jwt,
            saasAuth,
            saasMe,
            labConfig,
            cache,
            new SaasMenuMapper());
    java.util.List<MenuNode> menus = ssoService.menus(Map.of("sub", "USER-A"), "lab-management");
    assertEquals(2, menus.size());
    assertEquals("总览", menus.get(0).getLabel());
    assertEquals("资源管理", menus.get(1).getLabel());
  }

  @Test
  @Fn({"M01.F04.I01"})
  void menus_appCodeEn_returnsEnSubtree() {
    // B 案镜像（2026-12-29）：快照双树按 appCode 挑键；en 键返回 en 树
    MenuSnapshotCache cache = new MenuSnapshotCache();
    cache.put(
        "USER-A",
        java.util.Map.of(
            "lab-management",
            java.util.List.of(new MenuNode().id("m-lab-dash").label("总览").path("/dashboard")),
            "lab-management-en",
            java.util.List.of(
                new MenuNode().id("m-lab-dash").label("Dashboard").path("/dashboard"))));
    AuthService ssoService =
        new AuthService(
            new ConfigUserDirectory(),
            jwt,
            saasAuth,
            saasMe,
            labConfig,
            cache,
            new SaasMenuMapper());
    assertEquals(
        "Dashboard",
        ssoService.menus(Map.of("sub", "USER-A"), "lab-management-en").get(0).getLabel());
  }

  @Test
  @Fn({"M01.F04.I01"})
  void menus_appCodeMissingInSnapshot_throws503_notCrossKeyFallback() {
    // B 案：快照存在但键缺失（en 孪生未灌）→ 如实 503，绝不回退 base 树
    MenuSnapshotCache cache = new MenuSnapshotCache();
    cache.put(
        "USER-A",
        java.util.Map.of(
            "lab-management", java.util.List.of(new MenuNode().id("m-lab-dash").label("总览"))));
    AuthService ssoService =
        new AuthService(
            new ConfigUserDirectory(),
            jwt,
            saasAuth,
            saasMe,
            labConfig,
            cache,
            new SaasMenuMapper());
    assertThrows(
        MenusUnavailableException.class,
        () -> ssoService.menus(Map.of("sub", "USER-A"), "lab-management-en"));
  }

  @Test
  @Fn({"M01.F04.I01"})
  void cacheMenus_fillsBothAppCodeKeys_missingKeyStaysEmpty() {
    // B 案镜像：cacheMenus 一次拉整 Map 双键落存；saas 缺的键如实存空树（不跨键 fallback）
    SaasMeClient mapFake =
        new NoopSaasClients.NoopSaasMeClient() {
          @Override
          public java.util.Map<String, java.util.List<SaasMeClient.SaasMenuNode>> listMyMenusMap(
              String saasAccessToken) {
            SaasMeClient.SaasMenuNode zh = new SaasMeClient.SaasMenuNode();
            zh.setId("m1");
            zh.setName("总览");
            SaasMeClient.SaasMenuNode en = new SaasMeClient.SaasMenuNode();
            en.setId("m1");
            en.setName("Dashboard");
            return java.util.Map.of(
                "lab-management",
                java.util.List.of(zh),
                "lab-management-en",
                java.util.List.of(en));
          }
        };
    MenuSnapshotCache cache = new MenuSnapshotCache();
    AuthService ssoService =
        new AuthService(
            new ConfigUserDirectory(),
            jwt,
            saasAuth,
            mapFake,
            labConfig,
            cache,
            new SaasMenuMapper());
    // 密码登录走服务账号链 cacheMenus → 双键落存
    ssoService.login(new LoginRequest().username("alice").password("dev123456"));
    assertEquals("总览", cache.get("USER-A", "lab-management").orElseThrow().get(0).getLabel());
    assertEquals(
        "Dashboard", cache.get("USER-A", "lab-management-en").orElseThrow().get(0).getLabel());
  }

  @Test
  @Fn({"M01.F04.I01"})
  void cacheMenus_fillsSixAppCodeKeys_jaTreeReadable_twinKeysStayEmpty() {
    // 五语补全（2026-12-31，alice-ja 空菜单实付）：cacheMenus 六键落存（base + 五孪生）；
    // saas 只回 -ja → -ja 可读，其余孪生键如实存空树（键缺失才是 miss，不跨键 fallback）
    SaasMeClient mapFake =
        new NoopSaasClients.NoopSaasMeClient() {
          @Override
          public java.util.Map<String, java.util.List<SaasMeClient.SaasMenuNode>> listMyMenusMap(
              String saasAccessToken) {
            SaasMeClient.SaasMenuNode ja = new SaasMeClient.SaasMenuNode();
            ja.setId("m1");
            ja.setName("ダッシュボード");
            return java.util.Map.of("lab-management-ja", java.util.List.of(ja));
          }
        };
    MenuSnapshotCache cache = new MenuSnapshotCache();
    AuthService ssoService =
        new AuthService(
            new ConfigUserDirectory(),
            jwt,
            saasAuth,
            mapFake,
            labConfig,
            cache,
            new SaasMenuMapper());
    ssoService.login(new LoginRequest().username("alice").password("dev123456"));
    assertEquals(
        "ダッシュボード", cache.get("USER-A", "lab-management-ja").orElseThrow().get(0).getLabel());
    // 六键齐全：saas 缺的键如实存空树
    assertTrue(cache.get("USER-A", "lab-management").orElseThrow().isEmpty());
    assertTrue(cache.get("USER-A", "lab-management-tw").orElseThrow().isEmpty());
    assertTrue(cache.get("USER-A", "lab-management-en").orElseThrow().isEmpty());
    assertTrue(cache.get("USER-A", "lab-management-de").orElseThrow().isEmpty());
    assertTrue(cache.get("USER-A", "lab-management-es").orElseThrow().isEmpty());
  }

  @Test
  @Fn({"M01.F04.I01"})
  void menus_nullClaims_throwsMenusUnavailable() {
    // controller 层 currentClaims() 对非 JWT 上下文返回 Map.of() → 同样 503
    assertThrows(MenusUnavailableException.class, () -> service.menus(Map.of(), "lab-management"));
  }

  @Test
  @Fn({"M01.F04.I01"})
  void login_passwordFlow_cachesServiceAccountSnapshot() {
    // 2026-08-27 密码登录也拉快照：dev 用户无 saas 身份，login() 成功后用
    // saas 服务账号（LabConfig.sso 配置）登 saas → 拉 /me/menus → 存 lab userId 快照。
    // noop saas 返回空菜单树 → 快照写入空树（后续 menus() 命中，不再 503）
    MenuSnapshotCache cache = new MenuSnapshotCache();
    AuthService pwdService =
        new AuthService(
            new ConfigUserDirectory(),
            jwt,
            saasAuth,
            saasMe,
            labConfig,
            cache,
            new SaasMenuMapper());
    pwdService.login(new LoginRequest().username("alice").password("dev123456"));
    // login 副作用：快照已写入（noop listMyMenus 返回 List.of() → 空树也算命中）
    assertEquals(1, cache.size());
    // menus() 不再抛 MenusUnavailable（快照命中，即便空树）
    pwdService.menus(Map.of("sub", "USER-A"), "lab-management");
  }

  @Test
  @Fn({"M01.F04.I02"})
  void permissions_returnsAdminFullSet() {
    assertEquals(11, service.permissions().getPermissions().size());
    assertTrue(service.permissions().getPermissions().contains("*"));
  }

  // === M00.F01.I01 租户体系对齐（2026-09-03 设计：aspnetcore 仓
  //     docs/superpowers/specs/2026-09-03-me-tenant-alignment-design.md）===
  // SSO 用户的 me() 必须返回 saas memberships 租户（与 ssoCallback 同体系）。

  @Test
  @Fn({"M00.F01.I01"})
  void me_ssoUser_returnsSaasTenants_sameAsSsoCallback() {
    io.xr.lab.shared.dto.SsoCallbackRequest body =
        new io.xr.lab.shared.dto.SsoCallbackRequest()
            .grantType(io.xr.lab.shared.dto.OAuthGrantType.AUTHORIZATION_CODE)
            .code("dev-code")
            .redirectUri("http://localhost:5202/api/auth/sso/callback")
            .state("st-align-1");
    LoginResponse sso = service.ssoCallback(body);

    CurrentUserSession me = service.me(Map.of("sub", sso.getUser().getId()));

    assertEquals(sso.getTenants().size(), me.getTenants().size());
    assertEquals(sso.getTenants().get(0).getTenantId(), me.getTenants().get(0).getTenantId());
    assertEquals(sso.getTenants().get(0).getTenantId(), me.getCurrentTenantId());
  }

  @Test
  @Fn({"M00.F01.I01"})
  void me_passwordUser_stillReturnsDemoTenants() {
    LoginResponse login = service.login(new LoginRequest().username("alice").password("dev123456"));
    CurrentUserSession me = service.me(Map.of("sub", login.getUser().getId()));
    assertEquals("TENANT-001", me.getTenants().get(0).getTenantId());
    assertEquals(3, me.getTenants().size());
  }

  @Test
  @Fn({"M01.F05.I03"})
  void ssoCallback_tokenCarriesTenantIdClaim() {
    io.xr.lab.shared.dto.SsoCallbackRequest body =
        new io.xr.lab.shared.dto.SsoCallbackRequest()
            .grantType(io.xr.lab.shared.dto.OAuthGrantType.AUTHORIZATION_CODE)
            .code("dev-code")
            .redirectUri("http://localhost:5202/api/auth/sso/callback")
            .state("st-align-2");
    LoginResponse res = service.ssoCallback(body);

    JwtDecoder decoder = NimbusLabJwtDecoderFactory.build(jwt);
    String tenantClaim = decoder.decode(res.getToken()).getClaim("tenant_id");
    assertNotNull(tenantClaim, "ssoCallback access token must carry tenant_id claim");
  }

  // === 2026-09-15 租户显示名（lab-nextjs sso/callback 同款修复推广）===
  // memberships 契约只有 tenantId：SSO/refresh 瞬时持 accessToken 时拉 saas
  // GET /api/v1/admin/tenants 建 tenantId→{name, tenantKey} 映射，填进登录响应
  // tenants 与 membership 快照（me() 同源读取，切换器数据源）。
  // 拉取失败只 warn 不阻塞登录（name 降级 tenantId，与菜单快照同款 best-effort）。

  @Test
  @Fn({"M01.F05.I03"})
  void ssoCallback_tenantsCarryRealNames_notTenantId() {
    io.xr.lab.shared.dto.SsoCallbackRequest body =
        new io.xr.lab.shared.dto.SsoCallbackRequest()
            .grantType(io.xr.lab.shared.dto.OAuthGrantType.AUTHORIZATION_CODE)
            .code("dev-code")
            .redirectUri("http://localhost:5202/api/auth/sso/callback")
            .state("st-tenant-name-1");
    LoginResponse resp = service.ssoCallback(body);

    // 2026-10-20 tenant_key 人裁：tenantId/code=tenantKey（acme），name 富化不变
    assertEquals("acme", resp.getTenants().get(0).getTenantId());
    assertEquals("ACME Corp", resp.getTenants().get(0).getName());
    assertEquals("acme", resp.getTenants().get(0).getCode());
  }

  @Test
  @Fn({"M00.F01.I01"})
  void me_ssoUser_snapshotCarriesRealNames() {
    io.xr.lab.shared.dto.SsoCallbackRequest body =
        new io.xr.lab.shared.dto.SsoCallbackRequest()
            .grantType(io.xr.lab.shared.dto.OAuthGrantType.AUTHORIZATION_CODE)
            .code("dev-code")
            .redirectUri("http://localhost:5202/api/auth/sso/callback")
            .state("st-tenant-name-2");
    service.ssoCallback(body);

    CurrentUserSession me = service.me(Map.of("sub", "00000000-0000-0000-0000-b00000000001"));

    assertEquals("ACME Corp", me.getTenants().get(0).getName());
    assertEquals("acme", me.getTenants().get(0).getCode());
  }

  @Test
  @Fn({"M01.F05.I03"})
  void ssoCallback_tenantListUnavailable_degradesToTenantId() {
    // saas /admin/tenants 5xx：登录不阻塞，name/code 降级回 tenantId
    io.xr.lab.platform.auth.sso.SaasMeClient failing =
        new NoopSaasClients.NoopSaasMeClient() {
          @Override
          public java.util.List<io.xr.lab.platform.auth.sso.SaasMeClient.SaasPlatformTenant>
              listPlatformTenants(String saasAccessToken) {
            throw new io.xr.lab.platform.auth.sso.SaasAuthException.UpstreamUnavailable(
                "saas /admin/tenants 5xx");
          }
        };
    AuthService degraded =
        new AuthService(
            new ConfigUserDirectory(),
            jwt,
            saasAuth,
            failing,
            labConfig,
            new MenuSnapshotCache(),
            new SaasMenuMapper());
    io.xr.lab.shared.dto.SsoCallbackRequest body =
        new io.xr.lab.shared.dto.SsoCallbackRequest()
            .grantType(io.xr.lab.shared.dto.OAuthGrantType.AUTHORIZATION_CODE)
            .code("dev-code")
            .redirectUri("http://localhost:5202/api/auth/sso/callback")
            .state("st-tenant-name-3");

    LoginResponse resp = degraded.ssoCallback(body);

    assertEquals(1, resp.getTenants().size());
    assertEquals("00000000-0000-0000-0000-000000000001", resp.getTenants().get(0).getName());
    assertEquals("00000000-0000-0000-0000-000000000001", resp.getTenants().get(0).getCode());
  }
}
