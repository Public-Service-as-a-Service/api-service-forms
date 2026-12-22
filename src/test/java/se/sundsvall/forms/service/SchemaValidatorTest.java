package se.sundsvall.forms.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import se.sundsvall.dept44.problem.Problem;
import se.sundsvall.dept44.problem.violations.ConstraintViolationProblem;
import se.sundsvall.dept44.problem.violations.Violation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;
import static se.sundsvall.forms.service.SchemaValidator.INVALID_ANSWER;
import static se.sundsvall.forms.service.SchemaValidator.INVALID_SCHEMA;
import static se.sundsvall.forms.service.SchemaValidator.ROOT;

/**
 * Tests for {@link SchemaValidator}.
 */
class SchemaValidatorTest {

	private static final SchemaValidator SCHEMA_VALIDATOR = new SchemaValidator();

	private static final String SCHEMA = """
		{
			"$schema": "https://json-schema.org/draft/2020-12/schema",
			"type": "object",
			"properties": {
				"employmentType": { "type": "string", "enum": ["MONTHLY", "HOURLY"] }
			},
			"required": ["employmentType"],
			"if": {
				"properties": { "employmentType": { "const": "MONTHLY" } },
				"required": ["employmentType"]
			},
			"then": {
				"properties": { "firstSickDay": { "type": "string", "format": "date" } },
				"required": ["firstSickDay"]
			}
		}
		""";

	@Test
	void validate() {
		final var answer = """
			{ "employmentType": "MONTHLY", "firstSickDay": "2026-12-01" }
			""";

		assertThat(SCHEMA_VALIDATOR.validate(SCHEMA, answer)).isEmpty();
	}

	@Test
	void validate_conditionalFieldNotRequired() {
		final var answer = """
			{ "employmentType": "HOURLY" }
			""";

		assertThat(SCHEMA_VALIDATOR.validate(SCHEMA, answer)).isEmpty();
	}

	@Test
	void validate_conditionalFieldMissing() {
		final var answer = """
			{ "employmentType": "MONTHLY" }
			""";

		assertThat(SCHEMA_VALIDATOR.validate(SCHEMA, answer))
			.extracting(Violation::field)
			.containsExactly("/firstSickDay");
	}

	@Test
	void validate_requiredFieldMissing() {
		assertThat(SCHEMA_VALIDATOR.validate(SCHEMA, "{}"))
			.extracting(Violation::field)
			.containsExactly("/employmentType");
	}

	@Test
	void validate_invalidFormat() {
		final var answer = """
			{ "employmentType": "MONTHLY", "firstSickDay": "2026-13-45" }
			""";

		assertThat(SCHEMA_VALIDATOR.validate(SCHEMA, answer))
			.extracting(Violation::field)
			.containsExactly("/firstSickDay");
	}

	@ParameterizedTest
	@NullAndEmptySource
	@ValueSource(strings = "{ not json")
	void validate_invalidAnswer(final String answer) {
		assertThat(SCHEMA_VALIDATOR.validate(SCHEMA, answer))
			.containsExactly(new Violation(ROOT, INVALID_ANSWER));
	}

	@ParameterizedTest
	@NullAndEmptySource
	@ValueSource(strings = "{ not json")
	void validate_invalidSchemaJson(final String jsonSchema) {
		assertThatThrownBy(() -> SCHEMA_VALIDATOR.validate(jsonSchema, "{}"))
			.isInstanceOf(Problem.class)
			.hasFieldOrPropertyWithValue("status", INTERNAL_SERVER_ERROR)
			.hasMessageContaining(INVALID_SCHEMA);
	}

	@Test
	void validate_unresolvableReference() {
		final var jsonSchema = """
			{ "$ref": "#/$defs/missing" }
			""";

		assertThatThrownBy(() -> SCHEMA_VALIDATOR.validate(jsonSchema, "{}"))
			.isInstanceOf(Problem.class)
			.hasFieldOrPropertyWithValue("status", INTERNAL_SERVER_ERROR)
			.hasMessageContaining(INVALID_SCHEMA);
	}

	@Test
	void validateAndThrow_valid() {
		final var answer = """
			{ "employmentType": "MONTHLY", "firstSickDay": "2026-12-01" }
			""";

		assertThatNoException().isThrownBy(() -> SCHEMA_VALIDATOR.validateAndThrow(SCHEMA, answer));
	}

	@ParameterizedTest
	@ValueSource(strings = {
		"""
			{ "firstname": "", "lastname": "" }
			""",
		"{}"
	})
	void validateAndThrow_multipleProblems(final String answer) {
		final String jsonSchema = """
			{
				"$schema": "https://json-schema.org/draft/2020-12/schema",
				"type": "object",
				"properties": {
					"firstname": { "type": "string", "minLength": 1 },
					"lastname": { "type": "string", "minLength": 1 }
				},
				"required": ["firstname", "lastname"]
			}
			""";
		assertThatThrownBy(() -> SCHEMA_VALIDATOR.validateAndThrow(jsonSchema, answer))
			.isInstanceOfSatisfying(ConstraintViolationProblem.class, problem -> {
				assertThat(problem.getStatus()).isEqualTo(BAD_REQUEST);
				assertThat(problem.getViolations())
					.extracting(Violation::field)
					.containsExactlyInAnyOrder("/firstname", "/lastname");
			});
	}
}
