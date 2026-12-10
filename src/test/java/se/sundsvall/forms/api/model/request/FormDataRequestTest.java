package se.sundsvall.forms.api.model.request;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class FormDataRequestTest {

	private static final String FORM_VERSION_ID = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0";
	private static final String DATA = "{\"firstSickDay\":\"2026-12-01\"}";

	private static Validator validator;

	@BeforeAll
	static void setup() {
		validator = Validation.buildDefaultValidatorFactory().getValidator();
	}

	private static FormDataRequest validRequest() {
		return FormDataRequest.builder()
			.withFormVersionId(FORM_VERSION_ID)
			.withStatus(FormDataRequestStatus.DRAFT)
			.withData(DATA)
			.build();
	}

	@Test
	void testFormDataRequestConstructor() {
		final var request = new FormDataRequest(FORM_VERSION_ID, FormDataRequestStatus.DRAFT, DATA);

		assertFormDataRequest(request);
	}

	@Test
	void testFromDataRequestBuilder() {
		final var request = validRequest();

		assertFormDataRequest(request);
	}

	private static void assertFormDataRequest(FormDataRequest request) {
		assertThat(request).hasNoNullFieldsOrProperties();
		assertThat(request.formVersionId()).isEqualTo(FORM_VERSION_ID);
		assertThat(request.status()).isEqualTo(FormDataRequestStatus.DRAFT);
		assertThat(request.data()).isEqualTo(DATA);
	}

	// @With returns a new copy of original and original is not changed
	@Test
	void testFromDataRequestWith() {
		final var original = validRequest();
		final var copy = original.withStatus(FormDataRequestStatus.SUBMITTED);

		assertThat(copy.status()).isEqualTo(FormDataRequestStatus.SUBMITTED);
		assertThat(copy.data()).isEqualTo(DATA);
		assertThat(original.status()).isEqualTo(FormDataRequestStatus.DRAFT);
	}

	@Test
	void testNoDirtOnEmptyFromDataRequestBuilder() {
		assertThat(FormDataRequest.builder().build()).hasAllNullFieldsOrProperties();
	}

	@Test
	void testFromDataRequestToStringHidesData() {
		assertThat(validRequest().toString())
			.contains("formVersionId=" + FORM_VERSION_ID)
			.contains("status=DRAFT")
			.contains("dataLength=" + DATA.length())
			.doesNotContain("firstSickDay");
	}

	@Test
	void testValidRequest() {
		assertThat(validator.validate(validRequest())).isEmpty();
	}

	@ParameterizedTest
	@MethodSource("invalidRequests")
	void testInvalidRequest(final FormDataRequest request, final String field) {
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
