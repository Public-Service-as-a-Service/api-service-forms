package se.sundsvall.forms.service.rule;

import java.util.List;
import se.sundsvall.dept44.problem.violations.Violation;
import se.sundsvall.forms.integration.db.model.FormVersionEntity;

public interface FormDataRule {
	List<Violation> validate(FormVersionEntity formVersion, String data);
}
