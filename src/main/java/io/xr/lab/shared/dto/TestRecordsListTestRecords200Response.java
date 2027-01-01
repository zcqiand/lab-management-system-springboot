package io.xr.lab.shared.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.lang.Nullable;

/** TestRecordsListTestRecords200Response */
@JsonTypeName("TestRecords_listTestRecords_200_response")
@Generated(
    value = "org.openapitools.codegen.languages.SpringCodegen",
    comments = "Generator version: 7.24.0")
public class TestRecordsListTestRecords200Response {

  private List<@Valid TestRecord> items = new ArrayList<>();

  private Integer page;

  private Integer pageSize;

  private Long total;

  public TestRecordsListTestRecords200Response() {
    super();
  }

  /** Constructor with only required parameters */
  public TestRecordsListTestRecords200Response(
      List<@Valid TestRecord> items, Integer page, Integer pageSize, Long total) {
    this.items = items;
    this.page = page;
    this.pageSize = pageSize;
    this.total = total;
  }

  public TestRecordsListTestRecords200Response items(List<@Valid TestRecord> items) {
    this.items = items;
    return this;
  }

  public TestRecordsListTestRecords200Response addItemsItem(TestRecord itemsItem) {
    if (this.items == null) {
      this.items = new ArrayList<>();
    }
    this.items.add(itemsItem);
    return this;
  }

  /**
   * Get items
   *
   * @return items
   */
  @NotNull
  @Valid
  @Schema(name = "items", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("items")
  public List<@Valid TestRecord> getItems() {
    return items;
  }

  @JsonProperty("items")
  public void setItems(List<@Valid TestRecord> items) {
    this.items = items;
  }

  public TestRecordsListTestRecords200Response page(Integer page) {
    this.page = page;
    return this;
  }

  /**
   * 通用分页参数；具体语义以各 op 级 @doc 为准。
   *
   * @return page
   */
  @NotNull
  @Schema(
      name = "page",
      example = "1",
      description = "通用分页参数；具体语义以各 op 级 @doc 为准。",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("page")
  public Integer getPage() {
    return page;
  }

  @JsonProperty("page")
  public void setPage(Integer page) {
    this.page = page;
  }

  public TestRecordsListTestRecords200Response pageSize(Integer pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  /**
   * 通用分页参数；具体语义以各 op 级 @doc 为准。
   *
   * @return pageSize
   */
  @NotNull
  @Schema(
      name = "pageSize",
      example = "20",
      description = "通用分页参数；具体语义以各 op 级 @doc 为准。",
      requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("pageSize")
  public Integer getPageSize() {
    return pageSize;
  }

  @JsonProperty("pageSize")
  public void setPageSize(Integer pageSize) {
    this.pageSize = pageSize;
  }

  public TestRecordsListTestRecords200Response total(Long total) {
    this.total = total;
    return this;
  }

  /**
   * Get total
   *
   * @return total
   */
  @NotNull
  @Schema(name = "total", example = "0", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("total")
  public Long getTotal() {
    return total;
  }

  @JsonProperty("total")
  public void setTotal(Long total) {
    this.total = total;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TestRecordsListTestRecords200Response testRecordsListTestRecords200Response =
        (TestRecordsListTestRecords200Response) o;
    return Objects.equals(this.items, testRecordsListTestRecords200Response.items)
        && Objects.equals(this.page, testRecordsListTestRecords200Response.page)
        && Objects.equals(this.pageSize, testRecordsListTestRecords200Response.pageSize)
        && Objects.equals(this.total, testRecordsListTestRecords200Response.total);
  }

  @Override
  public int hashCode() {
    return Objects.hash(items, page, pageSize, total);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TestRecordsListTestRecords200Response {\n");
    sb.append("    items: ").append(toIndentedString(items)).append("\n");
    sb.append("    page: ").append(toIndentedString(page)).append("\n");
    sb.append("    pageSize: ").append(toIndentedString(pageSize)).append("\n");
    sb.append("    total: ").append(toIndentedString(total)).append("\n");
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
