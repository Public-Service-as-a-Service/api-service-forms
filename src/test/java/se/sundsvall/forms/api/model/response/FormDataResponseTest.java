package se.sundsvall.forms.api.model.response;

import java.time.OffsetDateTime;
import org.junit.jupiter.api.Test;
import se.sundsvall.forms.integration.db.model.enums.FormDataStatus;

import static java.time.ZoneOffset.UTC;
import static org.assertj.core.api.Assertions.assertThat;

class FormDataResponseTest {

	private static final String ID = "b82bd8ac-1507-4d9a-958d-369261eecc15";
	private static final String FORM_VERSION_ID = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0";
	private static final String DATA = "{\"firstSickDay\":\"2026-12-01\"}";
	private static final String SUBMITTED_BY = "joe01doe";
	private static final OffsetDateTime CREATED_AT = OffsetDateTime.of(2026, 12, 1, 10, 0, 0, 0, UTC);
	private static final OffsetDateTime UPDATED_AT = CREATED_AT.plusHours(1);
	private static final OffsetDateTime SUBMITTED_AT = CREATED_AT.plusHours(2);

	private static FormDataResponse validResponse() {
		return FormDataResponse.builder()
			.withId(ID)
			.withFormVersionId(FORM_VERSION_ID)
			.withStatus(FormDataStatus.SUBMITTED)
			.withData(DATA)
			.withSubmittedBy(SUBMITTED_BY)
			.withCreatedAt(CREATED_AT)
			.withUpdatedAt(UPDATED_AT)
			.withSubmittedAt(SUBMITTED_AT)
			.build();
	}

	@Test
	void testFormDataResponseConstructor() {
		final var response = new FormDataResponse(ID, FORM_VERSION_ID, FormDataStatus.SUBMITTED, DATA, SUBMITTED_BY, CREATED_AT, UPDATED_AT, SUBMITTED_AT);

		assertFormDataResponse(response);
	}

	@Test
	void testFormDataResponseBuilder() {
		final var response = validResponse();

		assertFormDataResponse(response);
	}

	private static void assertFormDataResponse(FormDataResponse response) {
		assertThat(response).hasNoNullFieldsOrProperties();
		assertThat(response.id()).isEqualTo(ID);
		assertThat(response.formVersionId()).isEqualTo(FORM_VERSION_ID);
		assertThat(response.status()).isEqualTo(FormDataStatus.SUBMITTED);
		assertThat(response.data()).isEqualTo(DATA);
		assertThat(response.submittedBy()).isEqualTo(SUBMITTED_BY);
		assertThat(response.createdAt()).isEqualTo(CREATED_AT);
		assertThat(response.updatedAt()).isEqualTo(UPDATED_AT);
		assertThat(response.submittedAt()).isEqualTo(SUBMITTED_AT);
	}

	// @With returns a new copy of original and original is not changed
	@Test
	void testFormDataResponseWith() {
		final var original = validResponse();
		final var copy = original.withStatus(FormDataStatus.COMPLETED);

		assertThat(copy.status()).isEqualTo(FormDataStatus.COMPLETED);
		assertThat(copy.id()).isEqualTo(ID);
		assertThat(copy.data()).isEqualTo(DATA);
		assertThat(original.status()).isEqualTo(FormDataStatus.SUBMITTED);
	}

	@Test
	void testNoDirtOnEmptyFormDataResponseBuilder() {
		assertThat(FormDataResponse.builder().build()).hasAllNullFieldsOrProperties();
	}

	@Test
	void testFormDataResponseToStringHidesData() {
		assertThat(validResponse().toString())
			.contains("id=" + ID)
			.contains("formVersionId=" + FORM_VERSION_ID)
			.contains("status=SUBMITTED")
			.contains("dataLength=" + DATA.length())
			.contains("submittedBy=" + SUBMITTED_BY)
			.contains("createdAt=" + CREATED_AT)
			.contains("updatedAt=" + UPDATED_AT)
			.contains("submittedAt=" + SUBMITTED_AT)
			.doesNotContain("firstSickDay");
	}

	@Test
	void testFormDataResponseToStringWithNullData() {
		assertThat(validResponse().withData(null).toString())
			.contains("dataLength=null");
	}
}
