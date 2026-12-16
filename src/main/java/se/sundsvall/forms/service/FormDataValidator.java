package se.sundsvall.forms.service;

import java.util.ArrayList;
import java.util.List;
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
	private final SchemaValidator SCHEMA_VALIDATOR;
	private final List<FormDataRule> rules;

	public FormDataValidator(final SchemaValidator SCHEMA_VALIDATOR, final List<FormDataRule> rules) {
		this.SCHEMA_VALIDATOR = SCHEMA_VALIDATOR;
		this.rules = rules;
	}

	public void validate(FormVersionEntity formVersion, final String data) {
		final var violations = new ArrayList<Violation>();

		SCHEMA_VALIDATOR.validate(formVersion.getJsonSchema(), data).stream()
			.map(error -> new Violation(error.field(), error.message()))
			.forEach(violations::add);

		rules.forEach(rule -> violations.addAll(rule.validate(formVersion, data)));

		if (!violations.isEmpty()) {
			throw ConstraintViolationProblem.builder()
				.withStatus(HttpStatus.BAD_REQUEST)
				.withViolations(violations)
				.build();
		}
	}
}
