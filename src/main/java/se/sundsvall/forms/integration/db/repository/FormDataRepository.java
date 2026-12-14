package se.sundsvall.forms.integration.db.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import se.sundsvall.forms.integration.db.model.FormDataEntity;
import se.sundsvall.forms.integration.db.model.enums.FormDataStatus;

public interface FormDataRepository extends JpaRepository<FormDataEntity, String> {
	List<FormDataEntity> findAllByFormVersion_Id(String formVersionId);

	List<FormDataEntity> findAllByFormVersion_IdAndStatus(String formVersionId, FormDataStatus status);
}
