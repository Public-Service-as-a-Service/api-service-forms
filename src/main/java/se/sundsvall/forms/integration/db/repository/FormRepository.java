package se.sundsvall.forms.integration.db.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.sundsvall.forms.integration.db.model.FormEntity;

/**
 * Repository for forms.
 */
@Repository
public interface FormRepository extends JpaRepository<FormEntity, String> {

	Optional<FormEntity> findByMunicipalityIdAndFormKey(String municipalityId, String formKey);

	Optional<FormEntity> findByIdAndMunicipalityId(String id, String municipalityId);

	List<FormEntity> findAllByMunicipalityId(String municipalityId);
}
