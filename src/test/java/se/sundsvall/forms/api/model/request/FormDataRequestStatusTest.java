package se.sundsvall.forms.api.model.request;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static se.sundsvall.forms.api.model.request.FormDataRequestStatus.DRAFT;
import static se.sundsvall.forms.api.model.request.FormDataRequestStatus.SUBMITTED;

public class FormDataRequestStatusTest {
	@Test
	void enums() {
		assertThat(FormDataRequestStatus.values()).containsExactlyInAnyOrder(DRAFT, SUBMITTED);
	}

	@Test
	void enumValues() {
		assertThat(DRAFT).hasToString("DRAFT");
		assertThat(SUBMITTED).hasToString("SUBMITTED");
	}
}
