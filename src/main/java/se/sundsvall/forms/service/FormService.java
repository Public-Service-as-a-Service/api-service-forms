package se.sundsvall.forms.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.sundsvall.dept44.problem.Problem;
import se.sundsvall.forms.api.model.response.FormWithVersionResponse;
import se.sundsvall.forms.api.model.response.ListFormsResponse;
import se.sundsvall.forms.integration.db.repository.FormRepository;
import se.sundsvall.forms.service.mapper.FormMapper;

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
}
