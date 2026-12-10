package se.sundsvall.forms.api.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;
import se.sundsvall.dept44.common.validators.annotation.ValidUuid;
import se.sundsvall.forms.integration.db.model.enums.FormDataStatus;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@Schema(description = "Request for creating form data")
public class FormDataRequest {

    @Schema(description = "Id for the form version being answered", examples = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0", requiredMode = REQUIRED)
    @ValidUuid
    private String formVersionId;

    @Schema(description = "Status for form data. DRAFT for save and SUBMITTED for send in", examples = {"SUBMITTED", "DRAFT"}, requiredMode = REQUIRED)
    @NotNull
    private FormDataStatus status;

    @Schema(description = "Data as a JSON", examples = "{\"firstSickDay\":\"2026-12-01\"}", requiredMode = REQUIRED)
    @NotBlank
    private String data;

    public static FormDataRequest create() {
        return new FormDataRequest();
    }

    public String getFormVersionId() {
        return formVersionId;
    }

    public void setFormVersionId(final String formVersionId) {
        this.formVersionId = formVersionId;
    }

    public FormDataRequest withFormVersionId(final String formVersionId) {
        this.formVersionId = formVersionId;
        return this;
    }

    public FormDataStatus getStatus() {
        return status;
    }

    public void setStatus(final FormDataStatus status) {
        this.status = status;
    }

    public FormDataRequest withStatus(final FormDataStatus status) {
        this.status = status;
        return this;
    }

    public String getData() {
        return data;
    }

    public void setData(final String data) {
        this.data = data;
    }

    public FormDataRequest withData(final String data) {
        this.data = data;
        return this;
    }

    @Override
    public boolean equals(final Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final var that = (FormDataRequest) o;
        return Objects.equals(formVersionId, that.formVersionId) && status == that.status && Objects.equals(data, that.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(formVersionId, status, data);
    }

    @Override
    public String toString() {
        return "FormDataRequest{" + "formVersionId='" + formVersionId + '\'' + ", status=" + status
                + ", dataLength=" + (data != null ? data.length() : null) + '}';
    }
}