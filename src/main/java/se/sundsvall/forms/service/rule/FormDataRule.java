package se.sundsvall.forms.service.rule;

import java.util.List;
import java.util.Map;

import se.sundsvall.dept44.problem.violations.Violation;
import se.sundsvall.forms.integration.db.model.FormDataEntity;
import se.sundsvall.forms.integration.db.model.FormVersionEntity;

/**
 * Rule for FormData. FormData gets validated when it is submitted based on the rules set in the connected FormVersion
 */
public interface FormDataRule {
	String getName();

	String getDescription();

	List<Violation> validate(FormDataEntity formData, Map<String, List<String>> parameters);
}
