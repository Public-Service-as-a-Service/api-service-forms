package se.sundsvall.forms.api.validation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;
import se.sundsvall.forms.integration.db.model.enums.FormTargetRole;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class FormTargetRoleValidatorTest {

	private final FormTargetRoleValidator validator = new FormTargetRoleValidator();

	@ParameterizedTest
	@EnumSource(FormTargetRole.class)
	void isValid_validRoles(final FormTargetRole role) {
		assertThat(validator.isValid(role.name(), null)).isTrue();
	}

	@Test
	void isValid_null() {
		assertThat(validator.isValid(null, null)).isTrue();
	}

	@ParameterizedTest
	@ValueSource(strings = {
		"", " ", "INVALID", "manager"
	})
	void isValid_invalidRoles(final String invalidRole) {
		assertThat(validator.isValid(invalidRole, null)).isFalse();
	}
}
