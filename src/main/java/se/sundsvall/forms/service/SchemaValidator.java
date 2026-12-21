package se.sundsvall.forms.service;

import com.networknt.schema.Error;
import com.networknt.schema.SchemaException;
import com.networknt.schema.SchemaRegistry;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;
import se.sundsvall.dept44.problem.Problem;
import se.sundsvall.dept44.problem.violations.ConstraintViolationProblem;
import se.sundsvall.dept44.problem.violations.Violation;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import static com.networknt.schema.SpecificationVersion.DRAFT_2020_12;
import static java.util.Optional.ofNullable;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

/**
 * Validates an answer against the JSON Schema of a form version.
 */
@Component
public class SchemaValidator {

	static final String INVALID_ANSWER = "The answer is not valid JSON";
	static final String INVALID_SCHEMA = "The schema of the form version is not a valid JSON Schema";
	static final String ROOT = "";

	private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();
	private static final SchemaRegistry SCHEMA_REGISTRY = SchemaRegistry.withDefaultDialect(DRAFT_2020_12);

	public List<Violation> validate(final String jsonSchema, final String answer) {
		final var schemaNode = parse(jsonSchema)
			.orElseThrow(() -> Problem.valueOf(INTERNAL_SERVER_ERROR, INVALID_SCHEMA));

		final var answerNode = parse(answer);
		if (answerNode.isEmpty()) {
			return List.of(new Violation(ROOT, INVALID_ANSWER));
		}

		try {
			return SCHEMA_REGISTRY.getSchema(schemaNode)
				.validate(answerNode.get(), context -> context.executionConfig(config -> config.formatAssertionsEnabled(true)))
				.stream()
				.map(this::toViolation)
				.toList();
		} catch (final SchemaException e) {
			throw Problem.valueOf(INTERNAL_SERVER_ERROR, INVALID_SCHEMA);
		}
	}

	public void validateAndThrow(final String jsonSchema, final String answer) {
		final var violations = validate(jsonSchema, answer).stream()
				.map(error -> new Violation(error.field(), error.message()))
				.toList();

		if (!violations.isEmpty()) {
			throw new ConstraintViolationProblem(BAD_REQUEST, violations);
		}
	}

	private Optional<JsonNode> parse(final String json) {
		try {
			return ofNullable(json)
				.map(JSON_MAPPER::readTree)
				.filter(node -> !node.isMissingNode());
		} catch (final JacksonException e) {
			return Optional.empty();
		}
	}

	private Violation toViolation(final Error error) {
		final var field = ofNullable(error.getProperty())
			.map(property -> error.getInstanceLocation().append(property).toString())
			.orElseGet(() -> error.getInstanceLocation().toString());

		return new Violation(field, error.getMessage());
	}

	public record ValidationError(String field, String message) {
	}
}
