package se.sundsvall.forms.integration.db.model.enums;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class FormTargetRoleTest {
	@Test
	void containsEmployeeAndManager() {
		assertThat(FormTargetRole.values())
			.containsExactlyInAnyOrder(FormTargetRole.EMPLOYEE, FormTargetRole.MANAGER);
	}
}
