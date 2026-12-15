package se.sundsvall.forms.integration.db.model.enums;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static se.sundsvall.forms.integration.db.model.enums.FormVersionStatus.*;

/**
 * Tests for FormVersionStatus.
 */
class FormVersionStatusTest {

	@Test
	void enums() {
		assertThat(FormVersionStatus.values()).containsExactlyInAnyOrder(DRAFT, PUBLISHED, ARCHIVED);
	}

	@Test
	void enumValues() {
		assertThat(DRAFT).hasToString("DRAFT");
		assertThat(PUBLISHED).hasToString("PUBLISHED");
		assertThat(ARCHIVED).hasToString("ARCHIVED");
	}
}
