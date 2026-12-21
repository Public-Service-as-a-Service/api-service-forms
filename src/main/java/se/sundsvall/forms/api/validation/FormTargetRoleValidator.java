package se.sundsvall.forms.api.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import se.sundsvall.forms.integration.db.model.enums.FormTargetRole;

public class FormTargetRoleValidator implements ConstraintValidator<ValidFormTargetRole, String> {

	private static final Set<String> VALID_ROLES = Arrays.stream(FormTargetRole.values())
		.map(Enum::name)
		.collect(Collectors.toSet());

	@Override
	public boolean isValid(final String value, final ConstraintValidatorContext context) {
		if (value == null) {
			return true;
		}
		return VALID_ROLES.contains(value);
	}
}
