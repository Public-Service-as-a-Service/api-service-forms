package se.sundsvall.forms.service.rule;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;
import se.sundsvall.dept44.problem.violations.Violation;
import se.sundsvall.forms.integration.db.model.FormVersionEntity;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

@Component
public class NoKalleRule implements FormDataRule {
	static final String FIELD = "/firstname";
	static final String MESSAGE = "Kalle is a bad name! (test rule)";

	private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();

	@Override
	public List<Violation> validate(FormVersionEntity formVersion, String data) {
		var name = readName(data);
		if (name.isEmpty()) {
			return List.of();
		}

		return name.get().equalsIgnoreCase("kalle")
			? List.of(new Violation(FIELD, MESSAGE))
			: List.of();
	}

	private Optional<String> readName(String data) {
		try {
			return Optional.ofNullable(JSON_MAPPER.readTree(data).get("email"))
				.filter(JsonNode::isString)
				.map(JsonNode::asString);
		} catch (JacksonException e) {
			throw new RuntimeException(e);
		}
	}
}
