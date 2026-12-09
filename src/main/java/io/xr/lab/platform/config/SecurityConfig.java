package io.xr.lab.platform.config;

import io.xr.lab.platform.auth.jwt.LabJwtSigner;
import io.xr.lab.platform.auth.jwt.NimbusLabJwtDecoderFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.server.resource.web.BearerTokenResolver;
import org.springframework.security.oauth2.server.resource.web.DefaultBearerTokenResolver;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

/**
 * B1 安全基座（对齐 saas-springboot SecurityConfig 惯例）。
 *
 * <p>放行匿名端点：login / refresh / sso/**。其余 /api/auth/**（me / menus / permissions / switch-tenant /
 * logout）需 Bearer。业务端点（B2 起）默认 authenticated。
 *
 * <p>JWT decoder 由 {@link NimbusLabJwtDecoderFactory} 构造（HS256 真签名验证,覆盖原 DevJwtDecoder 的 alg=none
 * 直通漏洞）。
 */
@Configuration
public class SecurityConfig {

  @Value(
      "${lab.cors.allowed-origins:http://localhost:5173,http://localhost:5174,http://localhost:3000}")
  private String allowedOriginsCsv;

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http.csrf(csrf -> csrf.disable())
        .cors(cors -> cors.configurationSource(corsConfigurationSource()))
        .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(
            authz ->
                authz
                    // M01.F05.I06 原生登录（REQ-2026-003 Q4-C）：非浏览器密码通道，
                    // 与 login 同为匿名入口（漏放行 = JWT 过滤器先 401，controller 到不了）。
                    .requestMatchers(
                        "/api/auth/login",
                        "/api/auth/native-login",
                        "/api/auth/refresh",
                        "/api/auth/sso/**")
                    .permitAll()
                    // /actuator/health 是 Docker HEALTHCHECK + deploy 脚本探针，必须匿名。
                    // 教训（saas-springboot v0.1.7）：漏了这行探针 401，deploy 120 次
                    // wget 全失败，看起来像 wait 太短，根因在此。
                    .requestMatchers("/actuator/**")
                    .permitAll()
                    // REQ-2026-001：根路径跳转 + Swagger UI 匿名入口（基础设施端点，不进功能树）。
                    // 与 /actuator/** 同性质：metadata/跳转，无业务副作用；漏放行 = UI 401 而
                    // controller 200 的家族已知指纹。
                    .requestMatchers(
                        "/",
                        "/swagger-ui",
                        "/swagger-ui.html",
                        "/swagger-ui/**",
                        "/v3/api-docs/**",
                        "/health")
                    .permitAll()
                    .anyRequest()
                    .authenticated())
        .oauth2ResourceServer(
            o -> o.bearerTokenResolver(refreshLenientBearerResolver()).jwt(jwt -> {}));
    return http.build();
  }

  @Bean
  public CorsConfigurationSource corsConfigurationSource() {
    CorsConfiguration config = new CorsConfiguration();
    for (String origin : allowedOriginsCsv.split(",")) {
      String trimmed = origin.trim();
      if (!trimmed.isEmpty()) {
        config.addAllowedOrigin(trimmed);
      }
    }
    config.addAllowedMethod("*");
    config.addAllowedHeader("*");
    // 前端 axios 全局 withCredentials=true（http-client.ts），credentials mode=include 时
    // 浏览器要求响应带 Access-Control-Allow-Credentials: true，否则拒收。origin 已是
    // 显式白名单（非 *），与 credentials 组合合规。
    config.setAllowCredentials(true);
    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", config);
    return source;
  }

  /**
   * 1.B⑯② refresh 路由让路：refresh 请求携带的可能是已过期 access（保留链链 1 源头） ——过滤器层不吃这个头（返回 null=匿名放行到 permitAll），由
   * AuthService.refresh 自行 ignoreExpiration 验签（nextjs 无过滤器资源服务器，nextjs 同语义在 service 层
   * 达成）。其余路由照旧解析。不设此件=过期头在过滤器层 401，头链不可达。
   */
  private BearerTokenResolver refreshLenientBearerResolver() {
    DefaultBearerTokenResolver delegate = new DefaultBearerTokenResolver();
    return request -> {
      String uri = request.getRequestURI();
      if (uri.startsWith("/api/auth/refresh")) {
        return null;
      }
      return delegate.resolve(request);
    };
  }

  /** 真签 HS256 JWT decoder。 */
  @Bean
  public JwtDecoder jwtDecoder(LabJwtSigner signer) {
    return NimbusLabJwtDecoderFactory.build(signer);
  }
}
