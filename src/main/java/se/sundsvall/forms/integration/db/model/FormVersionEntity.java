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
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder(setterPrefix = "with")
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
