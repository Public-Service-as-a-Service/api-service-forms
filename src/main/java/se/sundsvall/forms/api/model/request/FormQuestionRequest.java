package se.sundsvall.forms.api.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import se.sundsvall.dept44.common.validators.annotation.ValidUuid;

import java.util.Objects;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@Schema(description = "Request for creating Form Question")
public class FormQuestionRequest {

    @Schema(description = "Id for the form question", examples = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0", requiredMode = REQUIRED)
    @ValidUuid
    private String formVersionId;

    @Schema(description = "Unique name of the question within the form version", examples = "firstSickDay", requiredMode = REQUIRED)
    @NotBlank
    private String name;

    @Schema(description = "Position of the question in the form", examples = "1", requiredMode = REQUIRED)
    @NotNull
    private Integer position;

    @Schema(description =  "Type of the question", examples = "DATE", requiredMode = REQUIRED)
    @NotBlank
    private String type;

    @Schema(description = "Label displayed for the question", examples = "When was your first sick day?", requiredMode = REQUIRED)
    private String label;

    @Schema(description = "Additional help text for the question", examples = "Enter the date of your first sick day")
    private String helpText;

    @Schema(description = "Placeholder displayed in the question input", examples = "YYYY-MM-DD")
    private String placeholder;

    @Schema(description = "Widget used to render the question", examples = "DATE_PICKER")
    private String widget;

    @Schema(description = "Available options fo the question as JSON", examples = "{\"options\":[\"YES\",\"NO\"]}")
    private String options;

    @Schema(description = "Whether the question is required", examples = "true")
    private boolean required;

    @Schema(description = "Id of the question controlling whether this question is shown", examples = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0")
    @ValidUuid
    private String showIfQuestionId;

    @Schema(description = "Expected answer from the controlling question for this question to be shown", examples = "MONTHLY")
    public String showIfValue;

    public static FormQuestionRequest create() {
        return new FormQuestionRequest();
    }

    public String getFormVersionId() {
        return formVersionId;
    }

    public void setFormVersionId(String formVersionId) {
        this.formVersionId = formVersionId;
    }

    public FormQuestionRequest withFormVersionId(String formVersionId) {
        this.formVersionId = formVersionId;
        return this;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public FormQuestionRequest withName(String name) {
        this.name = name;
        return this;
    }

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }

    public FormQuestionRequest withPosition(Integer position) {
        this.position = position;
        return this;
    }


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public FormQuestionRequest withType(String type) {
        this.type = type;
        return this;
    }


    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public FormQuestionRequest withLabel(String label) {
        this.label = label;
        return this;
    }


    public String getHelpText() {
        return helpText;
    }

    public void setHelpText(String helpText) {
        this.helpText = helpText;
    }

    public FormQuestionRequest withHelpText(String helpText) {
        this.helpText = helpText;
        return this;
    }


    public String getPlaceholder() {
        return placeholder;
    }

    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder;
    }

    public FormQuestionRequest withPlaceholder(String placeholder) {
        this.placeholder = placeholder;
        return this;
    }


    public String getWidget() {
        return widget;
    }

    public void setWidget(String widget) {
        this.widget = widget;
    }

    public FormQuestionRequest withWidget(String widget) {
        this.widget = widget;
        return this;
    }


    public String getOptions() {
        return options;
    }

    public void setOptions(String options) {
        this.options = options;
    }

    public FormQuestionRequest withOptions(String options) {
        this.options = options;
        return this;
    }


    public boolean isRequired() {
        return required;
    }

    public void setRequired(boolean required) {
        this.required = required;
    }

    public FormQuestionRequest withRequired(boolean required) {
        this.required = required;
        return this;
    }


    public String getShowIfQuestionId() {
        return showIfQuestionId;
    }

    public void setShowIfQuestionId(String showIfQuestionId) {
        this.showIfQuestionId = showIfQuestionId;
    }

    public FormQuestionRequest withShowIfQuestionId(String showIfQuestionId) {
        this.showIfQuestionId = showIfQuestionId;
        return this;
    }


    public String getShowIfValue() {
        return showIfValue;
    }

    public void setShowIfValue(String showIfValue) {
        this.showIfValue = showIfValue;
    }

    public FormQuestionRequest withShowIfValue(String showIfValue) {
        this.showIfValue = showIfValue;
        return this;
    }

    @Override
    public String toString() {
        return "FormQuestionRequest{" +
                "formVersionId='" + formVersionId + '\'' +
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
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FormQuestionRequest that = (FormQuestionRequest) o;
        return required == that.required &&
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
        return Objects.hash(formVersionId, name, position, type, label,
                helpText, placeholder, widget, options, required,
                showIfQuestionId, showIfValue);
    }

}
