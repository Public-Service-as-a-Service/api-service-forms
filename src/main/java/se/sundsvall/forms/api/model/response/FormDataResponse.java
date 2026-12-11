package se.sundsvall.forms.api.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.OffsetDateTime;
import java.util.Objects;
import se.sundsvall.forms.integration.db.model.enums.FormDataStatus;

import static io.swagger.v3.oas.annotations.media.Schema.AccessMode.READ_ONLY;

@Schema(description = "Form data for given form data id")
public class FormDataResponse {

	@Schema(description = "Id for form data", examples = "b82bd8ac-1507-4d9a-958d-369261eecc15", accessMode = READ_ONLY)
	private String id;

	@Schema(description = "Id for form version", examples = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0", accessMode = READ_ONLY)
	private String formVersionId;

	@Schema(description = "Status for form data", examples = {
			"DRAFT", "SUBMITTED", "COMPLETED"
	}, accessMode = READ_ONLY)
	private FormDataStatus status;

	@Schema(description = "Data as a JSON", examples = "{\"firstSickDay\":\"2026-12-01\"}", accessMode = READ_ONLY)
	private String data;

	@Schema(description = "Who submitted the form data", examples = "joe01doe", accessMode = READ_ONLY)
	private String submittedBy;

	@Schema(description = "When form data was first created", examples = "2026-12-01T10:15:30+01:00", accessMode = READ_ONLY)
	private OffsetDateTime createdAt;

	@Schema(description = "When form data was last updated", examples = "2026-12-01T10:15:30+01:00", accessMode = READ_ONLY)
	private OffsetDateTime updatedAt;

	@Schema(description = "When form data was submitted", examples = "2026-12-01T10:15:30+01:00", accessMode = READ_ONLY)
	private OffsetDateTime submittedAt;

	public static FormDataResponse create() {
		return new FormDataResponse();
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public FormDataResponse withId(String id) {
		this.id = id;
		return this;
	}

	public String getFormVersionId() {
		return formVersionId;
	}

	public void setFormVersionId(String formVersionId) {
		this.formVersionId = formVersionId;
	}

	public FormDataResponse withFormVersionId(String formVersionId) {
		this.formVersionId = formVersionId;
		return this;
	}

	public FormDataStatus getStatus() {
		return status;
	}

	public void setStatus(FormDataStatus status) {
		this.status = status;
	}

	public FormDataResponse withStatus(FormDataStatus status) {
		this.status = status;
		return this;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public FormDataResponse withData(String data) {
		this.data = data;
		return this;
	}

	public String getSubmittedBy() {
		return submittedBy;
	}

	public void setSubmittedBy(String submittedBy) {
		this.submittedBy = submittedBy;
	}

	public FormDataResponse withSubmittedBy(String submittedBy) {
		this.submittedBy = submittedBy;
		return this;
	}

	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(OffsetDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public FormDataResponse withCreatedAt(OffsetDateTime createdAt) {
		this.createdAt = createdAt;
		return this;
	}

	public OffsetDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(OffsetDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public FormDataResponse withUpdatedAt(OffsetDateTime updatedAt) {
		this.updatedAt = updatedAt;
		return this;
	}

	public OffsetDateTime getSubmittedAt() {
		return submittedAt;
	}

	public void setSubmittedAt(OffsetDateTime submittedAt) {
		this.submittedAt = submittedAt;
	}

	public FormDataResponse withSubmittedAt(OffsetDateTime submittedAt) {
		this.submittedAt = submittedAt;
		return this;
	}

	/**
	 * Only the length of data is written, so that the form answers, which may hold personal data, never end up in logs.
	 */
	@Override
	public String toString() {
		return "FormDataResponse{" +
				"id='" + id + '\'' +
				", formVersionId='" + formVersionId + '\'' +
				", status=" + status +
				", dataLength=" + (data != null ? data.length() : null) +
				", submittedBy='" + submittedBy + '\'' +
				", createdAt=" + createdAt +
				", updatedAt=" + updatedAt +
				", submittedAt=" + submittedAt +
				'}';
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass())
			return false;
		FormDataResponse that = (FormDataResponse) o;
		return Objects.equals(id, that.id) && Objects.equals(formVersionId, that.formVersionId) && status == that.status && Objects.equals(data, that.data)
				&& Objects.equals(submittedBy, that.submittedBy) && Objects.equals(createdAt, that.createdAt) && Objects.equals(updatedAt, that.updatedAt)
				&& Objects.equals(submittedAt, that.submittedAt);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, formVersionId, status, data, submittedBy, createdAt, updatedAt, submittedAt);
	}
}
