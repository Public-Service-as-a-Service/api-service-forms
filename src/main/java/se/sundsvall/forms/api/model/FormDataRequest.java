package se.sundsvall.forms.api.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.With;
import se.sundsvall.dept44.common.validators.annotation.ValidUuid;
import se.sundsvall.forms.integration.db.model.enums.FormDataStatus;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@With
@Builder(setterPrefix = "with")
@Schema(description = "Request for creating form data")
public record FormDataRequest(

        @Schema(description = "Id for the form version being answered", examples = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0", requiredMode = REQUIRED)
        @ValidUuid
        String formVersionId,

        @Schema(description = "Status for form data. DRAFT for save and SUBMITTED for send in", examples = {
                "SUBMITTED", "DRAFT"
        }, requiredMode = REQUIRED)
        @NotNull
        FormDataStatus status,

        @Schema(description = "Data as a JSON", examples = "{\"firstSickDay\":\"2026-12-01\"}", requiredMode = REQUIRED)
        @NotBlank
        String data) {

    /**
     * Overridden so that the form answers, which may hold personal data, never end up in logs.
     */
    @Override
    public String toString() {
        return "FormDataRequest[formVersionId=" + formVersionId + ", status=" + status
                + ", dataLength=" + (data != null ? data.length() : null) + "]";
    }
}
