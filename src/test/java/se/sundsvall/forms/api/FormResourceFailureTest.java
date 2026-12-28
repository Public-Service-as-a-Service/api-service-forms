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
 * Tests for {@link FormResource} with invalid municipality ID.
 */
@SpringBootTest(classes = Application.class, webEnvironment = RANDOM_PORT)
@ActiveProfiles("junit")
@AutoConfigureWebTestClient
class FormResourceFailureTest {

	private static final String INVALID_MUNICIPALITY_ID = "invalid";
	private static final String FORM_COMP_KEY = "2281_lop_sjukanmalan";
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
	void getPublishedFormWithInvalidMunicipalityId() {
		final var response = webTestClient.get()
			.uri(PATH + "/{formCompKey}", INVALID_MUNICIPALITY_ID, FORM_COMP_KEY)
			.exchange()
			.expectStatus().isBadRequest()
			.expectBody(ConstraintViolationProblem.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isNotNull();
		assertThat(response.getViolations()).hasSize(1).satisfiesExactly(violation -> {
			assertThat(violation.field()).isEqualTo("getPublishedForm.municipalityId");
			assertThat(violation.message()).isEqualTo("not a valid municipality ID");
		});
	}
}
