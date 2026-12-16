package se.sundsvall.forms.api.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import se.sundsvall.forms.api.model.response.FormResponse;
import se.sundsvall.forms.integration.db.model.enums.FormTargetRole;

import java.util.Objects;

import static io.swagger.v3.oas.annotations.media.Schema.AccessMode.READ_ONLY;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@Schema(description = "Request for creating a form")
public class FormRequest {

	@Schema(description = "Unique key of the form within the municipality", examples = "sjukfranvaro", requiredMode = REQUIRED)
	@NotBlank
	private String formKey;

	@Schema(description = "Form name", examples = "Anmälan om sjukfrånvaro", requiredMode = REQUIRED)
	@NotBlank
	private String name;

	@Schema(description = "Description of the form purpose", examples = "Form for reporting sick leave")
	private String description;

	@Schema(description = "Owner of the form", examples = "Lön och pension")
	private String owner;

	@Schema(description = "User role the form belongs to", examples = "MANAGER", accessMode = READ_ONLY)
	private FormTargetRole targetRole;

	@Schema(description = "Namespace where errands from this form are created", examples = "LOP")
	private String targetNamespace;

	@Schema(description = "Case type of errands created from this form", examples = "SICK_LEAVE")
	private String targetCaseType;

	public static FormRequest create() {
		return new FormRequest();
	}

	public String getFormKey() {
		return formKey;
	}

	public void setFormKey(String formKey) {
		this.formKey = formKey;
	}

	public FormRequest withFormKey(String formKey) {
		this.formKey = formKey;
		return this;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public FormRequest withName(String name) {
		this.name = name;
		return this;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public FormRequest withDescription(String description) {
		this.description = description;
		return this;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public FormRequest withOwner(String owner) {
		this.owner = owner;
		return this;
	}

    public FormTargetRole getTargetRole() {
        return targetRole;
    }

    public void setTargetRole(final FormTargetRole targetRole) {
        this.targetRole = targetRole;
    }

	public FormRequest withTargetRole(final FormTargetRole targetRole) {
		this.targetRole = targetRole;
		return this;
	}

    public String getTargetNamespace() {
		return targetNamespace;
	}

	public void setTargetNamespace(String targetNamespace) {
		this.targetNamespace = targetNamespace;
	}

	public FormRequest withTargetNamespace(String targetNamespace) {
		this.targetNamespace = targetNamespace;
		return this;
	}

	public String getTargetCaseType() {
		return targetCaseType;
	}

	public void setTargetCaseType(String targetCaseType) {
		this.targetCaseType = targetCaseType;
	}

	public FormRequest withTargetCaseType(String targetCaseType) {
		this.targetCaseType = targetCaseType;
		return this;
	}

	@Override
	public String toString() {
		return "FormRequest{" +
			"formKey='" + formKey + '\'' +
			", name='" + name + '\'' +
			", description='" + description + '\'' +
			", owner='" + owner + '\'' +
			", targetNamespace='" + targetNamespace + '\'' +
			", targetCaseType='" + targetCaseType + '\'' +
			'}';
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass())
			return false;
		FormRequest that = (FormRequest) o;
		return Objects.equals(formKey, that.formKey) && Objects.equals(name, that.name) && Objects.equals(description, that.description) && Objects.equals(owner, that.owner) && Objects.equals(targetNamespace, that.targetNamespace) && Objects.equals(
			targetCaseType, that.targetCaseType);
	}

	@Override
	public int hashCode() {
		return Objects.hash(formKey, name, description, owner, targetNamespace, targetCaseType);
	}
}
