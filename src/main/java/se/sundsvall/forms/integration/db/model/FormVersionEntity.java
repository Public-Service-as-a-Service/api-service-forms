package se.sundsvall.forms.integration.db.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.OffsetDateTime;
import java.util.Objects;
import lombok.*;
import org.hibernate.annotations.TimeZoneStorage;
import org.hibernate.annotations.UuidGenerator;
import se.sundsvall.forms.integration.db.model.enums.FormVersionStatus;

import static jakarta.persistence.EnumType.STRING;
import static jakarta.persistence.FetchType.LAZY;
import static java.time.OffsetDateTime.now;
import static java.time.ZoneId.systemDefault;
import static java.time.temporal.ChronoUnit.MILLIS;
import static org.hibernate.annotations.TimeZoneStorageType.NORMALIZE;

/**
 * A version of a form, holding its schemas and status.
 */

@Entity
@Table(name = "form_version",
	uniqueConstraints = {
		@UniqueConstraint(name = "uq_form_version_form_id_version", columnNames = {
			"form_id", "version"
		})
	})
public class FormVersionEntity {

	@Id
	@UuidGenerator
	@Column(name = "id")
	private String id;

	@ManyToOne(fetch = LAZY)
	@JoinColumn(name = "form_id", nullable = false)
	private FormEntity form;

	@Column(name = "version", nullable = false)
	private Integer version;

	@Enumerated(STRING)
	@Column(name = "status", nullable = false)
	private FormVersionStatus status;

	@Column(name = "json_schema", columnDefinition = "longtext")
	private String jsonSchema;

	@Column(name = "ui_schema", columnDefinition = "longtext")
	private String uiSchema;

	@TimeZoneStorage(NORMALIZE)
	@Column(name = "created_at")
	private OffsetDateTime createdAt;

	@TimeZoneStorage(NORMALIZE)
	@Column(name = "published_at")
	private OffsetDateTime publishedAt;

	public static FormVersionEntity create() {
		return new FormVersionEntity();
	}

	public String getId() {
		return id;
	}

	public void setId(final String id) {
		this.id = id;
	}

	public FormVersionEntity withId(final String id) {
		this.id = id;
		return this;
	}

	public FormEntity getForm() {
		return form;
	}

	public void setForm(final FormEntity form) {
		this.form = form;
	}

	public FormVersionEntity withForm(final FormEntity form) {
		this.form = form;
		return this;
	}

	public Integer getVersion() {
		return version;
	}

	public void setVersion(final Integer version) {
		this.version = version;
	}

	public FormVersionEntity withVersion(final Integer version) {
		this.version = version;
		return this;
	}

	public FormVersionStatus getStatus() {
		return status;
	}

	public void setStatus(final FormVersionStatus status) {
		this.status = status;
	}

	public FormVersionEntity withStatus(final FormVersionStatus status) {
		this.status = status;
		return this;
	}

	public String getJsonSchema() {
		return jsonSchema;
	}

	public void setJsonSchema(final String jsonSchema) {
		this.jsonSchema = jsonSchema;
	}

	public FormVersionEntity withJsonSchema(final String jsonSchema) {
		this.jsonSchema = jsonSchema;
		return this;
	}

	public String getUiSchema() {
		return uiSchema;
	}

	public void setUiSchema(final String uiSchema) {
		this.uiSchema = uiSchema;
	}

	public FormVersionEntity withUiSchema(final String uiSchema) {
		this.uiSchema = uiSchema;
		return this;
	}

	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(final OffsetDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public FormVersionEntity withCreatedAt(final OffsetDateTime createdAt) {
		this.createdAt = createdAt;
		return this;
	}

	public OffsetDateTime getPublishedAt() {
		return publishedAt;
	}

	public void setPublishedAt(final OffsetDateTime publishedAt) {
		this.publishedAt = publishedAt;
	}

	public FormVersionEntity withPublishedAt(final OffsetDateTime publishedAt) {
		this.publishedAt = publishedAt;
		return this;
	}

	@PrePersist
	void prePersist() {
		createdAt = now(systemDefault()).truncatedTo(MILLIS);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, formId(form), version, status, jsonSchema, uiSchema, createdAt, publishedAt);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		FormVersionEntity other = (FormVersionEntity) obj;
		return Objects.equals(id, other.id) && Objects.equals(formId(form), formId(other.form)) && Objects.equals(version, other.version)
			&& status == other.status && Objects.equals(jsonSchema, other.jsonSchema) && Objects.equals(uiSchema, other.uiSchema)
			&& Objects.equals(createdAt, other.createdAt) && Objects.equals(publishedAt, other.publishedAt);
	}

	@Override
	public String toString() {
		return "FormVersionEntity [id=" + id + ", formId=" + formId(form) + ", version=" + version + ", status=" + status
			+ ", jsonSchema=" + jsonSchema + ", uiSchema=" + uiSchema + ", createdAt=" + createdAt + ", publishedAt=" + publishedAt + "]";
	}

	private static String formId(FormEntity form) {
		return form != null ? form.getId() : null;
	}
}
