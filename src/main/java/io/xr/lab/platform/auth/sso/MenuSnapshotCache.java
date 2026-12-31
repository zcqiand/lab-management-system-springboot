package io.xr.lab.platform.auth.sso;

import io.xr.lab.shared.dto.MenuNode;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

/**
 * MenuSnapshotCache — SSO/refresh 时拉取的 saas 菜单快照，按 userId 进程内缓存。
 *
 * <p>背景（ADR-0008 B1 + 菜单统一走后端）：saas 无 client_credentials、lab 库无 menus 表， 唯一拿到「按用户角色过滤的菜单」的时点是 SSO
 * 回调/refresh 时瞬时持有 saas accessToken。 在那两个时点顺手调一次 saas /api/v1/me/menus，映射成契约 MenuNode 后存入本缓存； GET
 * /api/auth/menus 按 JWT sub 读，miss（密码登录/过期/重启）回退静态 demo 菜单。
 *
 * <p>局限（单实例部署下可接受）：进程内缓存多实例不共享；TTL 30min 后需 refresh 或重登 重新填充。菜单变更生效时延 = min(refresh 周期, TTL)。
 */
@Component
public class MenuSnapshotCache {

  /** 快照记录：菜单双树（B 案 Record<appCode, 树>）+ 过期时刻。 */
  record MenuSnapshot(Map<String, List<MenuNode>> menusByAppCode, Instant expiresAt) {}

  private final ConcurrentHashMap<String, MenuSnapshot> store = new ConcurrentHashMap<>();
  private final Clock clock;
  private final Duration ttl;

  public MenuSnapshotCache() {
    this(Clock.systemUTC(), Duration.ofMinutes(30));
  }

  /** 测试用构造器（可注入假时钟与短 TTL）。 */
  MenuSnapshotCache(Clock clock, Duration ttl) {
    this.clock = clock;
    this.ttl = ttl;
  }

  /**
   * B 案选键（2026-12-29 镜像波，正典=lab-nextjs menu-snapshot.ts）：locale → 菜单 appCode 键映射。
   * 五语补全（2026-12-31，alice-ja 空菜单实付）：saas per-locale client 六语齐全（oauth_client seeds-i18n）， 原映射只接了 en
   * 腿 → ja/tw/de/es 用户全空菜单。en/ja/de/es 族（含子标签，大小写不敏感）→ 对应 per-locale 孪生键；zh 族拆分 zh-TW →
   * -tw，zh/zh-CN（默认）→ {@link #LAB_APP_CODE}；其余（含 null/空串/乱值）→ base。
   * 入参吃全标签（"zh-TW"/"ja-JP"），调用方勿再截首主子标签。分工：语言租户孪生行管「有没有」（saas 侧数据）， Accept-Language
   * 头管「取哪份」（本侧选键）——两通道互补，任一侧缺失都是如实空。
   */
  public static String appCodeForLocale(String locale) {
    String norm = locale == null ? null : locale.trim().toLowerCase(java.util.Locale.ROOT);
    if (norm == null || norm.isEmpty()) {
      return LAB_APP_CODE;
    }
    // zh 族拆分在前：zh-TW → -tw；zh/zh-CN/zh-HK 等其余 → base。
    if (norm.equals("zh-tw") || norm.startsWith("zh-tw-")) {
      return "lab-management-tw";
    }
    for (String key : new String[] {"en", "ja", "de", "es"}) {
      if (norm.equals(key) || norm.startsWith(key + "-")) {
        return "lab-management-" + key;
      }
    }
    return LAB_APP_CODE;
  }

  /** lab 家族在 saas 注册的 appCode（seeds apps.json）。 */
  public static final String LAB_APP_CODE = "lab-management";

  /** B 案 en 孪生键（saas 语言租户 per-locale client）。 */
  public static final String LAB_APP_CODE_EN = "lab-management-en";

  /**
   * B 案五语补全（2026-12-31，alice-ja 空菜单实付）：saas per-locale 孪生键全集。 新语言进家族须三处同批：saas client
   * 注册、本清单、appCodeForLocale。
   */
  public static final java.util.List<String> PER_LOCALE_APP_CODES =
      java.util.List.of(
          "lab-management-tw",
          LAB_APP_CODE_EN,
          "lab-management-ja",
          "lab-management-de",
          "lab-management-es");

  /** 写入/覆盖某用户的菜单快照（B 案双树 Map；调用方对 saas 缺键落空树，不跨键 fallback）。 */
  public void put(String userId, Map<String, List<MenuNode>> menusByAppCode) {
    if (userId == null || menusByAppCode == null) {
      return;
    }
    store.put(userId, new MenuSnapshot(Map.copyOf(menusByAppCode), clock.instant().plus(ttl)));
  }

  /** 读某用户的未过期快照按 appCode 取树；miss/过期/键缺失返回 empty（调用方回退静态菜单）。 */
  public Optional<List<MenuNode>> get(String userId, String appCode) {
    if (userId == null) {
      return Optional.empty();
    }
    MenuSnapshot snap = store.get(userId);
    if (snap == null) {
      return Optional.empty();
    }
    if (clock.instant().isAfter(snap.expiresAt())) {
      store.remove(userId);
      return Optional.empty();
    }
    List<MenuNode> tree = snap.menusByAppCode().get(appCode);
    return tree == null ? Optional.empty() : Optional.of(tree);
  }

  /** 当前缓存条目数（监控/测试用）。 */
  public int size() {
    return store.size();
  }

  /** 供 Map copy 需要的只读视图（测试用）。 */
  Map<String, MenuSnapshot> snapshot() {
    return Map.copyOf(store);
  }
}
