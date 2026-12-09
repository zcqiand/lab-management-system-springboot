package io.xr.lab.platform.auth.jwt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.xr.harness.junit.Fn;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtException;

/**
 * LabJwtSigner 单测 — 真 HMAC HS256 签发/验证。
 *
 * <p>覆盖：
 *
 * <ul>
 *   <li>access token 签发 → NimbusJwtDecoder 解出 → claims 命中
 *   <li>refresh token 签发（typ=refresh, saas_refresh_token claim 内嵌）
 *   <li>篡改 payload 验签失败
 *   <li>缺 / 弱 JWT_SIGNING_KEY 构造抛 {@link IllegalStateException}
 * </ul>
 */
class LabJwtSignerTest {

  private static final String SECRET =
      "test-lab-jwt-secret-test-lab-jwt-secret-test-lab-jwt-secret"; // ≥32B

  @Test
  @Fn({"M01.F05.I01", "M01.F05.I02", "M01.F05.I03", "M01.F05.I04"})
  void issue_accessToken_signedWithHS256_decodesSuccessfully() {
    LabJwtSigner signer = new LabJwtSigner(SECRET, "lab-test", 3600, 604800);
    JwtDecoder decoder = NimbusLabJwtDecoderFactory.build(signer);

    String token = signer.issue("USER-A", "TENANT-002");
    assertNotNull(token);
    String[] parts = token.split("\\.");
    assertEquals(3, parts.length, "JWT must have 3 dot-separated segments");
    assertEquals("HS256", decoder.decode(token).getHeaders().get("alg"));

    Map<String, Object> claims = decoder.decode(token).getClaims();
    assertEquals("USER-A", claims.get("sub"));
    assertEquals("TENANT-002", claims.get("tenant_id"));
    assertEquals("access", claims.get("typ"));
    assertEquals("lab-test", claims.get("iss"));
  }

  @Test
  @Fn({"M01.F05.I04"})
  void issueRefresh_embedsSaasRefreshToken() {
    LabJwtSigner signer = new LabJwtSigner(SECRET, "lab-test", 3600, 604800);
    JwtDecoder decoder = NimbusLabJwtDecoderFactory.build(signer);

    String token = signer.issueRefresh("USER-A", "saas-rt-xyz");
    Map<String, Object> claims = decoder.decode(token).getClaims();
    assertEquals("refresh", claims.get("typ"));
    assertEquals("saas-rt-xyz", claims.get("saas_refresh_token"));
    assertEquals("USER-A", claims.get("sub"));
  }

  /**
   * 1.B⑯ 三缺陷批② signer 面（nextjs 6517279 / rails c2e263b 镜像）：tenant 重载嵌 RT claim（两参旧签名不嵌，存量兼容面不动）+
   * verify ignoreExpiration 过期放行（保留链头链 只信签名不信时效）。
   */
  @Test
  @Fn({"M01.F05.I04"})
  void issueRefresh_tenantOverloadAndVerifyIgnoreExpiration() throws Exception {
    LabJwtSigner signer = new LabJwtSigner(SECRET, "lab-test", 3600, 604800);
    JwtDecoder decoder = NimbusLabJwtDecoderFactory.build(signer);

    // 三参重载：RT payload 嵌 tenant_id
    String withTenant = signer.issueRefresh("USER-A", "saas-rt-xyz", "TENANT-001");
    assertEquals("TENANT-001", decoder.decode(withTenant).getClaims().get("tenant_id"));
    // 两参旧签名：不带 tenant_id（存量调用兼容）
    String bare = signer.issueRefresh("USER-A", "saas-rt-xyz");
    assertEquals(null, decoder.decode(bare).getClaims().get("tenant_id"));

    // 手拼已过期 access（exp 过去 1h，TreeMap 字典序 payload 同款）：
    // 默认 verify 过期拒（Nimbus 镜像），ignoreExpiration=true 放行且 claim 命中
    long now = java.time.Instant.now().getEpochSecond() - 7200;
    String payload =
        "{\"exp\":"
            + (now - 3600)
            + ",\"iat\":"
            + now
            + ",\"iss\":\"lab-test\",\"sub\":\"USER-A\",\"tenant_id\":\"TENANT-001\",\"typ\":\"access\"}";
    javax.crypto.Mac mac = javax.crypto.Mac.getInstance("HmacSHA256");
    mac.init(
        new javax.crypto.spec.SecretKeySpec(
            SECRET.getBytes(java.nio.charset.StandardCharsets.UTF_8), "HmacSHA256"));
    String signingInput =
        java.util.Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(
                    "{\"alg\":\"HS256\",\"typ\":\"JWT\"}"
                        .getBytes(java.nio.charset.StandardCharsets.UTF_8))
            + "."
            + java.util.Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(payload.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    String sig =
        java.util.Base64.getUrlEncoder()
            .withoutPadding()
            .encodeToString(
                mac.doFinal(signingInput.getBytes(java.nio.charset.StandardCharsets.UTF_8)));
    String expired = signingInput + "." + sig;

    assertThrows(IllegalArgumentException.class, () -> signer.verify(expired));
    Map<String, Object> expiredClaims = signer.verify(expired, true);
    assertEquals("TENANT-001", expiredClaims.get("tenant_id"));
  }

  @Test
  @Fn({"M01.F05.I01"})
  void tamperedPayload_signatureRejected() {
    LabJwtSigner signer = new LabJwtSigner(SECRET, "lab-test", 3600, 604800);
    JwtDecoder decoder = NimbusLabJwtDecoderFactory.build(signer);
    String token = signer.issue("USER-A", null);

    // 篡改 payload: 把最后 1 字符翻转
    String[] parts = token.split("\\.");
    char[] payloadBytes = parts[1].toCharArray();
    payloadBytes[0] = payloadBytes[0] == 'A' ? 'B' : 'A';
    String tampered = parts[0] + "." + new String(payloadBytes) + "." + parts[2];

    assertThrows(JwtException.class, () -> decoder.decode(tampered));
  }

  @Test
  void missingSecret_throwsAtConstruction() {
    IllegalStateException ex =
        assertThrows(
            IllegalStateException.class, () -> new LabJwtSigner(null, "lab-test", 3600, 604800));
    assertTrue(ex.getMessage().contains("JWT_SIGNING_KEY"));
  }

  @Test
  void tooShortSecret_throwsAtConstruction() {
    assertThrows(
        IllegalStateException.class, () -> new LabJwtSigner("short", "lab-test", 3600, 604800));
  }
}
