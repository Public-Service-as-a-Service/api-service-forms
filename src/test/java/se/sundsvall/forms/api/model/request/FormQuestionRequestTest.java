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

class FormQuestionRequestTest {

	private static final String FORM_VERSION_ID = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0";
	private static final String NAME = "firstSickDay";
	private static final String TYPE = "DATE";
	private static final String LABEL = "When was your first sick day?";

	private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

	@Test
	void testBean() {
		org.hamcrest.MatcherAssert.assertThat(FormQuestionRequest.class, allOf(
			hasValidBeanConstructor(),
			hasValidGettersAndSetters(),
			hasValidBeanHashCode(),
			hasValidBeanEquals(),
			hasValidBeanToString()));
	}

	@Test
	void builderPattern() {
		final var request = createRequest();

		assertThat(request.getFormVersionId()).isEqualTo(FORM_VERSION_ID);
		assertThat(request.getName()).isEqualTo(NAME);
		assertThat(request.getPosition()).isEqualTo(1);
		assertThat(request.getType()).isEqualTo(TYPE);
		assertThat(request.getLabel()).isEqualTo(LABEL);
		assertThat(request).hasNoNullFieldsOrProperties();
	}

	@Test
	void settersAndGetters() {
		final var request = new FormQuestionRequest();

		request.setFormVersionId(FORM_VERSION_ID);
		request.setName(NAME);
		request.setPosition(1);
		request.setType(TYPE);
		request.setLabel(LABEL);
		request.setHelpText("Help text");
		request.setPlaceholder("YYYY-MM-DD");
		request.setWidget("DATE_PICKER");
		request.setOptions("MONTHLY,HOURLY");
		request.setRequired(true);
		request.setShowIfQuestionId("2c8f38a6-b492-4037-b7dc-de5bc6c629f0");
		request.setShowIfValue("MONTHLY");

		assertThat(request.getFormVersionId()).isEqualTo(FORM_VERSION_ID);
		assertThat(request.getName()).isEqualTo(NAME);
		assertThat(request.getPosition()).isEqualTo(1);
		assertThat(request.getType()).isEqualTo(TYPE);
		assertThat(request.getLabel()).isEqualTo(LABEL);
		assertThat(request.getHelpText()).isEqualTo("Help text");
		assertThat(request.getPlaceholder()).isEqualTo("YYYY-MM-DD");
		assertThat(request.getWidget()).isEqualTo("DATE_PICKER");
		assertThat(request.getOptions()).isEqualTo("MONTHLY,HOURLY");
		assertThat(request.isRequired()).isTrue();
		assertThat(request.getShowIfQuestionId()).isEqualTo("2c8f38a6-b492-4037-b7dc-de5bc6c629f0");
		assertThat(request.getShowIfValue()).isEqualTo("MONTHLY");
		assertThat(request).hasNoNullFieldsOrProperties();
	}

	@Test
	void noDirtOnCreatedBean() {
		assertThat(FormQuestionRequest.create()).hasAllNullFieldsOrPropertiesExcept("required");
		assertThat(new FormQuestionRequest()).hasAllNullFieldsOrPropertiesExcept("required");
	}

	@Test
	void validatePopulatedBean() {
		assertThat(validator.validate(createRequest())).isEmpty();
	}

	@ParameterizedTest
	@NullAndEmptySource
	@ValueSource(strings = "   ")
	void validateBlankName(final String name) {
		final var violations = validator.validate(
			FormQuestionRequest.create().withName(name));

		assertThat(violations)
			.extracting(violation -> violation.getPropertyPath().toString(), ConstraintViolation::getMessage)
			.contains(tuple("name", "must not be blank"));
	}

	@ParameterizedTest
	@NullAndEmptySource
	@ValueSource(strings = "   ")
	void validateBlankType(final String type) {
		final var violations = validator.validate(
			FormQuestionRequest.create().withType(type));

		assertThat(violations)
			.extracting(violation -> violation.getPropertyPath().toString(), ConstraintViolation::getMessage)
			.contains(tuple("type", "must not be blank"));
	}

	private FormQuestionRequest createRequest() {
		return FormQuestionRequest.create()
			.withFormVersionId(FORM_VERSION_ID)
			.withName(NAME)
			.withPosition(1)
			.withType(TYPE)
			.withLabel(LABEL)
			.withHelpText("Help text")
			.withPlaceholder("YYYY-MM-DD")
			.withWidget("DATE_PICKER")
			.withOptions("{\"options\":[\"YES\",\"NO\"]}")
			.withRequired(true)
			.withShowIfQuestionId("2c8f38a6-b492-4037-b7dc-de5bc6c629f0")
			.withShowIfValue("MONTHLY");
	}
}
