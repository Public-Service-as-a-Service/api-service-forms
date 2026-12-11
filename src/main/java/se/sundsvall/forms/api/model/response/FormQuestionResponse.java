package se.sundsvall.forms.api.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.util.Objects;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@Schema(description = "Response containing form question information")
public class FormQuestionResponse {

	@Schema(description = "Id of the form question",
		examples = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0")
	private String id;

	@Schema(description = "Id for the form version the question belongs to", examples = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0", requiredMode = REQUIRED)
	private String formVersionId;

	@Schema(description = "Unique name of the question within the form version", examples = "firstSickDay", requiredMode = REQUIRED)
	private String name;

	@Schema(description = "Position of the question in the form", examples = "1", requiredMode = REQUIRED)
	private Integer position;

	@Schema(description = "Type of the question", examples = "DATE", requiredMode = REQUIRED)
	@NotBlank
	private String type;

	@Schema(description = "Label displayed for the question",
		examples = "When was your first sick day?",
		requiredMode = REQUIRED)
	private String label;

	@Schema(description = "Additional help text for the question", examples = "Enter the date of your first sick day")
	private String helpText;

	@Schema(description = "Placeholder displayed in the question input", examples = "YYYY-MM-DD")
	private String placeholder;

	@Schema(description = "Widget used to render the question", examples = "DATE_PICKER")
	private String widget;

	@Schema(description = "Available options for the question as JSON", examples = "{\"options\":[\"YES\",\"NO\"]}")
	private String options;

	@Schema(description = "Whether the question is required", examples = "true")
	private boolean required;

	@Schema(description = "Id of the question controlling whether this question is shown", examples = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0")
	private String showIfQuestionId;

	@Schema(description = "Expected answer from the controlling question for this question to be shown", examples = "MONTHLY")
	private String showIfValue;

	public static FormQuestionResponse create() {
		return new FormQuestionResponse();
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public FormQuestionResponse withId(String id) {
		this.id = id;
		return this;
	}

	public String getFormVersionId() {
		return formVersionId;
	}

	public void setFormVersionId(String formVersionId) {
		this.formVersionId = formVersionId;
	}

	public FormQuestionResponse withFormVersionId(String formVersionId) {
		this.formVersionId = formVersionId;
		return this;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public FormQuestionResponse withName(String name) {
		this.name = name;
		return this;
	}

	public Integer getPosition() {
		return position;
	}

	public void setPosition(Integer position) {
		this.position = position;
	}

	public FormQuestionResponse withPosition(Integer position) {
		this.position = position;
		return this;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public FormQuestionResponse withType(String type) {
		this.type = type;
		return this;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public FormQuestionResponse withLabel(String label) {
		this.label = label;
		return this;
	}

	public String getHelpText() {
		return helpText;
	}

	public void setHelpText(String helpText) {
		this.helpText = helpText;
	}

	public FormQuestionResponse withHelpText(String helpText) {
		this.helpText = helpText;
		return this;
	}

	public String getPlaceholder() {
		return placeholder;
	}

	public void setPlaceholder(String placeholder) {
		this.placeholder = placeholder;
	}

	public FormQuestionResponse withPlaceholder(String placeholder) {
		this.placeholder = placeholder;
		return this;
	}

	public String getWidget() {
		return widget;
	}

	public void setWidget(String widget) {
		this.widget = widget;
	}

	public FormQuestionResponse withWidget(String widget) {
		this.widget = widget;
		return this;
	}

	public String getOptions() {
		return options;
	}

	public void setOptions(String options) {
		this.options = options;
	}

	public FormQuestionResponse withOptions(String options) {
		this.options = options;
		return this;
	}

	public boolean isRequired() {
		return required;
	}

	public void setRequired(boolean required) {
		this.required = required;
	}

	public FormQuestionResponse withRequired(boolean required) {
		this.required = required;
		return this;
	}

	public String getShowIfQuestionId() {
		return showIfQuestionId;
	}

	public void setShowIfQuestionId(String showIfQuestionId) {
		this.showIfQuestionId = showIfQuestionId;
	}

	public FormQuestionResponse withShowIfQuestionId(String showIfQuestionId) {
		this.showIfQuestionId = showIfQuestionId;
		return this;
	}

	public String getShowIfValue() {
		return showIfValue;
	}

	public void setShowIfValue(String showIfValue) {
		this.showIfValue = showIfValue;
	}

	public FormQuestionResponse withShowIfValue(String showIfValue) {
		this.showIfValue = showIfValue;
		return this;
	}

	@Override
	public String toString() {
		return "FormQuestionResponse{" +
			"id='" + id + '\'' +
			", formVersionId='" + formVersionId + '\'' +
			", name='" + name + '\'' +
			", position=" + position +
			", type='" + type + '\'' +
			", label='" + label + '\'' +
			", helpText='" + helpText + '\'' +
			", placeholder='" + placeholder + '\'' +
			", widget='" + widget + '\'' +
			", options='" + options + '\'' +
			", required=" + required +
			", showIfQuestionId='" + showIfQuestionId + '\'' +
			", showIfValue='" + showIfValue + '\'' +
			'}';
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		FormQuestionResponse that = (FormQuestionResponse) o;
		return required == that.required &&
			Objects.equals(id, that.id) &&
			Objects.equals(formVersionId, that.formVersionId) &&
			Objects.equals(name, that.name) &&
			Objects.equals(position, that.position) &&
			Objects.equals(type, that.type) &&
			Objects.equals(label, that.label) &&
			Objects.equals(helpText, that.helpText) &&
			Objects.equals(placeholder, that.placeholder) &&
			Objects.equals(widget, that.widget) &&
			Objects.equals(options, that.options) &&
			Objects.equals(showIfQuestionId, that.showIfQuestionId) &&
			Objects.equals(showIfValue, that.showIfValue);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, formVersionId, name, position, type, label,
			helpText, placeholder, widget, options, required,
			showIfQuestionId, showIfValue);
	}

}
