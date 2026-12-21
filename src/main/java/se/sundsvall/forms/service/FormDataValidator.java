package se.sundsvall.forms.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import se.sundsvall.dept44.problem.violations.ConstraintViolationProblem;
import se.sundsvall.dept44.problem.violations.Violation;
import se.sundsvall.forms.integration.db.model.FormVersionEntity;
import se.sundsvall.forms.service.rule.FormDataRule;

/**
 * Validates FormData against SchemaValidator and applied rules. If violations are found a ConstraintViolationProblem
 * is thrown with a list of Violations.
 */
@Component
public class FormDataValidator {
	private final SchemaValidator schemaValidator;
	private final Map<String, FormDataRule> rulesByName = new HashMap<>();

	public FormDataValidator(final SchemaValidator schemaValidator, final List<FormDataRule> rules) {
		this.schemaValidator = schemaValidator;
		rules.forEach(rule -> {
			if (rulesByName.putIfAbsent(rule.getName(), rule) != null) {
				throw new IllegalStateException("Duplicate rule name '%s' not allowed.".formatted(rule.getName()));
			}
		});
	}

	public void validate(FormVersionEntity formVersion, final String data) {
		final var violations = new ArrayList<Violation>();

		schemaValidator.validate(formVersion.getJsonSchema(), data).stream()
			.map(error -> new Violation(error.field(), error.message()))
			.forEach(violations::add);

		// rules.forEach(rule -> violations.addAll(rule.validate(formVersion, data)));

		if (!violations.isEmpty()) {
			throw ConstraintViolationProblem.builder()
				.withStatus(HttpStatus.BAD_REQUEST)
				.withViolations(violations)
				.build();
		}
	}
}
