package se.sundsvall.forms.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.sundsvall.dept44.problem.Problem;
import se.sundsvall.forms.api.model.response.FormVersionResponse;
import se.sundsvall.forms.integration.db.model.enums.FormVersionStatus;
import se.sundsvall.forms.integration.db.repository.FormVersionRepository;
import se.sundsvall.forms.service.mapper.FormVersionMapper;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class FormVersionService {

    private final FormVersionRepository repository;
    private final FormVersionMapper mapper;

    public FormVersionService(final FormVersionRepository repository, final FormVersionMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public FormVersionResponse getPublishedFormVersion(final String municipalityId, final String formId) {
        final var entity = repository.findByFormIdAndFormMunicipalityIdAndStatus(formId, municipalityId, FormVersionStatus.PUBLISHED)
                .orElseThrow(() -> Problem.valueOf(NOT_FOUND,
                        "No published version found for form with id '%s' and municipalityId '%s'".formatted(formId, municipalityId)));

        return mapper.toFormVersionResponse(entity);
    }
}
