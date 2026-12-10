package se.sundsvall.forms.integration.db.model.enums;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static se.sundsvall.forms.integration.db.model.enums.FormVersionStatus.DRAFT;
import static se.sundsvall.forms.integration.db.model.enums.FormVersionStatus.PUBLISHED;

/**
 * Tests for FormVersionStatus.
 */
class FormVersionStatusTest {

	@Test
	void enums() {
		assertThat(FormVersionStatus.values()).containsExactlyInAnyOrder(DRAFT, PUBLISHED);
	}

	@Test
	void enumValues() {
		assertThat(DRAFT).hasToString("DRAFT");
		assertThat(PUBLISHED).hasToString("PUBLISHED");
	}
}
