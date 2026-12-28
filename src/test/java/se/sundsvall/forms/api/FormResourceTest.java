package se.sundsvall.forms.api;

import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import se.sundsvall.dept44.problem.Problem;
import se.sundsvall.forms.Application;
import se.sundsvall.forms.api.model.response.FormResponse;
import se.sundsvall.forms.api.model.response.FormVersionResponse;
import se.sundsvall.forms.api.model.response.FormWithVersionResponse;
import se.sundsvall.forms.api.model.response.ListFormsResponse;
import se.sundsvall.forms.service.FormService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

/**
 * Tests for {@link FormResource} with successful calls, bad request and not found responses.
 */
@SpringBootTest(classes = Application.class, webEnvironment = RANDOM_PORT)
@ActiveProfiles("junit")
@AutoConfigureWebTestClient
class FormResourceTest {

	private static final String MUNICIPALITY_ID = "2281";
	private static final String FORM_ID = "7d3f6e1a-1b2c-4d5e-8f90-123456789001";
	private static final String FORM_COMP_KEY = "2281_lop_sjukanmalan";
	private static final String FORM_VERSION_ID = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0";
	private static final String PATH = "/{municipalityId}/forms/published";

	@MockitoBean
	private FormService formServiceMock;

	@Autowired
	private WebTestClient webTestClient;

	@AfterEach
	void teardown() {
		verifyNoMoreInteractions(formServiceMock);
	}

	@Test
	void getPublishedListForms() {
		final var form = FormResponse.create()
			.withId(FORM_ID)
			.withName("Anmälan om sjukfrånvaro");
		when(formServiceMock.getPublishedListForms(MUNICIPALITY_ID)).thenReturn(ListFormsResponse.create().withForms(List.of(form)));

		final var response = webTestClient.get()
			.uri(PATH, MUNICIPALITY_ID)
			.exchange()
			.expectStatus().isOk()
			.expectBody(ListFormsResponse.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isNotNull();
		assertThat(response.getForms()).hasSize(1).first().satisfies(result -> {
			assertThat(result.getId()).isEqualTo(FORM_ID);
			assertThat(result.getName()).isEqualTo("Anmälan om sjukfrånvaro");
		});
		verify(formServiceMock).getPublishedListForms(MUNICIPALITY_ID);
	}

	@Test
	void getPublishedListFormsWhenNoneExist() {
		when(formServiceMock.getPublishedListForms(MUNICIPALITY_ID)).thenReturn(ListFormsResponse.create().withForms(List.of()));

		final var response = webTestClient.get()
			.uri(PATH, MUNICIPALITY_ID)
			.exchange()
			.expectStatus().isOk()
			.expectBody(ListFormsResponse.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isNotNull();
		assertThat(response.getForms()).isEmpty();
		verify(formServiceMock).getPublishedListForms(MUNICIPALITY_ID);
	}

	@Test
	void getPublishedForm() {
		final var form = FormWithVersionResponse.create()
			.withId(FORM_ID)
			.withVersion(FormVersionResponse.create()
				.withId(FORM_VERSION_ID)
				.withJsonSchema("{\"type\":\"object\"}")
				.withUiSchema("{\"ui:order\":[]}"));
		when(formServiceMock.getPublishedFormByUqKey(MUNICIPALITY_ID, FORM_COMP_KEY)).thenReturn(form);

		final var response = webTestClient.get()
			.uri(PATH + "/{formCompKey}", MUNICIPALITY_ID, FORM_COMP_KEY)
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
		verify(formServiceMock).getPublishedFormByUqKey(MUNICIPALITY_ID, FORM_COMP_KEY);
	}

	@Test
	void getPublishedFormWhenMunicipalityIdMismatch() {
		final var detail = "Provided municipality id '%s' does not match the composite key: '1984'".formatted(MUNICIPALITY_ID);
		when(formServiceMock.getPublishedFormByUqKey(MUNICIPALITY_ID, "1984_lop_sjukanmalan"))
			.thenThrow(Problem.valueOf(BAD_REQUEST, detail));

		webTestClient.get()
			.uri(PATH + "/{formCompKey}", MUNICIPALITY_ID, "1984_lop_sjukanmalan")
			.exchange()
			.expectStatus().isBadRequest()
			.expectBody()
			.jsonPath("$.status").isEqualTo(400)
			.jsonPath("$.detail").isEqualTo(detail);

		verify(formServiceMock).getPublishedFormByUqKey(MUNICIPALITY_ID, "1984_lop_sjukanmalan");
	}

	@Test
	void getPublishedFormWhenFormNotFound() {
		final var detail = "Form with id '%s' not found".formatted(FORM_COMP_KEY);
		when(formServiceMock.getPublishedFormByUqKey(MUNICIPALITY_ID, FORM_COMP_KEY))
			.thenThrow(Problem.valueOf(NOT_FOUND, detail));

		webTestClient.get()
			.uri(PATH + "/{formCompKey}", MUNICIPALITY_ID, FORM_COMP_KEY)
			.exchange()
			.expectStatus().isNotFound()
			.expectBody()
			.jsonPath("$.status").isEqualTo(404)
			.jsonPath("$.detail").isEqualTo(detail);

		verify(formServiceMock).getPublishedFormByUqKey(MUNICIPALITY_ID, FORM_COMP_KEY);
	}

	@Test
	void getPublishedFormWhenNoPublishedVersion() {
		final var detail = "No published version found for form with id '%s' and municipalityId '%s'".formatted(FORM_ID, MUNICIPALITY_ID);
		when(formServiceMock.getPublishedFormByUqKey(MUNICIPALITY_ID, FORM_COMP_KEY))
			.thenThrow(Problem.valueOf(NOT_FOUND, detail));

		webTestClient.get()
			.uri(PATH + "/{formCompKey}", MUNICIPALITY_ID, FORM_COMP_KEY)
			.exchange()
			.expectStatus().isNotFound()
			.expectBody()
			.jsonPath("$.status").isEqualTo(404)
			.jsonPath("$.detail").isEqualTo(detail);

		verify(formServiceMock).getPublishedFormByUqKey(MUNICIPALITY_ID, FORM_COMP_KEY);
	}

	@Test
	void getPublishedFormWhenInvalidFormat() {
		final var invalidKey = "invalid-key";
		final var detail = "Invalid composite key format: '%s'".formatted(invalidKey);
		when(formServiceMock.getPublishedFormByUqKey(MUNICIPALITY_ID, invalidKey))
			.thenThrow(Problem.valueOf(BAD_REQUEST, detail));

		webTestClient.get()
			.uri(PATH + "/{formCompKey}", MUNICIPALITY_ID, invalidKey)
			.exchange()
			.expectStatus().isBadRequest()
			.expectBody()
			.jsonPath("$.status").isEqualTo(400)
			.jsonPath("$.detail").isEqualTo(detail);

		verify(formServiceMock).getPublishedFormByUqKey(MUNICIPALITY_ID, invalidKey);
	}
}
