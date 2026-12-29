package io.xr.lab.platform.mapper;

import com.fasterxml.jackson.core.type.TypeReference;
import java.util.Map;

/**
 * refdata-i18n ①数据孪生（2026-12-29 Task 7）：*_i18n jsonb 列 passthrough 解析 helper。
 *
 * 列语义（shared drizzle/0002）：nullable 无默认——null = 未灌翻译。出参 passthrough
 * 与 nextjs oracle 同形：列 null ⇒ DTO 字段 null ⇒ Jackson NON_NULL 缺省省键。
 * 禁空 map 兜底（`{}` 透出 = CT 四方比对 body 分叉，2026-12-29 实付）。
 */
public final class RefdataI18n {

  private RefdataI18n() {}

  private static final com.fasterxml.jackson.databind.ObjectMapper MAPPER =
      new com.fasterxml.jackson.databind.ObjectMapper();

  private static final TypeReference<Map<String, String>> TYPE =
      new TypeReference<>() {};

  /** 列 null/blank → null（缺省省键）；否则解析 Map，坏 JSON 亦如实 null 不兜底。 */
  public static Map<String, String> parseStringMap(String json) {
    if (json == null || json.isBlank()) {
      return null;
    }
    try {
      return MAPPER.readValue(json, TYPE);
    } catch (java.io.IOException e) {
      return null;
    }
  }
}
