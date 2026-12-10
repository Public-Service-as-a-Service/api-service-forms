package se.sundsvall.forms.api.model;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.OffsetDateTime;
import java.util.Objects;

import static io.swagger.v3.oas.annotations.media.Schema.AccessMode.READ_ONLY;

@Schema(description = "Form model", accessMode = READ_ONLY)
public class Form {

	@Schema(description = "Form ID", examples = "7d3f6e1a-1b2c-4d5e-8f90-123456789001", accessMode = READ_ONLY)
	private String id;

	@Schema(description = "Unique key of the form within the municipality", examples = "sjukfranvaro", accessMode = READ_ONLY)
	private String formKey;

	@Schema(description = "Form name", examples = "Anmälan om sjukfrånvaro", accessMode = READ_ONLY)
	private String name;

	@Schema(description = "Description of the form purpose", examples = "Form for reporting sick leave", accessMode = READ_ONLY)
	private String description;

	@Schema(description = "Owner of the form", examples = "Lön och pension", accessMode = READ_ONLY)
	private String owner;

	@Schema(description = "Namespace where errands from this form are created", examples = "LOP", accessMode = READ_ONLY)
	private String targetNamespace;

	@Schema(description = "Case type of errands created from this form", examples = "SICK_LEAVE", accessMode = READ_ONLY)
	private String targetCaseType;

	@Schema(description = "Created timestamp", accessMode = READ_ONLY)
	private OffsetDateTime createdAt;

	public static Form create() {
		return new Form();
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Form withId(String id) {
		this.id = id;
		return this;
	}

	public String getFormKey() {
		return formKey;
	}

	public void setFormKey(String formKey) {
		this.formKey = formKey;
	}

	public Form withFormKey(String formKey) {
		this.formKey = formKey;
		return this;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Form withName(String name) {
		this.name = name;
		return this;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Form withDescription(String description) {
		this.description = description;
		return this;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public Form withOwner(String owner) {
		this.owner = owner;
		return this;
	}

	public String getTargetNamespace() {
		return targetNamespace;
	}

	public void setTargetNamespace(String targetNamespace) {
		this.targetNamespace = targetNamespace;
	}

	public Form withTargetNamespace(String targetNamespace) {
		this.targetNamespace = targetNamespace;
		return this;
	}

	public String getTargetCaseType() {
		return targetCaseType;
	}

	public void setTargetCaseType(String targetCaseType) {
		this.targetCaseType = targetCaseType;
	}

	public Form withTargetCaseType(String targetCaseType) {
		this.targetCaseType = targetCaseType;
		return this;
	}

	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(OffsetDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Form withCreatedAt(OffsetDateTime createdAt) {
		this.createdAt = createdAt;
		return this;
	}

	@Override
	public int hashCode() {
		return Objects.hash(createdAt, description, formKey, id, name, owner, targetCaseType, targetNamespace);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (getClass() != obj.getClass()) {
			return false;
		}
		Form other = (Form) obj;
		return Objects.equals(createdAt, other.createdAt) && Objects.equals(description, other.description) && Objects.equals(formKey, other.formKey) && Objects.equals(id, other.id) && Objects.equals(name, other.name)
			&& Objects.equals(owner, other.owner) && Objects.equals(targetCaseType, other.targetCaseType) && Objects.equals(targetNamespace, other.targetNamespace);
	}

	@Override
	public String toString() {
		return "Form [id=" + id + ", formKey=" + formKey + ", name=" + name + ", description=" + description + ", owner=" + owner + ", targetNamespace=" + targetNamespace + ", targetCaseType=" + targetCaseType + ", createdAt=" + createdAt + "]";
	}
}
