package se.sundsvall.forms.service.rule;

import java.math.BigDecimal;
import java.util.Optional;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

/**
 * Help-class for JsonFields. Reads value of a pointer in a JSON answer (e.g. "/address/city")
 */
public final class JsonFields {
	private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();

	public static Optional<JsonNode> readNode(final String json, final String pointer) {
		try {
			return Optional.ofNullable(json)
				.map(JSON_MAPPER::readTree)
				.map(node -> node.at(pointer))
				.filter(node -> !node.isMissingNode() && !node.isNull());
		} catch (final JacksonException e) {
			return Optional.empty();
		}
	}

	public static Optional<String> readText(final String json, final String pointer) {
		return readNode(json, pointer)
			.filter(JsonNode::isString)
			.map(JsonNode::asString);
	}

	public static Optional<String> readValueAsText(final String json, final String pointer) {
		return readNode(json, pointer)
			.filter(JsonNode::isValueNode)
			.map(JsonNode::asString);
	}

	public static Optional<BigDecimal> readNumber(final String json, final String pointer) {
		return readNode(json, pointer)
			.filter(JsonNode::isNumber)
			.map(JsonNode::decimalValue);
	}

	public static Optional<Boolean> readBoolean(final String json, final String pointer) {
		return readNode(json, pointer)
			.filter(JsonNode::isBoolean)
			.map(JsonNode::booleanValue);
	}

	private JsonFields() {}
}
