package se.sundsvall.forms.api.model.request;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanEquals;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanHashCode;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanToString;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;
import static org.hamcrest.CoreMatchers.allOf;

class FormVersionRequestTest {

	private static final String JSON_SCHEMA = "{\"type\":\"object\"}";
	private static final String UI_SCHEMA = "{\"ui:order\":[]}";

	private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

	@Test
	void testBean() {
		org.hamcrest.MatcherAssert.assertThat(FormVersionRequest.class, allOf(
				hasValidBeanConstructor(),
				hasValidGettersAndSetters(),
				hasValidBeanHashCode(),
				hasValidBeanEquals(),
				hasValidBeanToString()));
	}

	@Test
	void builderPattern() {
		final var request = FormVersionRequest.create()
				.withJsonSchema(JSON_SCHEMA)
				.withUiSchema(UI_SCHEMA);

		assertThat(request.getJsonSchema()).isEqualTo(JSON_SCHEMA);
		assertThat(request.getUiSchema()).isEqualTo(UI_SCHEMA);
		assertThat(request).hasNoNullFieldsOrProperties();
	}

	@Test
	void settersAndGetters() {
		final var request = new FormVersionRequest();
		request.setJsonSchema(JSON_SCHEMA);
		request.setUiSchema(UI_SCHEMA);

		assertThat(request.getJsonSchema()).isEqualTo(JSON_SCHEMA);
		assertThat(request.getUiSchema()).isEqualTo(UI_SCHEMA);
		assertThat(request).hasNoNullFieldsOrProperties();
	}

	@Test
	void noDirtOnCreatedBean() {
		assertThat(FormVersionRequest.create()).hasAllNullFieldsOrProperties();
		assertThat(new FormVersionRequest()).hasAllNullFieldsOrProperties();
	}

	@Test
	void validatePopulatedBean() {
		final var request = FormVersionRequest.create()
				.withJsonSchema(JSON_SCHEMA)
				.withUiSchema(UI_SCHEMA);

		assertThat(validator.validate(request)).isEmpty();
	}

	// uiSchema is optional
	@Test
	void validateBeanWithoutUiSchema() {
		assertThat(validator.validate(FormVersionRequest.create().withJsonSchema(JSON_SCHEMA))).isEmpty();
	}

	@ParameterizedTest
	@NullAndEmptySource
	@ValueSource(strings = "   ")
	void validateBlankJsonSchema(final String jsonSchema) {
		final var violations = validator.validate(FormVersionRequest.create().withJsonSchema(jsonSchema));

		assertThat(violations).hasSize(1)
				.extracting(violation -> violation.getPropertyPath().toString(), ConstraintViolation::getMessage)
				.containsExactly(tuple("jsonSchema", "must not be blank"));
	}
}
