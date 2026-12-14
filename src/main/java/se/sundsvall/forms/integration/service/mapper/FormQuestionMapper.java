package se.sundsvall.forms.integration.service.mapper;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;
import se.sundsvall.forms.api.model.request.FormQuestionRequest;
import se.sundsvall.forms.api.model.response.FormQuestionResponse;
import se.sundsvall.forms.integration.db.model.FormQuestionEntity;
import se.sundsvall.forms.integration.db.model.FormVersionEntity;

@Component
public class FormQuestionMapper {

	public FormQuestionResponse toFormQuestionResponse(final FormQuestionEntity entity) {
		if (entity == null) {
			return null;
		}

		return FormQuestionResponse.create()
			.withId(entity.getId())
			.withFormVersionId(Optional.ofNullable(entity.getFormVersion())
				.map(FormVersionEntity::getId)
				.orElse(null))
			.withName(entity.getName())
			.withPosition(entity.getPosition())
			.withType(entity.getType())
			.withLabel(entity.getLabel())
			.withHelpText(entity.getHelpText())
			.withPlaceholder(entity.getPlaceholder())
			.withWidget(entity.getWidget())
			.withOptions(entity.getOptions())
			.withRequired(entity.isRequired())
			.withShowIfQuestionId(Optional.ofNullable(entity.getShowIfQuestion())
				.map(FormQuestionEntity::getId)
				.orElse(null))
			.withShowIfValue(entity.getShowIfValue());
	}

	public List<FormQuestionResponse> toFormQuestionResponseList(final List<FormQuestionEntity> entities) {
		if (entities == null || entities.isEmpty()) {
			return Collections.emptyList();
		}

		return entities.stream()
			.map(this::toFormQuestionResponse)
			.toList();
	}

	public FormQuestionEntity toFormQuestionEntity(final FormQuestionRequest request,
		final FormVersionEntity formVersion,
		final FormQuestionEntity showIfQuestion) {
		if (request == null) {
			return null;
		}

		return FormQuestionEntity.create()
			.withFormVersion(formVersion)
			.withName(request.getName())
			.withPosition(request.getPosition())
			.withType(request.getType())
			.withLabel(request.getLabel())
			.withHelpText(request.getHelpText())
			.withPlaceholder(request.getPlaceholder())
			.withWidget(request.getWidget())
			.withOptions(request.getOptions())
			.withRequired(request.isRequired())
			.withShowIfQuestion(showIfQuestion)
			.withShowIfValue(request.getShowIfValue());
	}
}
