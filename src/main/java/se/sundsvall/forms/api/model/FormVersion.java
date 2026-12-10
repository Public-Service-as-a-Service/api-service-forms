package se.sundsvall.forms.api.model;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.OffsetDateTime;
import java.util.Objects;
import se.sundsvall.forms.integration.db.model.enums.FormVersionStatus;

/**
 * A version of a form with its JSON schema and UI schema.
 */
@Schema(description = "Form version model")
public class FormVersion {

	@Schema(description = "Unique id of the form version", example = "7a2d3b4f-2222-4d4d-8b8b-000000000001")
	private String id;

	@Schema(description = "Version number", example = "1")
	private Integer version;

	@Schema(description = "Status of the form version", example = "PUBLISHED")
	private FormVersionStatus status;

	@Schema(description = "JSON schema as text", example = "{\"type\":\"object\"}")
	private String jsonSchema;

	@Schema(description = "UI schema as text", example = "{\"ui:order\":[]}")
	private String uiSchema;

	@Schema(description = "When the version was published", example = "2026-12-08T11:00:00+01:00")
	private OffsetDateTime publishedAt;

	public static FormVersion create() {
		return new FormVersion();
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public FormVersion withId(String id) {
		this.id = id;
		return this;
	}

	public Integer getVersion() {
		return version;
	}

	public void setVersion(Integer version) {
		this.version = version;
	}

	public FormVersion withVersion(Integer version) {
		this.version = version;
		return this;
	}

	public FormVersionStatus getStatus() {
		return status;
	}

	public void setStatus(FormVersionStatus status) {
		this.status = status;
	}

	public FormVersion withStatus(FormVersionStatus status) {
		this.status = status;
		return this;
	}

	public String getJsonSchema() {
		return jsonSchema;
	}

	public void setJsonSchema(String jsonSchema) {
		this.jsonSchema = jsonSchema;
	}

	public FormVersion withJsonSchema(String jsonSchema) {
		this.jsonSchema = jsonSchema;
		return this;
	}

	public String getUiSchema() {
		return uiSchema;
	}

	public void setUiSchema(String uiSchema) {
		this.uiSchema = uiSchema;
	}

	public FormVersion withUiSchema(String uiSchema) {
		this.uiSchema = uiSchema;
		return this;
	}

	public OffsetDateTime getPublishedAt() {
		return publishedAt;
	}

	public void setPublishedAt(OffsetDateTime publishedAt) {
		this.publishedAt = publishedAt;
	}

	public FormVersion withPublishedAt(OffsetDateTime publishedAt) {
		this.publishedAt = publishedAt;
		return this;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, version, status, jsonSchema, uiSchema, publishedAt);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		FormVersion other = (FormVersion) obj;
		return Objects.equals(id, other.id) && Objects.equals(version, other.version) && status == other.status
			&& Objects.equals(jsonSchema, other.jsonSchema) && Objects.equals(uiSchema, other.uiSchema)
			&& Objects.equals(publishedAt, other.publishedAt);
	}

	@Override
	public String toString() {
		return "FormVersion [id=" + id + ", version=" + version + ", status=" + status + ", jsonSchema=" + jsonSchema
			+ ", uiSchema=" + uiSchema + ", publishedAt=" + publishedAt + "]";
	}
}
