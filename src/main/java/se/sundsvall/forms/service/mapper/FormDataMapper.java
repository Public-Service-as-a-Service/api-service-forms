package se.sundsvall.forms.service.mapper;

import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Component;
import se.sundsvall.forms.api.model.request.FormDataRequest;
import se.sundsvall.forms.api.model.request.FormDataRequestStatus;
import se.sundsvall.forms.api.model.response.FormDataResponse;
import se.sundsvall.forms.integration.db.model.FormDataEntity;
import se.sundsvall.forms.integration.db.model.FormVersionEntity;
import se.sundsvall.forms.integration.db.model.enums.FormDataStatus;

import static java.util.Collections.emptyList;
import static java.util.Optional.ofNullable;

@Component
public class FormDataMapper {
	public List<FormDataResponse> toFormDataResponses(final List<FormDataEntity> formDataEntities) {
		return ofNullable(formDataEntities).orElse(emptyList()).stream()
			.map(this::toFormDataResponse)
			.filter(Objects::nonNull)
			.toList();
	}

	public FormDataResponse toFormDataResponse(final FormDataEntity formDataEntity) {
		return ofNullable(formDataEntity)
			.map(_ -> FormDataResponse.create()
				.withId(formDataEntity.getId())
				.withFormVersionId(formDataEntity.getFormVersion() != null
                        ? formDataEntity.getFormVersion().getId()
                        : null)
				.withStatus(formDataEntity.getStatus())
				.withData(formDataEntity.getData())
				.withSubmittedBy(formDataEntity.getSubmittedBy())
				.withCreatedAt(formDataEntity.getCreatedAt())
				.withUpdatedAt(formDataEntity.getUpdatedAt())
				.withSubmittedAt(formDataEntity.getSubmittedAt()))
			.orElse(null);
	}

	public FormDataEntity toFormDataEntity(final FormDataRequest formDataRequest, final FormVersionEntity formVersionEntity) {
		return ofNullable(formDataRequest)
			.map(_ -> FormDataEntity.create()
				.withFormVersion(formVersionEntity)
				.withStatus(FormDataStatus.valueOf(formDataRequest.getStatus().name()))
				.withData(formDataRequest.getData()))
			.orElse(null);
	}
}
