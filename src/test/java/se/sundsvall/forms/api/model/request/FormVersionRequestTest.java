package se.sundsvall.forms.api.model.request;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests the builder and with-methods of FormVersionRequest.
 */
class FormVersionRequestTest {

	@Test
	void testBuilderMethods() {
		final var jsonSchema = "{\"type\":\"object\"}";
		final var uiSchema = "{\"ui:order\":[]}";

		final var request = FormVersionRequest.builder()
			.withJsonSchema(jsonSchema)
			.withUiSchema(uiSchema)
			.build();

		assertThat(request).hasNoNullFieldsOrProperties();
		assertThat(request.jsonSchema()).isEqualTo(jsonSchema);
		assertThat(request.uiSchema()).isEqualTo(uiSchema);
	}

	@Test
	void testWith() {
		final var request = FormVersionRequest.builder().withJsonSchema("{}").build();

		assertThat(request.withJsonSchema("{\"type\":\"object\"}").jsonSchema()).isEqualTo("{\"type\":\"object\"}");
		assertThat(request.jsonSchema()).isEqualTo("{}");
	}

	@Test
	void testNoDirtOnCreatedRecord() {
		assertThat(FormVersionRequest.builder().build()).hasAllNullFieldsOrProperties();
	}
}
