package se.sundsvall.forms.api.model.response;

import java.time.OffsetDateTime;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.sundsvall.forms.integration.db.model.enums.FormVersionStatus;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanEquals;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanHashCode;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanToString;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static com.google.code.beanmatchers.BeanMatchers.registerValueGenerator;
import static java.time.ZoneOffset.UTC;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.CoreMatchers.allOf;

class FormVersionResponseTest {

	private static final String ID = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0";
	private static final Integer VERSION = 1;
	private static final FormVersionStatus STATUS = FormVersionStatus.PUBLISHED;
	private static final String JSON_SCHEMA = "{\"type\":\"object\"}";
	private static final String UI_SCHEMA = "{\"ui:order\":[]}";
	private static final OffsetDateTime CREATED_AT = OffsetDateTime.of(2026, 12, 1, 10, 0, 0, 0, UTC);
	private static final OffsetDateTime PUBLISHED_AT = CREATED_AT.plusDays(1);
	private static final AtomicInteger SEQUENCE = new AtomicInteger();

	@BeforeAll
	static void setup() {
		registerValueGenerator(() -> CREATED_AT.plusDays(SEQUENCE.incrementAndGet()), OffsetDateTime.class);
	}

	@Test
	void testBean() {
		org.hamcrest.MatcherAssert.assertThat(FormVersionResponse.class, allOf(
				hasValidBeanConstructor(),
				hasValidGettersAndSetters(),
				hasValidBeanHashCode(),
				hasValidBeanEquals(),
				hasValidBeanToString()));
	}

	@Test
	void builderPattern() {
		final var response = FormVersionResponse.create()
				.withId(ID)
				.withVersion(VERSION)
				.withStatus(STATUS)
				.withJsonSchema(JSON_SCHEMA)
				.withUiSchema(UI_SCHEMA)
				.withCreatedAt(CREATED_AT)
				.withPublishedAt(PUBLISHED_AT);

		assertFormVersionResponse(response);
	}

	@Test
	void settersAndGetters() {
		final var response = new FormVersionResponse();
		response.setId(ID);
		response.setVersion(VERSION);
		response.setStatus(STATUS);
		response.setJsonSchema(JSON_SCHEMA);
		response.setUiSchema(UI_SCHEMA);
		response.setCreatedAt(CREATED_AT);
		response.setPublishedAt(PUBLISHED_AT);

		assertFormVersionResponse(response);
	}

	private static void assertFormVersionResponse(final FormVersionResponse response) {
		assertThat(response.getId()).isEqualTo(ID);
		assertThat(response.getVersion()).isEqualTo(VERSION);
		assertThat(response.getStatus()).isEqualTo(STATUS);
		assertThat(response.getJsonSchema()).isEqualTo(JSON_SCHEMA);
		assertThat(response.getUiSchema()).isEqualTo(UI_SCHEMA);
		assertThat(response.getCreatedAt()).isEqualTo(CREATED_AT);
		assertThat(response.getPublishedAt()).isEqualTo(PUBLISHED_AT);
		assertThat(response).hasNoNullFieldsOrProperties();
	}

	@Test
	void noDirtOnCreatedBean() {
		assertThat(FormVersionResponse.create()).hasAllNullFieldsOrProperties();
		assertThat(new FormVersionResponse()).hasAllNullFieldsOrProperties();
	}
}
