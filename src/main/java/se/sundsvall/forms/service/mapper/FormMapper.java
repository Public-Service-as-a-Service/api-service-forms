package se.sundsvall.forms.service.mapper;

import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Component;
import se.sundsvall.forms.api.model.request.FormRequest;
import se.sundsvall.forms.api.model.response.FormResponse;
import se.sundsvall.forms.api.model.response.FormVersionResponse;
import se.sundsvall.forms.api.model.response.FormWithVersionResponse;
import se.sundsvall.forms.api.model.response.ListFormsResponse;
import se.sundsvall.forms.integration.db.model.FormEntity;
import se.sundsvall.forms.integration.db.model.enums.FormTargetRole;
import se.sundsvall.forms.service.util.FormCompositeKey;

import static java.util.Collections.emptyList;
import static java.util.Optional.ofNullable;

@Component
public class FormMapper {

	public List<FormResponse> toFormResponseList(final List<FormEntity> formEntities) {
		return ofNullable(formEntities).orElse(emptyList()).stream()
			.filter(Objects::nonNull)
			.map(this::toFormResponse)
			.toList();
	}

	public FormResponse toFormResponse(final FormEntity formEntity) {

		return ofNullable(formEntity)
			.map(entity -> FormResponse.create()
				.withFormCompKey(toFormCompositeKey(formEntity))
				.withFormKey(formEntity.getFormKey())
				.withName(formEntity.getName())
				.withDescription(formEntity.getDescription())
				.withOwner(formEntity.getOwner())
				.withTargetRole(ofNullable(entity.getTargetRole())
					.map(Enum::name)
					.orElse(null))
				.withTargetNamespace(formEntity.getTargetNamespace())
				.withTargetCaseType(formEntity.getTargetCaseType())
				.withCreatedAt(formEntity.getCreatedAt()))
			.orElse(null);
	}

	public ListFormsResponse toListFormsResponse(final List<FormEntity> formEntities) {
		return ListFormsResponse.create()
			.withForms(toFormResponseList(formEntities));
	}

	public FormWithVersionResponse toFormWithVersionResponse(final FormEntity formEntity, final FormVersionResponse formVersionResponse) {
		return ofNullable(formEntity)
			.map(entity -> FormWithVersionResponse.create()
				.withFormCompKey(toFormCompositeKey(formEntity))
				.withFormKey(formEntity.getFormKey())
				.withName(formEntity.getName())
				.withDescription(formEntity.getDescription())
				.withOwner(formEntity.getOwner())
				.withTargetNamespace(formEntity.getTargetNamespace())
				.withTargetCaseType(formEntity.getTargetCaseType())
				.withCreatedAt(formEntity.getCreatedAt())
				.withTargetRole(ofNullable(formEntity.getTargetRole())
					.map(Enum::name)
					.orElse(null))
				.withVersion(formVersionResponse))
			.orElse(null);
	}

	public FormEntity toFormEntity(final FormRequest formRequest, final String municipalityId) {
		return ofNullable(formRequest)
			.map(request -> FormEntity.create()
				.withMunicipalityId(municipalityId)
				.withFormKey(request.getFormKey())
				.withName(request.getName())
				.withDescription(request.getDescription())
				.withOwner(request.getOwner())
				.withTargetNamespace(request.getTargetNamespace())
				.withTargetCaseType(request.getTargetCaseType())
				.withTargetRole(ofNullable(request.getTargetRole())
					.map(FormTargetRole::valueOf)
					.orElse(null)))
			.orElse(null);
	}

	private static String toFormCompositeKey(final FormEntity formEntity) {
		if (formEntity.getMunicipalityId() == null || formEntity.getOwner() == null || formEntity.getFormKey() == null) {
			return null;
		}
		return FormCompositeKey.format(formEntity.getMunicipalityId(), formEntity.getOwner(), formEntity.getFormKey());
	}
}
