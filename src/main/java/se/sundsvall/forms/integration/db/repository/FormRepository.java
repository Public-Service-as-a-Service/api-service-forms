package se.sundsvall.forms.integration.db.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import se.sundsvall.forms.integration.db.model.FormEntity;
import se.sundsvall.forms.integration.db.model.enums.FormVersionStatus;

/**
 * Repository for forms.
 */
@Repository
public interface FormRepository extends JpaRepository<FormEntity, String> {

	Optional<FormEntity> findByMunicipalityIdAndOwnerAndFormKey(String municipalityId, String owner, String formKey);

	Optional<FormEntity> findByIdAndMunicipalityId(String id, String municipalityId);

	List<FormEntity> findAllByMunicipalityId(String municipalityId);

	@Query("""
		SELECT f FROM FormEntity f
		WHERE f.municipalityId = :municipalityId
		AND EXISTS (SELECT v FROM FormVersionEntity v WHERE v.form = f AND v.status = :status)
		ORDER BY f.name
		""")
	List<FormEntity> findAllByMunicipalityIdAndVersionStatus(@Param("municipalityId") String municipalityId, @Param("status") FormVersionStatus status);
}
