package se.sundsvall.forms.integration.db.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import se.sundsvall.forms.integration.db.model.FormAttachmentEntity;

public interface FormAttachmentRepository extends JpaRepository<FormAttachmentEntity, String> {

	List<FormAttachmentEntity> findAllByFormData_Id(String formDataId);
}
