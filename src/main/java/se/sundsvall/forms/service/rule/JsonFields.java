package se.sundsvall.forms.service.rule;

import java.util.Optional;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

/**
 * Help-class for JsonFields
 */
public final class JsonFields {
	private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();

	public static Optional<String> findTextField(final String json, final String field) {
		try {
			return Optional.ofNullable(json)
				.map(JSON_MAPPER::readTree)
				.map(node -> node.at(field))
				.filter(JsonNode::isString)
				.map(JsonNode::asString);
		} catch (JacksonException e) {
			throw new RuntimeException(e);
		}
	}

	private JsonFields() {};
}
