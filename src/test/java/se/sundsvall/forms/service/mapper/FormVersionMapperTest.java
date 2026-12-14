package se.sundsvall.forms.service.mapper;

import java.time.OffsetDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import se.sundsvall.forms.api.model.request.FormVersionRequest;
import se.sundsvall.forms.integration.db.model.FormEntity;
import se.sundsvall.forms.integration.db.model.FormVersionEntity;

import static org.assertj.core.api.Assertions.assertThat;
import static se.sundsvall.forms.integration.db.model.enums.FormVersionStatus.DRAFT;
import static se.sundsvall.forms.integration.db.model.enums.FormVersionStatus.PUBLISHED;

/**
 * Tests that FormVersionMapper maps form versions between entities and the API models.
 */
class FormVersionMapperTest {

	private static final FormVersionMapper FORM_VERSION_MAPPER = new FormVersionMapper();

	@Test
	void toFormVersionResponse() {
		final var createdAt = OffsetDateTime.now().minusDays(1);
		final var publishedAt = OffsetDateTime.now();

		final var entity = FormVersionEntity.create()
			.withId("version-id")
			.withForm(FormEntity.create().withId("form-id"))
			.withVersion(1)
			.withStatus(PUBLISHED)
			.withJsonSchema("{\"type\":\"object\"}")
			.withUiSchema("{\"ui:order\":[]}")
			.withCreatedAt(createdAt)
			.withPublishedAt(publishedAt);

		final var result = FORM_VERSION_MAPPER.toFormVersionResponse(entity);

		assertThat(result).hasNoNullFieldsOrProperties();
		assertThat(result.getId()).isEqualTo("version-id");
		assertThat(result.getVersion()).isEqualTo(1);
		assertThat(result.getStatus()).isEqualTo(PUBLISHED);
		assertThat(result.getJsonSchema()).isEqualTo("{\"type\":\"object\"}");
		assertThat(result.getUiSchema()).isEqualTo("{\"ui:order\":[]}");
		assertThat(result.getCreatedAt()).isEqualTo(createdAt);
		assertThat(result.getPublishedAt()).isEqualTo(publishedAt);
	}

	@Test
	void toFormVersionResponse_null() {
		assertThat(FORM_VERSION_MAPPER.toFormVersionResponse(null)).isNull();
	}

	@Test
	void toFormVersionResponses() {
		final var entity = FormVersionEntity.create()
			.withId("version-id")
			.withVersion(1);

		final var result = FORM_VERSION_MAPPER.toFormVersionResponses(List.of(entity));

		assertThat(result).hasSize(1).satisfiesExactly(response -> {
			assertThat(response.getId()).isEqualTo("version-id");
			assertThat(response.getVersion()).isEqualTo(1);
		});
	}

	@Test
	void toFormVersionResponses_null() {
		assertThat(FORM_VERSION_MAPPER.toFormVersionResponses(null)).isEmpty();
	}

	@Test
	void toFormVersionEntity() {
		final var form = FormEntity.create().withId("form-id");
		final var request = FormVersionRequest.create()
			.withJsonSchema("{\"type\":\"object\"}")
			.withUiSchema("{\"ui:order\":[]}");

		final var result = FORM_VERSION_MAPPER.toFormVersionEntity(request, form, 2);

		assertThat(result.getId()).isNull();
		assertThat(result.getForm()).isEqualTo(form);
		assertThat(result.getVersion()).isEqualTo(2);
		assertThat(result.getStatus()).isEqualTo(DRAFT);
		assertThat(result.getJsonSchema()).isEqualTo("{\"type\":\"object\"}");
		assertThat(result.getUiSchema()).isEqualTo("{\"ui:order\":[]}");
		assertThat(result.getCreatedAt()).isNull();
		assertThat(result.getPublishedAt()).isNull();
	}

	@Test
	void toFormVersionEntity_null() {
		assertThat(FORM_VERSION_MAPPER.toFormVersionEntity(null, null, 1)).isNull();
	}
}
