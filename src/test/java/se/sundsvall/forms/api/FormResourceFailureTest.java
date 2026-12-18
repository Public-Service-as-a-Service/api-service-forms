package se.sundsvall.forms.api;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import se.sundsvall.dept44.problem.violations.ConstraintViolationProblem;
import se.sundsvall.forms.Application;
import se.sundsvall.forms.service.FormService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;

/**
 * Tests for {@link FormResource} with invalid municipality ID and form ID.
 */

@SpringBootTest(classes = Application.class, webEnvironment = RANDOM_PORT)
@ActiveProfiles("junit")
@AutoConfigureWebTestClient
class FormResourceFailureTest {

	private static final String MUNICIPALITY_ID = "2281";
	private static final String INVALID_MUNICIPALITY_ID = "invalid";
	private static final String INVALID_FORM_ID = "invalid";
	private static final String PATH = "/{municipalityId}/forms/published";

	@MockitoBean
	private FormService formServiceMock;

	@Autowired
	private WebTestClient webTestClient;

	@AfterEach
	void teardown() {
		verifyNoInteractions(formServiceMock);
	}

	@Test
	void getPublishedListFormsWithInvalidMunicipalityId() {
		final var response = webTestClient.get()
			.uri(PATH, INVALID_MUNICIPALITY_ID)
			.exchange()
			.expectStatus().isBadRequest()
			.expectBody(ConstraintViolationProblem.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isNotNull();
		assertThat(response.getViolations()).hasSize(1).satisfiesExactly(violation -> {
			assertThat(violation.field()).isEqualTo("getPublishedListForms.municipalityId");
			assertThat(violation.message()).isEqualTo("not a valid municipality ID");
		});
	}

	@Test
	void getFormWithInvalidFormId() {
		final var response = webTestClient.get()
			.uri(PATH + "/{formId}", MUNICIPALITY_ID, INVALID_FORM_ID)
			.exchange()
			.expectStatus().isBadRequest()
			.expectBody(ConstraintViolationProblem.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isNotNull();
		assertThat(response.getViolations()).hasSize(1).satisfiesExactly(violation -> {
			assertThat(violation.field()).isEqualTo("getPublishedForm.formId");
			assertThat(violation.message()).isEqualTo("not a valid UUID");
		});
	}

	@Test
	void getFormWithInvalidMunicipalityIdAndFormId() {
		final var response = webTestClient.get()
			.uri(PATH + "/{formId}", INVALID_MUNICIPALITY_ID, INVALID_FORM_ID)
			.exchange()
			.expectStatus().isBadRequest()
			.expectBody(ConstraintViolationProblem.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isNotNull();
		assertThat(response.getViolations()).hasSize(2).satisfiesExactlyInAnyOrder(
			violation -> {
				assertThat(violation.field()).isEqualTo("getPublishedForm.municipalityId");
				assertThat(violation.message()).isEqualTo("not a valid municipality ID");
			},
			violation -> {
				assertThat(violation.field()).isEqualTo("getPublishedForm.formId");
				assertThat(violation.message()).isEqualTo("not a valid UUID");
			});
	}
}
