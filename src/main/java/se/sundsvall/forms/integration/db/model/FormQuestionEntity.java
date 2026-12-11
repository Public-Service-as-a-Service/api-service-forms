package se.sundsvall.forms.integration.db.model;

import jakarta.persistence.*;
import java.util.Objects;

import lombok.*;
import org.hibernate.Length;
import org.hibernate.annotations.UuidGenerator;

@Entity
@Table(name = "form_question",
	uniqueConstraints = {
		@UniqueConstraint(name = "uq_form_question_form_version_id_name",
			columnNames = {
				"form_version_id", "name"
			})
	})
public class FormQuestionEntity {

	@Id
	@UuidGenerator
	private String id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "form_version_id", nullable = false)
	private FormVersionEntity formVersion;

	@Column(name = "name", nullable = false)
	private String name;

	@Column(name = "position", nullable = false)
	private Integer position;

	@Column(name = "type", nullable = false)
	private String type;

	@Column(name = "label", nullable = false)
	private String label;

	@Column(name = "help_text", length = Length.LONG32)
	private String helpText;

	@Column(name = "placeholder")
	private String placeholder;

	@Column(name = "widget")
	private String widget;

	@Column(name = "options", length = Length.LONG32)
	private String options;

	@Column(name = "required")
	private boolean required;

	/**
	 * The question that controls whether this question is shown.
	 * Null means this question is always shown.
	 * Must belong to the same form version as this question.
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "show_if_question_id")
	private FormQuestionEntity showIfQuestion;

	/**
	 * The answer the controlling question must have for this question to be shown.
	 * Compared as an exact match, for example "MONTHLY".
	 * Used together with {@link #showIfQuestion}: either both are set, or neither.
	 */
	@Column(name = "show_if_value")
	private String showIfValue;

	public static FormQuestionEntity create() {
		return new FormQuestionEntity();
	}

	public String getId() {
		return id;
	}

	public void setId(final String id) {
		this.id = id;
	}

	public FormQuestionEntity withId(final String id) {
		this.id = id;
		return this;
	}

	public FormVersionEntity getFormVersion() {
		return formVersion;
	}

	public void setFormVersion(final FormVersionEntity formVersion) {
		this.formVersion = formVersion;
	}

	public FormQuestionEntity withFormVersion(final FormVersionEntity formVersion) {
		this.formVersion = formVersion;
		return this;
	}

	public String getName() {
		return name;
	}

	public void setName(final String name) {
		this.name = name;
	}

	public FormQuestionEntity withName(final String name) {
		this.name = name;
		return this;
	}

	public Integer getPosition() {
		return position;
	}

	public void setPosition(final Integer position) {
		this.position = position;
	}

	public FormQuestionEntity withPosition(final Integer position) {
		this.position = position;
		return this;
	}

	public String getType() {
		return type;
	}

	public void setType(final String type) {
		this.type = type;
	}

	public FormQuestionEntity withType(final String type) {
		this.type = type;
		return this;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(final String label) {
		this.label = label;
	}

	public FormQuestionEntity withLabel(final String label) {
		this.label = label;
		return this;
	}

	public String getHelpText() {
		return helpText;
	}

	public void setHelpText(final String helpText) {
		this.helpText = helpText;
	}

	public FormQuestionEntity withHelpText(final String helpText) {
		this.helpText = helpText;
		return this;
	}

	public String getPlaceholder() {
		return placeholder;
	}

	public void setPlaceholder(final String placeholder) {
		this.placeholder = placeholder;
	}

	public FormQuestionEntity withPlaceholder(final String placeholder) {
		this.placeholder = placeholder;
		return this;
	}

	public String getWidget() {
		return widget;
	}

	public void setWidget(final String widget) {
		this.widget = widget;
	}

	public FormQuestionEntity withWidget(final String widget) {
		this.widget = widget;
		return this;
	}

	public String getOptions() {
		return options;
	}

	public void setOptions(final String options) {
		this.options = options;
	}

	public FormQuestionEntity withOptions(final String options) {
		this.options = options;
		return this;
	}

	public boolean isRequired() {
		return required;
	}

	public void setRequired(final boolean required) {
		this.required = required;
	}

	public FormQuestionEntity withRequired(final boolean required) {
		this.required = required;
		return this;
	}

	public FormQuestionEntity getShowIfQuestion() {
		return showIfQuestion;
	}

	public void setShowIfQuestion(final FormQuestionEntity showIfQuestion) {
		this.showIfQuestion = showIfQuestion;
	}

	public FormQuestionEntity withShowIfQuestion(final FormQuestionEntity showIfQuestion) {
		this.showIfQuestion = showIfQuestion;
		return this;
	}

	public String getShowIfValue() {
		return showIfValue;
	}

	public void setShowIfValue(final String showIfValue) {
		this.showIfValue = showIfValue;
	}

	public FormQuestionEntity withShowIfValue(final String showIfValue) {
		this.showIfValue = showIfValue;
		return this;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, formVersion != null ? formVersion.getId() : null, name, position, type, label,
			helpText, placeholder, widget, options, required,
			showIfQuestion != null ? showIfQuestion.getId() : null, showIfValue);
	}

	@Override
	public boolean equals(final Object obj) {
		if (this == obj) {
			return true;
		}
		if ((obj == null) || (getClass() != obj.getClass())) {
			return false;
		}
		final var other = (FormQuestionEntity) obj;
		return Objects.equals(id, other.id) &&
			Objects.equals(formVersion != null ? formVersion.getId() : null,
				other.formVersion != null ? other.formVersion.getId() : null) &&
			Objects.equals(name, other.name) &&
			position == other.position &&
			Objects.equals(type, other.type) &&
			Objects.equals(label, other.label) &&
			Objects.equals(helpText, other.helpText) &&
			Objects.equals(placeholder, other.placeholder) &&
			Objects.equals(widget, other.widget) &&
			Objects.equals(options, other.options) &&
			required == other.required &&
			Objects.equals(showIfQuestion != null ? showIfQuestion.getId() : null,
				other.showIfQuestion != null ? other.showIfQuestion.getId() : null) &&
			Objects.equals(showIfValue, other.showIfValue);
	}

	@Override
	public String toString() {
		final var builder = new StringBuilder();
		builder.append("FormQuestionEntity [id=").append(id)
			.append(", formVersion=").append(formVersion != null ? formVersion.getId() : null)
			.append(", name=").append(name)
			.append(", position=").append(position)
			.append(", type=").append(type)
			.append(", label=").append(label)
			.append(", helpText=").append(helpText)
			.append(", placeholder=").append(placeholder)
			.append(", widget=").append(widget)
			.append(", options=").append(options)
			.append(", required=").append(required)
			.append(", showIfQuestion=").append(showIfQuestion != null ? showIfQuestion.getId() : null)
			.append(", showIfValue=").append(showIfValue)
			.append("]");
		return builder.toString();
	}
}
