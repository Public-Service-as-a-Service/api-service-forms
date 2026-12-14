package se.sundsvall.forms.service.mapper;

import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Component;
import se.sundsvall.forms.api.model.request.FormQuestionRequest;
import se.sundsvall.forms.api.model.response.FormQuestionResponse;
import se.sundsvall.forms.integration.db.model.FormQuestionEntity;
import se.sundsvall.forms.integration.db.model.FormVersionEntity;

import static java.util.Collections.emptyList;
import static java.util.Optional.ofNullable;

@Component
public class FormQuestionMapper {

	public FormQuestionResponse toFormQuestionResponse(final FormQuestionEntity formQuestionEntity) {

		return ofNullable(formQuestionEntity)
			.map(entity -> FormQuestionResponse.create()
				.withId(entity.getId())
				.withFormVersionId(ofNullable(entity.getFormVersion())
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
				.withShowIfQuestionId(ofNullable(entity.getShowIfQuestion())
					.map(FormQuestionEntity::getId)
					.orElse(null))
				.withShowIfValue(entity.getShowIfValue()))
			.orElse(null);
	}

	public List<FormQuestionResponse> toFormQuestionResponseList(final List<FormQuestionEntity> formQuestionEntities) {
		return ofNullable(formQuestionEntities).orElse(emptyList()).stream()
			.map(this::toFormQuestionResponse)
			.filter(Objects::nonNull)
			.toList();
	}

	public FormQuestionEntity toFormQuestionEntity(final FormQuestionRequest formQuestionRequest,
		final FormVersionEntity formVersion,
		final FormQuestionEntity showIfQuestion) {

		return ofNullable(formQuestionRequest)
			.map(request -> FormQuestionEntity.create()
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
				.withShowIfValue(request.getShowIfValue()))
			.orElse(null);
	}
}
