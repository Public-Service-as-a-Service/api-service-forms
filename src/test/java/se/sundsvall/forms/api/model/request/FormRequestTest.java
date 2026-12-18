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

class FormRequestTest {

	private static final String FORM_KEY = "sjukfranvaro";
	private static final String NAME = "Anmälan om sjukfrånvaro";
	private static final String DESCRIPTION = "Form for reporting sick leave";
	private static final String OWNER = "Lön och pension";
	private static final String TARGET_ROLE = "EMPLOYEE";
	private static final String TARGET_NAMESPACE = "LOP";
	private static final String TARGET_CASE_TYPE = "SICK_LEAVE";

	private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

	@Test
	void testBean() {
		org.hamcrest.MatcherAssert.assertThat(FormRequest.class, allOf(
			hasValidBeanConstructor(),
			hasValidGettersAndSetters(),
			hasValidBeanHashCode(),
			hasValidBeanEquals(),
			hasValidBeanToString()));
	}

	@Test
	void builderPattern() {
		final var request = createRequest();

		assertRequest(request);
		assertThat(request).hasNoNullFieldsOrProperties();
	}

	@Test
	void settersAndGetters() {
		final var request = new FormRequest();
		request.setFormKey(FORM_KEY);
		request.setName(NAME);
		request.setDescription(DESCRIPTION);
		request.setOwner(OWNER);
		request.setTargetRole(TARGET_ROLE);
		request.setTargetNamespace(TARGET_NAMESPACE);
		request.setTargetCaseType(TARGET_CASE_TYPE);

		assertRequest(request);
		assertThat(request).hasNoNullFieldsOrProperties();
	}

	@Test
	void noDirtOnCreatedBean() {
		assertThat(FormRequest.create()).hasAllNullFieldsOrProperties();
		assertThat(new FormRequest()).hasAllNullFieldsOrProperties();
	}

	@Test
	void validatePopulatedBean() {
		assertThat(validator.validate(createRequest())).isEmpty();
	}

	// Only formKey and name are required
	@Test
	void validateBeanWithOnlyRequiredFields() {
		assertThat(validator.validate(FormRequest.create().withFormKey(FORM_KEY).withName(NAME))).isEmpty();
	}

	@ParameterizedTest
	@NullAndEmptySource
	@ValueSource(strings = "   ")
	void validateBlankFormKey(final String formKey) {
		final var violations = validator.validate(createRequest().withFormKey(formKey));

		assertThat(violations).hasSize(1)
			.extracting(violation -> violation.getPropertyPath().toString(), ConstraintViolation::getMessage)
			.containsExactly(tuple("formKey", "must not be blank"));
	}

	@ParameterizedTest
	@NullAndEmptySource
	@ValueSource(strings = "   ")
	void validateBlankName(final String name) {
		final var violations = validator.validate(createRequest().withName(name));

		assertThat(violations).hasSize(1)
			.extracting(violation -> violation.getPropertyPath().toString(), ConstraintViolation::getMessage)
			.containsExactly(tuple("name", "must not be blank"));
	}

	private static FormRequest createRequest() {
		return FormRequest.create()
			.withFormKey(FORM_KEY)
			.withName(NAME)
			.withDescription(DESCRIPTION)
			.withOwner(OWNER)
			.withTargetRole(TARGET_ROLE)
			.withTargetNamespace(TARGET_NAMESPACE)
			.withTargetCaseType(TARGET_CASE_TYPE);
	}

	private static void assertRequest(final FormRequest request) {
		assertThat(request.getFormKey()).isEqualTo(FORM_KEY);
		assertThat(request.getName()).isEqualTo(NAME);
		assertThat(request.getDescription()).isEqualTo(DESCRIPTION);
		assertThat(request.getOwner()).isEqualTo(OWNER);
		assertThat(request.getTargetRole()).isEqualTo(TARGET_ROLE);
		assertThat(request.getTargetNamespace()).isEqualTo(TARGET_NAMESPACE);
		assertThat(request.getTargetCaseType()).isEqualTo(TARGET_CASE_TYPE);
	}
}
