package se.sundsvall.forms.api.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;
import se.sundsvall.dept44.common.validators.annotation.ValidUuid;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@Schema(description = "Request for creating form data")
public class FormDataRequest {

	@Schema(description = "Id for the form version being answered", examples = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0", requiredMode = REQUIRED)
	@ValidUuid
	private String formVersionId;

	@Schema(description = "Status for form data. IN_PROGRESS for save and SUBMITTED for send in", examples = {
		"IN_PROGRESS", "SUBMITTED"
	}, requiredMode = REQUIRED)
	@NotNull
	private FormDataRequestStatus status;

	@Schema(description = "Data as a JSON", examples = "{\"firstSickDay\":\"2026-12-01\"}", requiredMode = REQUIRED)
	@NotBlank
	private String data;

	public static FormDataRequest create() {
		return new FormDataRequest();
	}

	public String getFormVersionId() {
		return formVersionId;
	}

	public void setFormVersionId(String formVersionId) {
		this.formVersionId = formVersionId;
	}

	public FormDataRequest withFormVersionId(String formVersionId) {
		this.formVersionId = formVersionId;
		return this;
	}

	public FormDataRequestStatus getStatus() {
		return status;
	}

	public void setStatus(FormDataRequestStatus status) {
		this.status = status;
	}

	public FormDataRequest withStatus(FormDataRequestStatus status) {
		this.status = status;
		return this;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public FormDataRequest withData(String data) {
		this.data = data;
		return this;
	}

	/**
	 * Only the length of data is written, so that the form answers, which may hold personal data, never end up in logs.
	 */
	@Override
	public String toString() {
		return "FormDataRequest{" +
			"formVersionId='" + formVersionId + '\'' +
			", status=" + status +
			", dataLength=" + (data != null ? data.length() : null) +
			'}';
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass())
			return false;
		FormDataRequest that = (FormDataRequest) o;
		return Objects.equals(formVersionId, that.formVersionId) && status == that.status && Objects.equals(data, that.data);
	}

	@Override
	public int hashCode() {
		return Objects.hash(formVersionId, status, data);
	}
}
