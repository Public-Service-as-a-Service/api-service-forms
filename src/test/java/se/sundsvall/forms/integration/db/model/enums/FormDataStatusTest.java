package se.sundsvall.forms.integration.db.model.enums;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static se.sundsvall.forms.integration.db.model.enums.FormDataStatus.COMPLETED;
import static se.sundsvall.forms.integration.db.model.enums.FormDataStatus.IN_PROGRESS;
import static se.sundsvall.forms.integration.db.model.enums.FormDataStatus.SUBMITTED;

/**
 * Tests for FormDataStatus.
 */
class FormDataStatusTest {

	@Test
	void enums() {
		assertThat(FormDataStatus.values()).containsExactlyInAnyOrder(IN_PROGRESS, SUBMITTED, COMPLETED);
	}

	@Test
	void enumValues() {
		assertThat(IN_PROGRESS).hasToString("IN_PROGRESS");
		assertThat(SUBMITTED).hasToString("SUBMITTED");
		assertThat(COMPLETED).hasToString("COMPLETED");
	}
}
