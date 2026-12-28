package se.sundsvall.forms.service;

import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.sundsvall.forms.api.model.response.FormVersionResponse;
import se.sundsvall.forms.integration.db.model.enums.FormVersionStatus;
import se.sundsvall.forms.integration.db.repository.FormVersionRepository;
import se.sundsvall.forms.service.mapper.FormVersionMapper;

@Service
public class FormVersionService {

	private final FormVersionRepository repository;
	private final FormVersionMapper mapper;

	public FormVersionService(final FormVersionRepository repository, final FormVersionMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Transactional(readOnly = true)
	public Optional<FormVersionResponse> getPublishedFormVersion(final String municipalityId, final String formId) {
		return repository.findByFormIdAndFormMunicipalityIdAndStatus(formId, municipalityId, FormVersionStatus.PUBLISHED)
			.map(mapper::toFormVersionResponse);
	}
}
