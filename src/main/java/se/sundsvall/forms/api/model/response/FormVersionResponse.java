package se.sundsvall.forms.api.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.OffsetDateTime;
import lombok.Builder;
import lombok.With;
import se.sundsvall.forms.integration.db.model.enums.FormVersionStatus;

import static io.swagger.v3.oas.annotations.media.Schema.AccessMode.READ_ONLY;

/**
 * A version of a form with its JSON schema and UI schema.
 */
@With
@Builder(setterPrefix = "with")
@Schema(description = "Form version for given form version id")
public record FormVersionResponse(

	@Schema(description = "Id for form version", examples = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0", accessMode = READ_ONLY) String id,

	@Schema(description = "Version number", examples = "1", accessMode = READ_ONLY) Integer version,

	@Schema(description = "Status for form version", examples = {
		"DRAFT", "PUBLISHED"
	}, accessMode = READ_ONLY) FormVersionStatus status,

	@Schema(description = "JSON schema as text", examples = "{\"type\":\"object\"}", accessMode = READ_ONLY) String jsonSchema,

	@Schema(description = "UI schema as text", examples = "{\"ui:order\":[]}", accessMode = READ_ONLY) String uiSchema,

	@Schema(description = "When form version was created", examples = "2026-12-01T10:15:30+01:00", accessMode = READ_ONLY) OffsetDateTime createdAt,

	@Schema(description = "When form version was published", examples = "2026-12-01T10:15:30+01:00", accessMode = READ_ONLY) OffsetDateTime publishedAt) {
}
