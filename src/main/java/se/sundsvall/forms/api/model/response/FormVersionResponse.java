package se.sundsvall.forms.api.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.OffsetDateTime;
import java.util.Objects;
import se.sundsvall.forms.integration.db.model.enums.FormVersionStatus;

import static io.swagger.v3.oas.annotations.media.Schema.AccessMode.READ_ONLY;

/**
 * A version of a form with its JSON schema and UI schema.
 */
@Schema(description = "Form version for given form version id")
public class FormVersionResponse {

	@Schema(description = "Id for form version", examples = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0", accessMode = READ_ONLY)
	private String id;

	@Schema(description = "Version number", examples = "1", accessMode = READ_ONLY)
	private Integer version;

	@Schema(description = "Status for form version", examples = {
		"DRAFT", "PUBLISHED", "ARCHIVED"
	}, accessMode = READ_ONLY)
	private FormVersionStatus status;

	@Schema(description = "JSON schema as text", examples = "{\"type\":\"object\"}", accessMode = READ_ONLY)
	private String jsonSchema;

	@Schema(description = "UI schema as text", examples = "{\"ui:order\":[]}", accessMode = READ_ONLY)
	private String uiSchema;

	@Schema(description = "When form version was created", examples = "2026-12-01T10:15:30+01:00", accessMode = READ_ONLY)
	private OffsetDateTime createdAt;

	@Schema(description = "When form version was published", examples = "2026-12-01T10:15:30+01:00", accessMode = READ_ONLY)
	private OffsetDateTime publishedAt;

	public static FormVersionResponse create() {
		return new FormVersionResponse();
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public FormVersionResponse withId(String id) {
		this.id = id;
		return this;
	}

	public Integer getVersion() {
		return version;
	}

	public void setVersion(Integer version) {
		this.version = version;
	}

	public FormVersionResponse withVersion(Integer version) {
		this.version = version;
		return this;
	}

	public FormVersionStatus getStatus() {
		return status;
	}

	public void setStatus(FormVersionStatus status) {
		this.status = status;
	}

	public FormVersionResponse withStatus(FormVersionStatus status) {
		this.status = status;
		return this;
	}

	public String getJsonSchema() {
		return jsonSchema;
	}

	public void setJsonSchema(String jsonSchema) {
		this.jsonSchema = jsonSchema;
	}

	public FormVersionResponse withJsonSchema(String jsonSchema) {
		this.jsonSchema = jsonSchema;
		return this;
	}

	public String getUiSchema() {
		return uiSchema;
	}

	public void setUiSchema(String uiSchema) {
		this.uiSchema = uiSchema;
	}

	public FormVersionResponse withUiSchema(String uiSchema) {
		this.uiSchema = uiSchema;
		return this;
	}

	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(OffsetDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public FormVersionResponse withCreatedAt(OffsetDateTime createdAt) {
		this.createdAt = createdAt;
		return this;
	}

	public OffsetDateTime getPublishedAt() {
		return publishedAt;
	}

	public void setPublishedAt(OffsetDateTime publishedAt) {
		this.publishedAt = publishedAt;
	}

	public FormVersionResponse withPublishedAt(OffsetDateTime publishedAt) {
		this.publishedAt = publishedAt;
		return this;
	}

	@Override
	public String toString() {
		return "FormVersionResponse{" +
			"id='" + id + '\'' +
			", version=" + version +
			", status=" + status +
			", jsonSchema='" + jsonSchema + '\'' +
			", uiSchema='" + uiSchema + '\'' +
			", createdAt=" + createdAt +
			", publishedAt=" + publishedAt +
			'}';
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass())
			return false;
		FormVersionResponse that = (FormVersionResponse) o;
		return Objects.equals(id, that.id) && Objects.equals(version, that.version) && status == that.status && Objects.equals(jsonSchema, that.jsonSchema) && Objects.equals(uiSchema, that.uiSchema) && Objects.equals(createdAt, that.createdAt) && Objects
			.equals(publishedAt, that.publishedAt);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, version, status, jsonSchema, uiSchema, createdAt, publishedAt);
	}

}
