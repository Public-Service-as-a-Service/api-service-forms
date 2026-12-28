package se.sundsvall.forms.api.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.OffsetDateTime;
import java.util.Objects;

import static io.swagger.v3.oas.annotations.media.Schema.AccessMode.READ_ONLY;

@Schema(description = "Form model", accessMode = READ_ONLY)
public class FormResponse {

	@Schema(description = "Unique composite key of the form, on the format {municipalityId}_{owner}_{formKey}", examples = "2281_lop_sjukfranvaro", accessMode = READ_ONLY)
	private String formCompKey;

	@Schema(description = "Unique key of the form within the municipality", examples = "sjukfranvaro", accessMode = READ_ONLY)
	private String formKey;

	@Schema(description = "Form name", examples = "Anmälan om sjukfrånvaro", accessMode = READ_ONLY)
	private String name;

	@Schema(description = "Description of the form purpose", examples = "Form for reporting sick leave", accessMode = READ_ONLY)
	private String description;

	@Schema(description = "Owner of the form", examples = "lop", accessMode = READ_ONLY)
	private String owner;

	@Schema(description = "User role the form belongs to", examples = "MANAGER", accessMode = READ_ONLY)
	private String targetRole;

	@Schema(description = "Namespace where errands from this form are created", examples = "LOP", accessMode = READ_ONLY)
	private String targetNamespace;

	@Schema(description = "Case type of errands created from this form", examples = "SICK_LEAVE", accessMode = READ_ONLY)
	private String targetCaseType;

	@Schema(description = "Created timestamp", examples = "2026-12-01T10:15:30+01:00", accessMode = READ_ONLY)
	private OffsetDateTime createdAt;

	public static FormResponse create() {
		return new FormResponse();
	}

	public String getFormCompKey() {
		return formCompKey;
	}

	public void setFormCompKey(String formCompKey) {
		this.formCompKey = formCompKey;
	}

	public FormResponse withFormCompKey(String id) {
		this.formCompKey = id;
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

	public String getTargetRole() {
		return targetRole;
	}

	public void setTargetRole(final String targetRole) {
		this.targetRole = targetRole;
	}

	public FormResponse withTargetRole(final String targetRole) {
		this.targetRole = targetRole;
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

	@Override
	public String toString() {
		return "FormResponse{" +
			"formCompKey='" + formCompKey + '\'' +
			", formKey='" + formKey + '\'' +
			", name='" + name + '\'' +
			", description='" + description + '\'' +
			", owner='" + owner + '\'' +
			", targetNamespace='" + targetNamespace + '\'' +
			", targetRole='" + targetRole + '\'' +
			", targetCaseType='" + targetCaseType + '\'' +
			", createdAt=" + createdAt +
			'}';
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass())
			return false;
		FormResponse that = (FormResponse) o;
		return Objects.equals(formCompKey, that.formCompKey) && Objects.equals(formKey, that.formKey) && Objects.equals(name, that.name) && Objects.equals(description, that.description) && Objects.equals(owner, that.owner)
			&& Objects.equals(targetRole, that.targetRole) && Objects.equals(targetNamespace,
				that.targetNamespace) && Objects.equals(targetCaseType, that.targetCaseType) && Objects.equals(createdAt, that.createdAt);
	}

	@Override
	public int hashCode() {
		return Objects.hash(formCompKey, formKey, name, description, owner, targetRole, targetNamespace, targetCaseType, createdAt);
	}

}
