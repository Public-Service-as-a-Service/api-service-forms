package se.sundsvall.forms.api.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.OffsetDateTime;
import lombok.Builder;
import lombok.With;

import static io.swagger.v3.oas.annotations.media.Schema.AccessMode.READ_ONLY;

@With
@Builder(setterPrefix = "with")
@Schema(description = "Form model", accessMode = READ_ONLY)
public record FormResponse(

	@Schema(description = "Form ID", examples = "7d3f6e1a-1b2c-4d5e-8f90-123456789001", accessMode = READ_ONLY) String id,

	@Schema(description = "Unique key of the form within the municipality", examples = "sjukfranvaro", accessMode = READ_ONLY) String formKey,

	@Schema(description = "Form name", examples = "Anmälan om sjukfrånvaro", accessMode = READ_ONLY) String name,

	@Schema(description = "Description of the form purpose", examples = "Form for reporting sick leave", accessMode = READ_ONLY) String description,

	@Schema(description = "Owner of the form", examples = "Lön och pension", accessMode = READ_ONLY) String owner,

	@Schema(description = "Namespace where errands from this form are created", examples = "LOP", accessMode = READ_ONLY) String targetNamespace,

	@Schema(description = "Case type of errands created from this form", examples = "SICK_LEAVE", accessMode = READ_ONLY) String targetCaseType,

	@Schema(description = "Created timestamp", examples = "2026-12-01T10:15:30+01:00", accessMode = READ_ONLY) OffsetDateTime createdAt) {
}
