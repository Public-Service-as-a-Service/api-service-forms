package se.sundsvall.forms.integration.db.model;

import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;

@Entity
@Table(name = "FORM_QUESTION")
public class FormQuestionEntity {

	@Id
	@UuidGenerator
	private String id;

	@Column(nullable = false)
	private String name;

	@Column(nullable = false)
	private int position;

	@Column(nullable = false)
	private String type;

	@Column(nullable = false)
	private String label;

	@Column(name = "help_text")
	private String helpText;

	private String placeholder;

	private String widget;

	private String options;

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

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public FormQuestionEntity withName(final String name) {
		this.name = name;
		return this;
	}

	public int getPosition() {
		return position;
	}

	public void setPosition(int position) {
		this.position = position;
	}

	public FormQuestionEntity withPosition(final int position) {
		this.position = position;
		return this;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public FormQuestionEntity withType(final String type) {
		this.type = type;
		return this;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public FormQuestionEntity withLabel(final String label) {
		this.label = label;
		return this;
	}

	public String getHelpText() {
		return helpText;
	}

	public void setHelpText(String helpText) {
		this.helpText = helpText;
	}

	public FormQuestionEntity withHelpText(final String helpText) {
		this.helpText = helpText;
		return this;
	}

	public String getPlaceholder() {
		return placeholder;
	}

	public void setPlaceholder(String placeholder) {
		this.placeholder = placeholder;
	}

	public FormQuestionEntity withPlaceholder(final String placeholder) {
		this.placeholder = placeholder;
		return this;
	}

	public String getWidget() {
		return widget;
	}

	public void setWidget(String widget) {
		this.widget = widget;
	}

	public FormQuestionEntity withWidget(final String widget) {
		this.widget = widget;
		return this;
	}

	public String getOptions() {
		return options;
	}

	public void setOptions(String options) {
		this.options = options;
	}

	public FormQuestionEntity withOptions(final String options) {
		this.options = options;
		return this;
	}

	public boolean isRequired() {
		return required;
	}

	public void setRequired(boolean required) {
		this.required = required;
	}

	public FormQuestionEntity withRequired(final boolean required) {
		this.required = required;
		return this;
	}

	public FormQuestionEntity getShowIfQuestion() {
		return showIfQuestion;
	}

	public void setShowIfQuestion(FormQuestionEntity showIfQuestion) {
		this.showIfQuestion = showIfQuestion;
	}

	public FormQuestionEntity withShowIfQuestion(final FormQuestionEntity showIfQuestion) {
		this.showIfQuestion = showIfQuestion;
		return this;
	}

	public String getShowIfValue() {
		return showIfValue;
	}

	public void setShowIfValue(String showIfValue) {
		this.showIfValue = showIfValue;
	}

	public FormQuestionEntity withShowIfValue(final String showIfValue) {
		this.showIfValue = showIfValue;
		return this;
	}
}
