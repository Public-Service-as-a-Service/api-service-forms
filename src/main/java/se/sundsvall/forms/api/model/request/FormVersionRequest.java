package se.sundsvall.forms.api.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.util.Objects;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

/**
 * Request for creating a new version of a form.
 */
@Schema(description = "Request for creating a form version")
public class FormVersionRequest {

	@Schema(description = "JSON schema as text", examples = "{\"type\":\"object\"}", requiredMode = REQUIRED)
	@NotBlank
	private String jsonSchema;

	@Schema(description = "UI schema as text", examples = "{\"ui:order\":[]}")
	private String uiSchema;

	public static FormVersionRequest create() {
		return new FormVersionRequest();
	}

	public String getJsonSchema() {
		return jsonSchema;
	}

	public void setJsonSchema(String jsonSchema) {
		this.jsonSchema = jsonSchema;
	}

	public FormVersionRequest withJsonSchema(String jsonSchema) {
		this.jsonSchema = jsonSchema;
		return this;
	}

	public String getUiSchema() {
		return uiSchema;
	}

	public void setUiSchema(String uiSchema) {
		this.uiSchema = uiSchema;
	}

	public FormVersionRequest withUiSchema(String uiSchema) {
		this.uiSchema = uiSchema;
		return this;
	}

	@Override
	public String toString() {
		return "FormVersionRequest{" +
				"jsonSchema='" + jsonSchema + '\'' +
				", uiSchema='" + uiSchema + '\'' +
				'}';
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass())
			return false;
		FormVersionRequest that = (FormVersionRequest) o;
		return Objects.equals(jsonSchema, that.jsonSchema) && Objects.equals(uiSchema, that.uiSchema);
	}

	@Override
	public int hashCode() {
		return Objects.hash(jsonSchema, uiSchema);
	}

}
