package se.sundsvall.forms.integration.db.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.sundsvall.forms.integration.db.model.FormVersionEntity;
import se.sundsvall.forms.integration.db.model.enums.FormVersionStatus;

/**
 * Repository for versions of a form.
 */
@Repository
public interface FormVersionRepository extends JpaRepository<FormVersionEntity, String> {
	Optional<FormVersionEntity> findByFormIdAndFormMunicipalityIdAndStatus(String formId, String municipalityId, FormVersionStatus status);
}
