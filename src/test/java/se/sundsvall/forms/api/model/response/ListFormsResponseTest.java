package se.sundsvall.forms.api.model.response;

import java.util.List;
import org.junit.jupiter.api.Test;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanEquals;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanHashCode;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanToString;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.CoreMatchers.allOf;

/**
 * Tests for {@link ListFormsResponse}.
 */
class ListFormsResponseTest {

	private static final List<FormResponse> FORMS = List.of(FormResponse.create().withFormCompKey("id"));

	@Test
	void testBean() {
		org.hamcrest.MatcherAssert.assertThat(ListFormsResponse.class, allOf(
			hasValidBeanConstructor(),
			hasValidGettersAndSetters(),
			hasValidBeanHashCode(),
			hasValidBeanEquals(),
			hasValidBeanToString()));
	}

	@Test
	void builderPattern() {
		final var response = ListFormsResponse.create().withForms(FORMS);

		assertThat(response.getForms()).isEqualTo(FORMS);
		assertThat(response).hasNoNullFieldsOrProperties();
	}

	@Test
	void settersAndGetters() {
		final var response = new ListFormsResponse();
		response.setForms(FORMS);

		assertThat(response.getForms()).isEqualTo(FORMS);
		assertThat(response).hasNoNullFieldsOrProperties();
	}

	@Test
	void noDirtOnCreatedBean() {
		assertThat(ListFormsResponse.create()).hasAllNullFieldsOrProperties();
		assertThat(new ListFormsResponse()).hasAllNullFieldsOrProperties();
	}
}
