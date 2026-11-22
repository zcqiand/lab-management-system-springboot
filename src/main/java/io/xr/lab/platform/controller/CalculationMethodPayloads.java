package io.xr.lab.platform.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.xr.lab.shared.dto.CalculationMethod;
import java.util.List;
import org.springframework.http.ResponseEntity;

/**
 * CalculationMethod 响应 payload 组装（V018 收口批）。
 *
 * <p>表无 id 列——nextjs 形状真源在 list/single/PUT/POST 响应附加派生 id {@code
 * cr-<objectCode>-<parameterCode>}。生成 DTO 禁改（无 additionalProperties 面）， 故在 controller 出口把 DTO 折叠成
 * JSON 节点树再附派生 id：生成面零触碰， 声明泛型仍为 {@code ResponseEntity<CalculationMethod>}，Spring MVC 按运行时对象
 * （ObjectNode/ArrayNode）序列化，产出与 nextjs 全等形状。
 */
public final class CalculationMethodPayloads {

  private static final ObjectMapper MAPPER = new ObjectMapper();

  private CalculationMethodPayloads() {}

  /** DTO → JSON 对象节点 + 派生 id（nextjs {...row, id} 同形）。 */
  public static ObjectNode withDerivedId(CalculationMethod dto) {
    ObjectNode node = MAPPER.valueToTree(dto);
    node.put("id", "cr-" + dto.getInspectionObjectCode() + "-" + dto.getInspectionParameterCode());
    return node;
  }

  /** 列表 → JSON 数组节点，每行附派生 id（nextjs list 同形；裸数组不分页）。 */
  public static ArrayNode listOf(List<CalculationMethod> dtos) {
    ArrayNode array = MAPPER.createArrayNode();
    for (CalculationMethod dto : dtos) {
      array.add(withDerivedId(dto));
    }
    return array;
  }

  /** JSON 节点体装回声明泛型（运行时按节点树序列化，泛型擦除安全）。 */
  @SuppressWarnings("unchecked")
  public static <T> ResponseEntity<T> okBody(JsonNode body) {
    return (ResponseEntity<T>) (ResponseEntity<?>) ResponseEntity.ok().body(body);
  }

  /** JSON 节点体 + 201（nextjs POST 同款状态码）。 */
  @SuppressWarnings("unchecked")
  public static <T> ResponseEntity<T> createdBody(JsonNode body) {
    return (ResponseEntity<T>)
        (ResponseEntity<?>)
            ResponseEntity.status(org.springframework.http.HttpStatus.CREATED).body(body);
  }
}
