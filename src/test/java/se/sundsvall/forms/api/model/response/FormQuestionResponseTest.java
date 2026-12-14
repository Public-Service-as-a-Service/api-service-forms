package se.sundsvall.forms.api.model.response;

import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.Test;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanEquals;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanHashCode;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanToString;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.CoreMatchers.allOf;

public class FormQuestionResponseTest {

	private static final String ID = "2c8f38a6-b492-4037-b7dc-de5bc6c629f0";
	private static final String FORM_VERSION_ID = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0";
	private static final String NAME = "firstSickDay";
	private static final String TYPE = "DATE";
	private static final String LABEL = "When was your first sick day?";
	private static final String SHOW_IF_QUESTION_ID = "3c8f38a6-b492-4037-b7dc-de5bc6c629f0";
	private static final String SHOW_IF_VALUE = "MONTHLY";

	@Test
	void testBean() {
		org.hamcrest.MatcherAssert.assertThat(FormQuestionResponse.class, allOf(
			hasValidBeanConstructor(),
			hasValidGettersAndSetters(),
			hasValidBeanHashCode(),
			hasValidBeanEquals(),
			hasValidBeanToString()));
	}

	@Test
	void builderPattern() {
		final var response = createResponse();

		assertThat(response.getId()).isEqualTo(ID);
		assertThat(response.getFormVersionId()).isEqualTo(FORM_VERSION_ID);
		assertThat(response.getName()).isEqualTo(NAME);
		assertThat(response.getPosition()).isEqualTo(1);
		assertThat(response.getType()).isEqualTo(TYPE);
		assertThat(response.getLabel()).isEqualTo(LABEL);
		assertThat(response.getHelpText()).isEqualTo("Help text");
		assertThat(response.getPlaceholder()).isEqualTo("YYYY-MM-DD");
		assertThat(response.getWidget()).isEqualTo("DATE_PICKER");
		assertThat(response.getOptions()).isEqualTo("{\"options\":[\"YES\",\"NO\"]}");
		assertThat(response.isRequired()).isTrue();
		assertThat(response.getShowIfQuestionId()).isEqualTo(SHOW_IF_QUESTION_ID);
		assertThat(response.getShowIfValue()).isEqualTo(SHOW_IF_VALUE);
		assertThat(response).hasNoNullFieldsOrProperties();
	}

	@Test
	void settersAndGetters() {
		final var response = createFormQuestionResponse_usingSetters();

		assertThat(response.getId()).isEqualTo(ID);
		assertThat(response.getFormVersionId()).isEqualTo(FORM_VERSION_ID);
		assertThat(response.getName()).isEqualTo(NAME);
		assertThat(response.getPosition()).isEqualTo(1);
		assertThat(response.getType()).isEqualTo(TYPE);
		assertThat(response.getLabel()).isEqualTo(LABEL);
		assertThat(response.getHelpText()).isEqualTo("Help text");
		assertThat(response.getPlaceholder()).isEqualTo("YYYY-MM-DD");
		assertThat(response.getWidget()).isEqualTo("DATE_PICKER");
		assertThat(response.getOptions()).isEqualTo("{\"options\":[\"YES\",\"NO\"]}");
		assertThat(response.isRequired()).isTrue();
		assertThat(response.getShowIfQuestionId()).isEqualTo(SHOW_IF_QUESTION_ID);
		assertThat(response.getShowIfValue()).isEqualTo(SHOW_IF_VALUE);
		assertThat(response).hasNoNullFieldsOrProperties();
	}

	private static @NonNull FormQuestionResponse createFormQuestionResponse_usingSetters() {
		final var response = new FormQuestionResponse();
		response.setId(ID);
		response.setFormVersionId(FORM_VERSION_ID);
		response.setName(NAME);
		response.setPosition(1);
		response.setType(TYPE);
		response.setLabel(LABEL);
		response.setHelpText("Help text");
		response.setPlaceholder("YYYY-MM-DD");
		response.setWidget("DATE_PICKER");
		response.setOptions("{\"options\":[\"YES\",\"NO\"]}");
		response.setRequired(true);
		response.setShowIfQuestionId(SHOW_IF_QUESTION_ID);
		response.setShowIfValue(SHOW_IF_VALUE);
		return response;
	}

	@Test
	void noDirtOnCreatedBean() {
		assertThat(FormQuestionResponse.create()).hasAllNullFieldsOrPropertiesExcept("required");
		assertThat(new FormQuestionResponse()).hasAllNullFieldsOrPropertiesExcept("required");
	}

	private FormQuestionResponse createResponse() {
		return FormQuestionResponse.create()
			.withId(ID)
			.withFormVersionId(FORM_VERSION_ID)
			.withName(NAME)
			.withPosition(1)
			.withType(TYPE)
			.withLabel(LABEL)
			.withHelpText("Help text")
			.withPlaceholder("YYYY-MM-DD")
			.withWidget("DATE_PICKER")
			.withOptions("{\"options\":[\"YES\",\"NO\"]}")
			.withRequired(true)
			.withShowIfQuestionId(SHOW_IF_QUESTION_ID)
			.withShowIfValue(SHOW_IF_VALUE);
	}
}
