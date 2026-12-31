package io.xr.lab.platform.auth.sso;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.xr.lab.shared.dto.MenuNode;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

/** B 案镜像（2026-12-29）：快照双树按 appCode 挑键 + appCodeForLocale 选键。正典=lab-nextjs menu-snapshot.ts。 */
class MenuSnapshotCacheTest {

  @Test
  void appCodeForLocale_enFamily_mapsToEnTwinKey() {
    assertEquals("lab-management-en", MenuSnapshotCache.appCodeForLocale("en"));
    assertEquals("lab-management-en", MenuSnapshotCache.appCodeForLocale("en-US"));
    assertEquals("lab-management-en", MenuSnapshotCache.appCodeForLocale("EN-GB"));
  }

  @Test
  void appCodeForLocale_nonEnOrNull_mapsToBaseKey() {
    assertEquals("lab-management", MenuSnapshotCache.appCodeForLocale(null));
    assertEquals("lab-management", MenuSnapshotCache.appCodeForLocale(""));
    assertEquals("lab-management", MenuSnapshotCache.appCodeForLocale("   "));
    assertEquals("lab-management", MenuSnapshotCache.appCodeForLocale("zh-CN"));
    assertEquals("lab-management", MenuSnapshotCache.appCodeForLocale("garbage"));
  }

  /** 五语补全（2026-12-31，alice-ja 空菜单实付）：ja/de/es 族 → 对应 per-locale 孪生键。 */
  @Test
  void appCodeForLocale_jaDeEsFamilies_mapToTwinKeys() {
    assertEquals("lab-management-ja", MenuSnapshotCache.appCodeForLocale("ja"));
    assertEquals("lab-management-ja", MenuSnapshotCache.appCodeForLocale("ja-JP"));
    assertEquals("lab-management-ja", MenuSnapshotCache.appCodeForLocale("JA"));
    assertEquals("lab-management-de", MenuSnapshotCache.appCodeForLocale("de"));
    assertEquals("lab-management-de", MenuSnapshotCache.appCodeForLocale("de-DE"));
    assertEquals("lab-management-es", MenuSnapshotCache.appCodeForLocale("es"));
    assertEquals("lab-management-es", MenuSnapshotCache.appCodeForLocale("es-ES"));
  }

  /** 五语补全：zh-TW 族 → tw 孪生键（AL 头全标签透传后 zh 不再吃掉 -TW 后缀）。 */
  @Test
  void appCodeForLocale_zhTwFamily_mapsToTwTwinKey() {
    assertEquals("lab-management-tw", MenuSnapshotCache.appCodeForLocale("zh-TW"));
    assertEquals("lab-management-tw", MenuSnapshotCache.appCodeForLocale("zh-tw"));
    assertEquals("lab-management-tw", MenuSnapshotCache.appCodeForLocale("zh-tw-Hant"));
  }

  @Test
  void get_existingAppCode_returnsThatSubtree() {
    MenuSnapshotCache cache = new MenuSnapshotCache();
    cache.put(
        "USER-A",
        Map.of(
            "lab-management",
            List.of(new MenuNode().id("m1").label("总览")),
            "lab-management-en",
            List.of(new MenuNode().id("m1").label("Dashboard"))));
    assertEquals("总览", cache.get("USER-A", "lab-management").orElseThrow().get(0).getLabel());
    assertEquals(
        "Dashboard", cache.get("USER-A", "lab-management-en").orElseThrow().get(0).getLabel());
  }

  @Test
  void get_missingAppCodeKey_isEmpty_notCrossKeyFallback() {
    // B 案：语言租户用户没有 base 菜单是合法形态；键缺失 = miss（503），绝不跨键回退
    MenuSnapshotCache cache = new MenuSnapshotCache();
    cache.put("USER-A", Map.of("lab-management", List.of(new MenuNode().id("m1").label("总览"))));
    assertTrue(cache.get("USER-A", "lab-management-en").isEmpty());
  }

  @Test
  void get_unknownUser_isEmpty() {
    assertTrue(new MenuSnapshotCache().get("nobody", "lab-management").isEmpty());
  }
}
