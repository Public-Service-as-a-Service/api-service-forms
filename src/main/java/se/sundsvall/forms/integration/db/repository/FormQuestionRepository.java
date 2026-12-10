package se.sundsvall.forms.integration.db.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.sundsvall.forms.integration.db.model.FormQuestionEntity;

@Repository
public interface FormQuestionRepository extends JpaRepository<FormQuestionEntity, String> {

	List<FormQuestionEntity> findByFormVersionIdOrderByPositionAsc(String formVersionId);
}
