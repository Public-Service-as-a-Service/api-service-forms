package se.sundsvall.forms.api.model.request;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanEquals;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanHashCode;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;
import static org.hamcrest.CoreMatchers.allOf;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class FormDataRequestTest {

	private static final String FORM_VERSION_ID = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0";
	private static final FormDataRequestStatus STATUS = FormDataRequestStatus.DRAFT;
	private static final String DATA = "{\"firstSickDay\":\"2026-12-01\"}";

	private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

	private static FormDataRequest validRequest() {
		return FormDataRequest.create()
			.withFormVersionId(FORM_VERSION_ID)
			.withStatus(STATUS)
			.withData(DATA);
	}

	// toString is not checked here, since it deliberately leaves out data (see toStringHidesData)
	@Test
	void testBean() {
		org.hamcrest.MatcherAssert.assertThat(FormDataRequest.class, allOf(
			hasValidBeanConstructor(),
			hasValidGettersAndSetters(),
			hasValidBeanHashCode(),
			hasValidBeanEquals()));
	}

	@Test
	void builderPattern() {
		final var request = validRequest();

		assertThat(request.getFormVersionId()).isEqualTo(FORM_VERSION_ID);
		assertThat(request.getStatus()).isEqualTo(STATUS);
		assertThat(request.getData()).isEqualTo(DATA);
		assertThat(request).hasNoNullFieldsOrProperties();
	}

	@Test
	void settersAndGetters() {
		final var request = new FormDataRequest();
		request.setFormVersionId(FORM_VERSION_ID);
		request.setStatus(STATUS);
		request.setData(DATA);

		assertThat(request.getFormVersionId()).isEqualTo(FORM_VERSION_ID);
		assertThat(request.getStatus()).isEqualTo(STATUS);
		assertThat(request.getData()).isEqualTo(DATA);
		assertThat(request).hasNoNullFieldsOrProperties();
	}

	@Test
	void noDirtOnCreatedBean() {
		assertThat(FormDataRequest.create()).hasAllNullFieldsOrProperties();
		assertThat(new FormDataRequest()).hasAllNullFieldsOrProperties();
	}

	@Test
	void toStringHidesData() {
		assertThat(validRequest().toString())
			.contains("formVersionId='" + FORM_VERSION_ID + "'")
			.contains("status=DRAFT")
			.contains("dataLength=" + DATA.length())
			.doesNotContain("firstSickDay");
	}

	@Test
	void validatePopulatedBean() {
		assertThat(validator.validate(validRequest())).isEmpty();
	}

	@Test
	void validateEmptyBean() {
		final var violations = validator.validate(new FormDataRequest());

		assertThat(violations).hasSize(3)
			.extracting(violation -> violation.getPropertyPath().toString(), ConstraintViolation::getMessage)
			.containsExactlyInAnyOrder(
				tuple("formVersionId", "not a valid UUID"),
				tuple("status", "must not be null"),
				tuple("data", "must not be blank"));
	}

	@ParameterizedTest
	@MethodSource("invalidRequests")
	void validateInvalidBean(final FormDataRequest request, final String field) {
		final var violations = validator.validate(request);

		assertThat(violations).hasSize(1);
		assertThat(violations.iterator().next().getPropertyPath()).hasToString(field);
	}

	private static Stream<Arguments> invalidRequests() {
		return Stream.of(
			arguments(validRequest().withFormVersionId(null), "formVersionId"),
			arguments(validRequest().withFormVersionId("not-a-valid-uuid"), "formVersionId"),
			arguments(validRequest().withStatus(null), "status"),
			arguments(validRequest().withData(null), "data"),
			arguments(validRequest().withData(""), "data"),
			arguments(validRequest().withData("   "), "data"));
	}
}
