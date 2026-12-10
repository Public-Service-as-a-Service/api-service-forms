package se.sundsvall.forms.api.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.OffsetDateTime;
import lombok.Builder;
import lombok.With;
import se.sundsvall.forms.integration.db.model.enums.FormDataStatus;

import static io.swagger.v3.oas.annotations.media.Schema.AccessMode.READ_ONLY;

@With
@Builder(setterPrefix = "with")
@Schema(description = "Form data for given form data id")
public record FormDataResponse(

		@Schema(description = "Id for form data", examples = "b82bd8ac-1507-4d9a-958d-369261eecc15", accessMode = READ_ONLY)
		String id,

		@Schema(description = "Id for form version", examples = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0", accessMode = READ_ONLY)
		String formVersionId,

		@Schema(description = "Status for form data", examples = {
				"DRAFT", "SUBMITTED", "COMPLETED"
		}, accessMode = READ_ONLY)
		FormDataStatus status,

		@Schema(description = "Data as a JSON", examples = "{\"firstSickDay\":\"2026-12-01\"}", accessMode = READ_ONLY)
		String data,

		@Schema(description = "Who submitted the form data", examples = "joe01doe", accessMode = READ_ONLY)
		String submittedBy,

		@Schema(description = "When form data was first created", examples = "2026-12-01T10:15:30+01:00", accessMode = READ_ONLY)
		OffsetDateTime createdAt,

		@Schema(description = "When form data was last updated", examples = "2026-12-01T10:15:30+01:00", accessMode = READ_ONLY)
		OffsetDateTime updatedAt,

		@Schema(description = "When form data was submitted", examples = "2026-12-01T10:15:30+01:00", accessMode = READ_ONLY)
		OffsetDateTime submittedAt) {

	/**
	 * Overridden so that the form answers, which may hold personal data, never end up in logs.
	 */
	@Override
	public String toString() {
		return "FormDataResponse[id=" + id + ", formVersionId=" + formVersionId + ", status=" + status
				+ ", dataLength=" + (data != null ? data.length() : null) + ", submittedBy=" + submittedBy
				+ ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + ", submittedAt=" + submittedAt + "]";
	}
}
