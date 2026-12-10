package se.sundsvall.forms.integration.db.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.OffsetDateTime;
import java.util.Objects;

import lombok.*;
import org.hibernate.annotations.TimeZoneStorage;
import org.hibernate.annotations.UuidGenerator;

import static java.time.OffsetDateTime.now;
import static java.time.ZoneId.systemDefault;
import static java.time.temporal.ChronoUnit.MILLIS;
import static org.hibernate.annotations.TimeZoneStorageType.NORMALIZE;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder(setterPrefix = "with")
@Entity
@Table(name = "form",
	uniqueConstraints = {
		@UniqueConstraint(name = "uq_form_municipality_id_form_key", columnNames = {
			"municipality_id", "form_key"
		})
	})
public class FormEntity {

	@Id
	@UuidGenerator
	@Column(name = "id")
	private String id;

	@Column(name = "municipality_id", nullable = false)
	private String municipalityId;

	@Column(name = "form_key", nullable = false)
	private String formKey;

	@Column(name = "name", nullable = false)
	private String name;

	@Column(name = "description", columnDefinition = "text")
	private String description;

	@Column(name = "owner")
	private String owner;

	@Column(name = "target_namespace")
	private String targetNamespace;

	@Column(name = "target_case_type")
	private String targetCaseType;

	@TimeZoneStorage(NORMALIZE)
	@Column(name = "created_at")
	private OffsetDateTime createdAt;

	@PrePersist
	void prePersist() {
		createdAt = now(systemDefault()).truncatedTo(MILLIS);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, municipalityId, formKey, name, description, owner, targetNamespace, targetCaseType, createdAt);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		FormEntity other = (FormEntity) obj;
		return Objects.equals(id, other.id) && Objects.equals(municipalityId, other.municipalityId) && Objects.equals(formKey, other.formKey)
			&& Objects.equals(name, other.name) && Objects.equals(description, other.description) && Objects.equals(owner, other.owner)
			&& Objects.equals(targetNamespace, other.targetNamespace) && Objects.equals(targetCaseType, other.targetCaseType)
			&& Objects.equals(createdAt, other.createdAt);
	}

	@Override
	public String toString() {
		return "FormEntity [id=" + id + ", municipalityId=" + municipalityId + ", formKey=" + formKey + ", name=" + name + ", description=" + description
			+ ", owner=" + owner + ", targetNamespace=" + targetNamespace + ", targetCaseType=" + targetCaseType + ", createdAt=" + createdAt + "]";
	}
}
