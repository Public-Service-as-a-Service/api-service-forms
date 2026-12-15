package se.sundsvall.forms.api.model.request;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static se.sundsvall.forms.api.model.request.FormDataRequestStatus.IN_PROGRESS;
import static se.sundsvall.forms.api.model.request.FormDataRequestStatus.SUBMITTED;

public class FormDataRequestStatusTest {
	@Test
	void enums() {
		assertThat(FormDataRequestStatus.values()).containsExactlyInAnyOrder(IN_PROGRESS, SUBMITTED);
	}

	@Test
	void enumValues() {
		assertThat(IN_PROGRESS).hasToString("IN_PROGRESS");
		assertThat(SUBMITTED).hasToString("SUBMITTED");
	}
}
