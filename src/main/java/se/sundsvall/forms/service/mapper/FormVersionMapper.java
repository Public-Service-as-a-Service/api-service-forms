package se.sundsvall.forms.service.mapper;

import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Component;
import se.sundsvall.forms.api.model.request.FormVersionRequest;
import se.sundsvall.forms.api.model.response.FormVersionResponse;
import se.sundsvall.forms.integration.db.model.FormEntity;
import se.sundsvall.forms.integration.db.model.FormVersionEntity;

import static java.util.Collections.emptyList;
import static java.util.Optional.ofNullable;
import static se.sundsvall.forms.integration.db.model.enums.FormVersionStatus.DRAFT;

/**
 * Maps form versions between entities and the API models.
 */
@Component
public class FormVersionMapper {

	public List<FormVersionResponse> toFormVersionResponses(final List<FormVersionEntity> formVersionEntities) {
		return ofNullable(formVersionEntities).orElse(emptyList()).stream()
			.map(this::toFormVersionResponse)
			.filter(Objects::nonNull)
			.toList();
	}

	public FormVersionResponse toFormVersionResponse(final FormVersionEntity formVersionEntity) {
		return ofNullable(formVersionEntity)
			.map(entity -> FormVersionResponse.create()
				.withId(entity.getId())
				.withVersion(entity.getVersion())
				.withStatus(entity.getStatus())
				.withJsonSchema(entity.getJsonSchema())
				.withUiSchema(entity.getUiSchema())
				.withCreatedAt(entity.getCreatedAt())
				.withPublishedAt(entity.getPublishedAt()))
			.orElse(null);
	}

	public FormVersionEntity toFormVersionEntity(final FormVersionRequest formVersionRequest, final FormEntity formEntity, final Integer version) {
		return ofNullable(formVersionRequest)
			.map(request -> FormVersionEntity.create()
				.withForm(formEntity)
				.withVersion(version)
				.withStatus(DRAFT)
				.withJsonSchema(request.getJsonSchema())
				.withUiSchema(request.getUiSchema()))
			.orElse(null);
	}
}
