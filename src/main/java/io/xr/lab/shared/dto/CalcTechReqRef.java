package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** 求值时的判定参照（technical-requirements 行的判定子集） */
@Schema(name = "CalcTechReqRef", description = "求值时的判定参照（technical-requirements 行的判定子集）")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class CalcTechReqRef {

  /** Gets or Sets comparison */
  public enum ComparisonEnum {
    u("≥"),

    u2("≤"),

    RANGE("range");

    private final String value;

    ComparisonEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static ComparisonEnum fromValue(String value) {
      for (ComparisonEnum b : ComparisonEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private ComparisonEnum comparison;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable BigDecimal minValue;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable BigDecimal maxValue;

  /** Gets or Sets valueType */
  public enum ValueTypeEnum {
    NUMERIC("numeric"),

    STRING("string"),

    RANGE("range"),

    FORMULA("formula"),

    MANUAL("manual");

    private final String value;

    ValueTypeEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static ValueTypeEnum fromValue(String value) {
      for (ValueTypeEnum b : ValueTypeEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private @Nullable ValueTypeEnum valueType;

  public CalcTechReqRef() {
    super();
  }

  /** Constructor with only required parameters */
  public CalcTechReqRef(ComparisonEnum comparison) {
    this.comparison = comparison;
  }

  public CalcTechReqRef comparison(ComparisonEnum comparison) {
    this.comparison = comparison;
    return this;
  }

  /**
   * Get comparison
   *
   * @return comparison
   */
  @NotNull
  @Schema(name = "comparison", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("comparison")
  public ComparisonEnum getComparison() {
    return comparison;
  }

  @JsonProperty("comparison")
  public void setComparison(ComparisonEnum comparison) {
    this.comparison = comparison;
  }

  public CalcTechReqRef minValue(@Nullable BigDecimal minValue) {
    this.minValue = minValue;
    return this;
  }

  /**
   * Get minValue
   *
   * @return minValue
   */
  @Valid
  @Schema(name = "minValue", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("minValue")
  public @Nullable BigDecimal getMinValue() {
    return minValue;
  }

  @JsonProperty("minValue")
  public void setMinValue(@Nullable BigDecimal minValue) {
    this.minValue = minValue;
  }

  public CalcTechReqRef maxValue(@Nullable BigDecimal maxValue) {
    this.maxValue = maxValue;
    return this;
  }

  /**
   * Get maxValue
   *
   * @return maxValue
   */
  @Valid
  @Schema(name = "maxValue", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("maxValue")
  public @Nullable BigDecimal getMaxValue() {
    return maxValue;
  }

  @JsonProperty("maxValue")
  public void setMaxValue(@Nullable BigDecimal maxValue) {
    this.maxValue = maxValue;
  }

  public CalcTechReqRef valueType(@Nullable ValueTypeEnum valueType) {
    this.valueType = valueType;
    return this;
  }

  /**
   * Get valueType
   *
   * @return valueType
   */
  @Schema(name = "valueType", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("valueType")
  public @Nullable ValueTypeEnum getValueType() {
    return valueType;
  }

  @JsonProperty("valueType")
  public void setValueType(@Nullable ValueTypeEnum valueType) {
    this.valueType = valueType;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CalcTechReqRef calcTechReqRef = (CalcTechReqRef) o;
    return Objects.equals(this.comparison, calcTechReqRef.comparison)
        && Objects.equals(this.minValue, calcTechReqRef.minValue)
        && Objects.equals(this.maxValue, calcTechReqRef.maxValue)
        && Objects.equals(this.valueType, calcTechReqRef.valueType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(comparison, minValue, maxValue, valueType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CalcTechReqRef {\n");
    sb.append("    comparison: ").append(toIndentedString(comparison)).append("\n");
    sb.append("    minValue: ").append(toIndentedString(minValue)).append("\n");
    sb.append("    maxValue: ").append(toIndentedString(maxValue)).append("\n");
    sb.append("    valueType: ").append(toIndentedString(valueType)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces (except the first line).
   */
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}
