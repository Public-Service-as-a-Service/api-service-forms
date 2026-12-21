package se.sundsvall.forms.service.rule;

import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;
import se.sundsvall.dept44.problem.violations.Violation;
import se.sundsvall.forms.integration.db.model.FormDataEntity;
import se.sundsvall.forms.integration.db.model.FormVersionEntity;
import tools.jackson.databind.json.JsonMapper;

@Component
public class ForbiddenValueRule implements FormDataRule {
	static final String FIELD = "field";
	static final String VALUE = "value";

	private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();

	@Override
	public String getName() {
		return "FORBIDDEN_VALUE";
	}

	@Override
	public String getDescription() {
		return "Stops a field from having a forbidden value.";
	}

	@Override
	public List<Violation> validate(FormDataEntity formData, Map<String, List<String>> parameters) {
		final var field = parameters.get(FIELD).getFirst();
		final var forbiddenValues = parameters.get(VALUE);

		return JsonFields.readValueAsText(formData.getData(), field)
			.filter(fieldValue -> forbiddenValues.stream()
				.anyMatch(fieldValue::equalsIgnoreCase))
			.map(forbiddenFieldValue -> List.of(new Violation(field, "The value'%s' is not allowed".formatted(forbiddenFieldValue))))
			.orElse(List.of());
	}
}
