package se.sundsvall.forms.api.model.response;

import java.time.OffsetDateTime;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.sundsvall.forms.integration.db.model.enums.FormDataStatus;

import static com.google.code.beanmatchers.BeanMatchers.*;
import static java.time.ZoneOffset.UTC;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.CoreMatchers.allOf;

class FormDataResponseTest {

	private static final String ID = "b82bd8ac-1507-4d9a-958d-369261eecc15";
	private static final String FORM_VERSION_ID = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0";
	private static final String DATA = "{\"firstSickDay\":\"2026-11-29\"}";
	private static final FormDataStatus STATUS = FormDataStatus.SUBMITTED;
	private static final String SUBMITTED_BY = "joe01doe";
	private static final OffsetDateTime CREATED_AT = OffsetDateTime.of(2026, 12, 1, 10, 0, 0, 0, UTC);
	private static final OffsetDateTime UPDATED_AT = CREATED_AT.plusHours(1);
	private static final OffsetDateTime SUBMITTED_AT = CREATED_AT.plusHours(2);
	private static final AtomicInteger SEQUENCE = new AtomicInteger();

	@BeforeAll
	static void setup() {
		registerValueGenerator(() -> CREATED_AT.plusDays(SEQUENCE.incrementAndGet()), OffsetDateTime.class);
	}

	@Test
	void testBean() {
		org.hamcrest.MatcherAssert.assertThat(FormDataResponse.class, allOf(
			hasValidBeanConstructor(),
			hasValidGettersAndSetters(),
			hasValidBeanHashCode(),
			hasValidBeanEquals()));
	}

	@Test
	void toStringHidesData() {
		assertThat(validResponse().toString())
			.contains("id='" + ID + "'")
			.contains("formVersionId='" + FORM_VERSION_ID + "'")
			.contains("status=SUBMITTED")
			.contains("dataLength=" + DATA.length())
			.contains("submittedBy='" + SUBMITTED_BY + "'")
			.contains("createdAt=" + CREATED_AT)
			.contains("updatedAt=" + UPDATED_AT)
			.contains("submittedAt=" + SUBMITTED_AT)
			.doesNotContain("2026-11-29");
	}

	@Test
	void testFormDataResponseToStringWithNullData() {
		assertThat(validResponse().withData(null).toString())
			.contains("dataLength=null");
	}

	@Test
	void builderPattern() {
		final var response = validResponse();

		assertFormDataResponse(response);
	}

	private static FormDataResponse validResponse() {
		return FormDataResponse.create()
			.withId(ID)
			.withFormVersionId(FORM_VERSION_ID)
			.withStatus(STATUS)
			.withData(DATA)
			.withSubmittedBy(SUBMITTED_BY)
			.withCreatedAt(CREATED_AT)
			.withUpdatedAt(UPDATED_AT)
			.withSubmittedAt(SUBMITTED_AT);
	}

	@Test
	void settersAndGetters() {
		final var response = new FormDataResponse();
		response.setId(ID);
		response.setFormVersionId(FORM_VERSION_ID);
		response.setStatus(STATUS);
		response.setData(DATA);
		response.setSubmittedBy(SUBMITTED_BY);
		response.setCreatedAt(CREATED_AT);
		response.setUpdatedAt(UPDATED_AT);
		response.setSubmittedAt(SUBMITTED_AT);

		assertFormDataResponse(response);
	}

	private static void assertFormDataResponse(final FormDataResponse response) {
		assertThat(response).hasNoNullFieldsOrProperties();
		assertThat(response.getId()).isEqualTo(ID);
		assertThat(response.getFormVersionId()).isEqualTo(FORM_VERSION_ID);
		assertThat(response.getStatus()).isEqualTo(STATUS);
		assertThat(response.getData()).isEqualTo(DATA);
		assertThat(response.getSubmittedBy()).isEqualTo(SUBMITTED_BY);
		assertThat(response.getCreatedAt()).isEqualTo(CREATED_AT);
		assertThat(response.getUpdatedAt()).isEqualTo(UPDATED_AT);
		assertThat(response.getSubmittedAt()).isEqualTo(SUBMITTED_AT);
	}

	@Test
	void noDirtOnCreatedBean() {
		assertThat(FormDataResponse.create()).hasAllNullFieldsOrProperties();
		assertThat(new FormDataResponse()).hasAllNullFieldsOrProperties();
	}
}
