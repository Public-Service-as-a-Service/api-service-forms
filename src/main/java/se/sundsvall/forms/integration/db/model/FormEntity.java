package se.sundsvall.forms.integration.db.model;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.Objects;
import org.hibernate.annotations.TimeZoneStorage;
import org.hibernate.annotations.UuidGenerator;
import se.sundsvall.forms.integration.db.model.enums.FormTargetRole;

import static java.time.OffsetDateTime.now;
import static java.time.ZoneId.systemDefault;
import static java.time.temporal.ChronoUnit.MILLIS;
import static org.hibernate.annotations.TimeZoneStorageType.NORMALIZE;

@Entity
@Table(name = "form",
	uniqueConstraints = {
		@UniqueConstraint(name = "uq_form_municipality_id_owner_form_key", columnNames = {
			"municipality_id", "owner", "form_key"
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

	@Column(name = "owner", nullable = false)
	private String owner;

	@Column(name = "target_role", nullable = false)
	@Enumerated(EnumType.STRING)
	private FormTargetRole targetRole;

	@Column(name = "target_namespace")
	private String targetNamespace;

	@Column(name = "target_case_type")
	private String targetCaseType;

	@TimeZoneStorage(NORMALIZE)
	@Column(name = "created_at")
	private OffsetDateTime createdAt;

	public static FormEntity create() {
		return new FormEntity();
	}

	public String getId() {
		return id;
	}

	public void setId(final String id) {
		this.id = id;
	}

	public FormEntity withId(final String id) {
		this.id = id;
		return this;
	}

	public String getMunicipalityId() {
		return municipalityId;
	}

	public void setMunicipalityId(final String municipalityId) {
		this.municipalityId = municipalityId;
	}

	public FormEntity withMunicipalityId(final String municipalityId) {
		this.municipalityId = municipalityId;
		return this;
	}

	public String getFormKey() {
		return formKey;
	}

	public void setFormKey(final String formKey) {
		this.formKey = formKey;
	}

	public FormEntity withFormKey(final String formKey) {
		this.formKey = formKey;
		return this;
	}

	public String getName() {
		return name;
	}

	public void setName(final String name) {
		this.name = name;
	}

	public FormEntity withName(final String name) {
		this.name = name;
		return this;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(final String description) {
		this.description = description;
	}

	public FormEntity withDescription(final String description) {
		this.description = description;
		return this;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(final String owner) {
		this.owner = owner;
	}

	public FormEntity withOwner(final String owner) {
		this.owner = owner;
		return this;
	}

	public FormTargetRole getTargetRole() {
		return targetRole;
	}

	public void setTargetRole(final FormTargetRole targetRole) {
		this.targetRole = targetRole;
	}

	public FormEntity withTargetRole(final FormTargetRole targetRole) {
		this.targetRole = targetRole;
		return this;
	}

	public String getTargetNamespace() {
		return targetNamespace;
	}

	public void setTargetNamespace(final String targetNamespace) {
		this.targetNamespace = targetNamespace;
	}

	public FormEntity withTargetNamespace(final String targetNamespace) {
		this.targetNamespace = targetNamespace;
		return this;
	}

	public String getTargetCaseType() {
		return targetCaseType;
	}

	public void setTargetCaseType(final String targetCaseType) {
		this.targetCaseType = targetCaseType;
	}

	public FormEntity withTargetCaseType(final String targetCaseType) {
		this.targetCaseType = targetCaseType;
		return this;
	}

	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(final OffsetDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public FormEntity withCreatedAt(final OffsetDateTime createdAt) {
		this.createdAt = createdAt;
		return this;
	}

	@PrePersist
	void prePersist() {
		createdAt = now(systemDefault()).truncatedTo(MILLIS);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, municipalityId, formKey, name, description, owner, targetRole, targetNamespace, targetCaseType, createdAt);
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
			&& Objects.equals(targetRole, other.targetRole) && Objects.equals(targetNamespace, other.targetNamespace)
			&& Objects.equals(targetCaseType, other.targetCaseType) && Objects.equals(createdAt, other.createdAt);
	}

	@Override
	public String toString() {
		return "FormEntity [id=" + id + ", municipalityId=" + municipalityId + ", formKey=" + formKey + ", name=" + name + ", description=" + description
			+ ", owner=" + owner + ", targetNamespace=" + targetNamespace + ", targetRole=" + targetRole + ", targetCaseType=" + targetCaseType + ", createdAt=" + createdAt + "]";
	}
}
