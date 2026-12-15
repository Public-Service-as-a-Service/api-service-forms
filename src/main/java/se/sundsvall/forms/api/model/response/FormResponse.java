package se.sundsvall.forms.api.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.OffsetDateTime;
import java.util.Objects;

import static io.swagger.v3.oas.annotations.media.Schema.AccessMode.READ_ONLY;

@Schema(description = "Form model", accessMode = READ_ONLY)
public class FormResponse {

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

	@Schema(description = "Created timestamp", examples = "2026-12-01T10:15:30+01:00", accessMode = READ_ONLY)
	private OffsetDateTime createdAt;

	@Schema(description = "The published version of the form, with JSON schema and UI schema. Only set when a single form is fetched", accessMode = READ_ONLY)
	private FormVersionResponse version;

	public static FormResponse create() {
		return new FormResponse();
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public FormResponse withId(String id) {
		this.id = id;
		return this;
	}

	public String getFormKey() {
		return formKey;
	}

	public void setFormKey(String formKey) {
		this.formKey = formKey;
	}

	public FormResponse withFormKey(String formKey) {
		this.formKey = formKey;
		return this;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public FormResponse withName(String name) {
		this.name = name;
		return this;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public FormResponse withDescription(String description) {
		this.description = description;
		return this;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public FormResponse withOwner(String owner) {
		this.owner = owner;
		return this;
	}

	public String getTargetNamespace() {
		return targetNamespace;
	}

	public void setTargetNamespace(String targetNamespace) {
		this.targetNamespace = targetNamespace;
	}

	public FormResponse withTargetNamespace(String targetNamespace) {
		this.targetNamespace = targetNamespace;
		return this;
	}

	public String getTargetCaseType() {
		return targetCaseType;
	}

	public void setTargetCaseType(String targetCaseType) {
		this.targetCaseType = targetCaseType;
	}

	public FormResponse withTargetCaseType(String targetCaseType) {
		this.targetCaseType = targetCaseType;
		return this;
	}

	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(OffsetDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public FormResponse withCreatedAt(OffsetDateTime createdAt) {
		this.createdAt = createdAt;
		return this;
	}

	public FormVersionResponse getVersion() {
		return version;
	}

	public void setVersion(FormVersionResponse version) {
		this.version = version;
	}

	public FormResponse withVersion(FormVersionResponse version) {
		this.version = version;
		return this;
	}

	@Override
	public String toString() {
		return "FormResponse{" +
			"id='" + id + '\'' +
			", formKey='" + formKey + '\'' +
			", name='" + name + '\'' +
			", description='" + description + '\'' +
			", owner='" + owner + '\'' +
			", targetNamespace='" + targetNamespace + '\'' +
			", targetCaseType='" + targetCaseType + '\'' +
			", createdAt=" + createdAt +
			", version=" + version +
			'}';
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass())
			return false;
		FormResponse that = (FormResponse) o;
		return Objects.equals(id, that.id) && Objects.equals(formKey, that.formKey) && Objects.equals(name, that.name) && Objects.equals(description, that.description) && Objects.equals(owner, that.owner) && Objects.equals(targetNamespace,
			that.targetNamespace) && Objects.equals(targetCaseType, that.targetCaseType) && Objects.equals(createdAt, that.createdAt) && Objects.equals(version, that.version);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, formKey, name, description, owner, targetNamespace, targetCaseType, createdAt, version);
	}

}
