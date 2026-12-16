package se.sundsvall.forms.api;

import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import se.sundsvall.dept44.problem.Problem;
import se.sundsvall.forms.Application;
import se.sundsvall.forms.api.model.response.FormResponse;
import se.sundsvall.forms.api.model.response.FormVersionResponse;
import se.sundsvall.forms.api.model.response.FormWithVersionResponse;
import se.sundsvall.forms.service.FormService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;
import static org.springframework.http.HttpStatus.NOT_FOUND;

/**
 * Tests for {@link FormResource} with successful calls and not found responses.
 */
@SpringBootTest(classes = Application.class, webEnvironment = RANDOM_PORT)
@ActiveProfiles("junit")
@AutoConfigureWebTestClient
class FormResourceTest {

	private static final String MUNICIPALITY_ID = "2281";
	private static final String FORM_ID = "7d3f6e1a-1b2c-4d5e-8f90-123456789001";
	private static final String FORM_VERSION_ID = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0";
	private static final String PATH = "/{municipalityId}/forms";

	@MockitoBean
	private FormService formServiceMock;

	@Autowired
	private WebTestClient webTestClient;

	@AfterEach
	void teardown() {
		verifyNoMoreInteractions(formServiceMock);
	}

	@Test
	void getForms() {
		final var form = FormResponse.create()
			.withId(FORM_ID)
			.withName("Anmälan om sjukfrånvaro");
		when(formServiceMock.getForms(MUNICIPALITY_ID)).thenReturn(List.of(form));

		final var response = webTestClient.get()
			.uri(PATH, MUNICIPALITY_ID)
			.exchange()
			.expectStatus().isOk()
			.expectBody(new ParameterizedTypeReference<List<FormResponse>>() {})
			.returnResult()
			.getResponseBody();

		assertThat(response).hasSize(1).first().satisfies(result -> {
			assertThat(result.getId()).isEqualTo(FORM_ID);
			assertThat(result.getName()).isEqualTo("Anmälan om sjukfrånvaro");
		});
		verify(formServiceMock).getForms(MUNICIPALITY_ID);
	}

	@Test
	void getFormsWhenNoneExist() {
		when(formServiceMock.getForms(MUNICIPALITY_ID)).thenReturn(List.of());

		final var response = webTestClient.get()
			.uri(PATH, MUNICIPALITY_ID)
			.exchange()
			.expectStatus().isOk()
			.expectBody(new ParameterizedTypeReference<List<FormResponse>>() {})
			.returnResult()
			.getResponseBody();

		assertThat(response).isEmpty();
		verify(formServiceMock).getForms(MUNICIPALITY_ID);
	}

	@Test
	void getForm() {
		final var form = FormWithVersionResponse.create()
			.withId(FORM_ID)
			.withVersion(FormVersionResponse.create()
				.withId(FORM_VERSION_ID)
				.withJsonSchema("{\"type\":\"object\"}")
				.withUiSchema("{\"ui:order\":[]}"));
		when(formServiceMock.getForm(MUNICIPALITY_ID, FORM_ID)).thenReturn(form);

		final var response = webTestClient.get()
			.uri(PATH + "/{formId}", MUNICIPALITY_ID, FORM_ID)
			.exchange()
			.expectStatus().isOk()
			.expectBody(FormWithVersionResponse.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isNotNull();
		assertThat(response.getId()).isEqualTo(FORM_ID);
		assertThat(response.getVersion().getId()).isEqualTo(FORM_VERSION_ID);
		assertThat(response.getVersion().getJsonSchema()).isEqualTo("{\"type\":\"object\"}");
		assertThat(response.getVersion().getUiSchema()).isEqualTo("{\"ui:order\":[]}");
		verify(formServiceMock).getForm(MUNICIPALITY_ID, FORM_ID);
	}

	@Test
	void getFormWhenFormNotFound() {
		final var detail = "No form found with id '%s' and municipalityId '%s'".formatted(FORM_ID, MUNICIPALITY_ID);
		when(formServiceMock.getForm(MUNICIPALITY_ID, FORM_ID)).thenThrow(Problem.valueOf(NOT_FOUND, detail));

		webTestClient.get()
			.uri(PATH + "/{formId}", MUNICIPALITY_ID, FORM_ID)
			.exchange()
			.expectStatus().isNotFound()
			.expectBody()
			.jsonPath("$.status").isEqualTo(404)
			.jsonPath("$.detail").isEqualTo(detail);

		verify(formServiceMock).getForm(MUNICIPALITY_ID, FORM_ID);
	}

	@Test
	void getFormWhenNoPublishedVersion() {
		final var detail = "No published version found for form with id '%s' and municipalityId '%s'".formatted(FORM_ID, MUNICIPALITY_ID);
		when(formServiceMock.getForm(MUNICIPALITY_ID, FORM_ID)).thenThrow(Problem.valueOf(NOT_FOUND, detail));

		webTestClient.get()
			.uri(PATH + "/{formId}", MUNICIPALITY_ID, FORM_ID)
			.exchange()
			.expectStatus().isNotFound()
			.expectBody()
			.jsonPath("$.status").isEqualTo(404)
			.jsonPath("$.detail").isEqualTo(detail);

		verify(formServiceMock).getForm(MUNICIPALITY_ID, FORM_ID);
	}
}
