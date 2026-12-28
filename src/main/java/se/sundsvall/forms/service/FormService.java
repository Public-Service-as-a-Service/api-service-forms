package se.sundsvall.forms.service;

import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.sundsvall.dept44.problem.Problem;
import se.sundsvall.forms.api.model.response.FormWithVersionResponse;
import se.sundsvall.forms.api.model.response.ListFormsResponse;
import se.sundsvall.forms.integration.db.repository.FormRepository;
import se.sundsvall.forms.service.mapper.FormMapper;
import se.sundsvall.forms.service.util.FormCompositeKey;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;
import static se.sundsvall.forms.integration.db.model.enums.FormVersionStatus.PUBLISHED;

@Service
public class FormService {

	private final FormRepository repository;
	private final FormMapper mapper;
	private final FormVersionService formVersionService;

	public FormService(final FormRepository repository, final FormMapper mapper, final FormVersionService formVersionService) {
		this.repository = repository;
		this.mapper = mapper;
		this.formVersionService = formVersionService;
	}

	@Transactional(readOnly = true)
	public ListFormsResponse getPublishedListForms(final String municipalityId) {
		return mapper.toListFormsResponse(repository.findAllByMunicipalityIdAndVersionStatus(municipalityId, PUBLISHED));
	}

	@Transactional(readOnly = true)
	public FormWithVersionResponse getPublishedForm(final String municipalityId, final String formId) {

		final var entity = repository.findByIdAndMunicipalityId(formId, municipalityId)
			.orElseThrow(() -> Problem.valueOf(NOT_FOUND,
				"No form found with id '%s' and municipalityId '%s'".formatted(formId, municipalityId)));

		return mapper.toFormWithVersionResponse(entity, formVersionService.getPublishedFormVersion(municipalityId, formId));
	}

	@Transactional(readOnly = true)
	public FormWithVersionResponse getPublishedFormByUqKey(final String municipalityId, final String formCompKey) {
		final var compositeKey = FormCompositeKey.parse(formCompKey);

		if (!Objects.equals(municipalityId, compositeKey.municipalityId())) {
			throw Problem.valueOf(BAD_REQUEST, "Provided municipality id '%s' does not match the composite key: '%s'".formatted(municipalityId, compositeKey.municipalityId()));
		}

		final var entity = repository.findByMunicipalityIdAndOwnerAndFormKey(
			compositeKey.municipalityId(),
			compositeKey.owner(),
			compositeKey.formKey())
			.orElseThrow(() -> Problem.valueOf(NOT_FOUND, "Form with Composite Key '%s' not found".formatted(formCompKey)));

		final var publishedVer = formVersionService.getPublishedFormVersion(municipalityId, entity.getId());
		return mapper.toFormWithVersionResponse(entity, publishedVer);
	}
}
