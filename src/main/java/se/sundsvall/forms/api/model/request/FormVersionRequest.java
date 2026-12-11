package se.sundsvall.forms.api.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.With;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

/**
 * Request for creating a new version of a form.
 */
@With
@Builder(setterPrefix = "with")
@Schema(description = "Request for creating a form version")
public record FormVersionRequest(

	@Schema(description = "JSON schema as text",
		examples = "{\"type\":\"object\"}",
		requiredMode = REQUIRED) @NotBlank String jsonSchema,

	@Schema(description = "UI schema as text", examples = "{\"ui:order\":[]}") String uiSchema) {
}
