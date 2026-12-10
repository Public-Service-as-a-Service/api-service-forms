package se.sundsvall.forms.api.model.response;

import java.time.OffsetDateTime;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static se.sundsvall.forms.integration.db.model.enums.FormVersionStatus.PUBLISHED;

/**
 * Tests the builder and with-methods of FormVersionResponse.
 */
class FormVersionResponseTest {

	@Test
	void testBuilderMethods() {
		final var id = "id";
		final var version = 1;
		final var status = PUBLISHED;
		final var jsonSchema = "{\"type\":\"object\"}";
		final var uiSchema = "{\"ui:order\":[]}";
		final var createdAt = OffsetDateTime.now().minusDays(1);
		final var publishedAt = OffsetDateTime.now();

		final var response = FormVersionResponse.builder()
			.withId(id)
			.withVersion(version)
			.withStatus(status)
			.withJsonSchema(jsonSchema)
			.withUiSchema(uiSchema)
			.withCreatedAt(createdAt)
			.withPublishedAt(publishedAt)
			.build();

		assertThat(response).hasNoNullFieldsOrProperties();
		assertThat(response.id()).isEqualTo(id);
		assertThat(response.version()).isEqualTo(version);
		assertThat(response.status()).isEqualTo(status);
		assertThat(response.jsonSchema()).isEqualTo(jsonSchema);
		assertThat(response.uiSchema()).isEqualTo(uiSchema);
		assertThat(response.createdAt()).isEqualTo(createdAt);
		assertThat(response.publishedAt()).isEqualTo(publishedAt);
	}

	@Test
	void testWith() {
		final var response = FormVersionResponse.builder().withVersion(1).build();

		assertThat(response.withVersion(2).version()).isEqualTo(2);
		assertThat(response.version()).isEqualTo(1);
	}

	@Test
	void testNoDirtOnCreatedRecord() {
		assertThat(FormVersionResponse.builder().build()).hasAllNullFieldsOrProperties();
	}
}
