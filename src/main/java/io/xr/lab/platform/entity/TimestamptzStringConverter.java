package io.xr.lab.platform.entity;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

/**
 * timestamptz 列 ↔ String 双向转换（所有表 created_at / updated_at 统一挂载）。
 *
 * <p>库侧列型为 {@code timestamp(..., withTimezone)}（shared schema.ts 统一定义，全库一致）； 实体端保持 String 承载 DTO 的
 * ISO-8601 序列化形状：读出恒为 UTC（与服务层 {@code OffsetDateTime.now(ZoneOffset.UTC) + ISO_OFFSET_DATE_TIME}
 * 的写入形状一致）， 写入接受带任意偏移的 ISO-8601 字符串折算 Instant。
 */
@Converter(autoApply = false)
public class TimestamptzStringConverter implements AttributeConverter<String, Instant> {

  @Override
  public Instant convertToDatabaseColumn(String attribute) {
    if (attribute == null || attribute.isBlank()) {
      return null;
    }
    return OffsetDateTime.parse(attribute).toInstant();
  }

  @Override
  public String convertToEntityAttribute(Instant dbData) {
    return dbData == null
        ? null
        : dbData.atOffset(ZoneOffset.UTC).format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
  }
}
