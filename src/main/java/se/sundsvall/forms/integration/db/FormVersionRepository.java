package se.sundsvall.forms.integration.db;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import se.sundsvall.forms.integration.db.model.FormVersionEntity;
import se.sundsvall.forms.integration.db.model.enums.FormVersionStatus;

@CircuitBreaker(name = "FormVersionRepository")
public interface FormVersionRepository extends JpaRepository<FormVersionEntity, String> {

	Optional<FormVersionEntity> findByFormIdAndStatus(String formId, FormVersionStatus status);
}
