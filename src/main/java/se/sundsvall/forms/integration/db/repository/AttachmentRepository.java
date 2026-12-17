package se.sundsvall.forms.integration.db.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.sundsvall.forms.integration.db.model.AttachmentEntity;

public interface AttachmentRepository extends JpaRepository<AttachmentEntity, String> {
}
