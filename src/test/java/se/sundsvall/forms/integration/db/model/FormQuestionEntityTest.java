package se.sundsvall.forms.integration.db.model;

import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanEquals;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanHashCode;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static com.google.code.beanmatchers.BeanMatchers.registerValueGenerator;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.AllOf.allOf;

class FormQuestionEntityTest {

	@BeforeAll
	static void setup() {
		registerValueGenerator(() -> FormVersionEntity.builder().withId(UUID.randomUUID().toString()).build(), FormVersionEntity.class);
		registerValueGenerator(() -> FormQuestionEntity.builder().withId(UUID.randomUUID().toString()).build(), FormQuestionEntity.class);
	}

	@Test
	void testBean() {
		assertThat(FormQuestionEntity.class, allOf(
			hasValidBeanConstructor(),
			hasValidGettersAndSetters(),
			hasValidBeanHashCode(),
			hasValidBeanEquals()));
	}

	@Test
	void testToString() {
		final var formVersion = FormVersionEntity.builder().withId("version-id").build();
		final var showIfQuestion = FormQuestionEntity.builder().withId("question-id").build();

		final var entity = FormQuestionEntity.builder()
			.withId("id")
			.withFormVersion(formVersion)
			.withName("firstSickDay")
			.withShowIfQuestion(showIfQuestion)
			.withShowIfValue("MONTHLY").build();

		assertThat(entity.toString())
			.contains("FormQuestionEntity")
			.contains("id=id")
			.contains("formVersion=version-id")
			.contains("name=firstSickDay")
			.contains("showIfQuestion=question-id")
			.contains("showIfValue=MONTHLY");
	}

	@Test
	void testBuilderMethods() {
		final var id = UUID.randomUUID().toString();
		final var formVersion = FormVersionEntity.builder().withId(UUID.randomUUID().toString()).build();
		final var name = "firstSickDay";
		final var position = 2;
		final var type = "DATE";
		final var label = "First sick day";
		final var helpText = "helpText";
		final var placeholder = "placeholder";
		final var widget = "date";
		final var options = "MONTHLY,HOURLY";
		final var required = true;
		final var showIfQuestion = FormQuestionEntity.builder().withId(UUID.randomUUID().toString()).build();
		final var showIfValue = "MONTHLY";

		final var entity = FormQuestionEntity.builder()
			.withId(id)
			.withFormVersion(formVersion)
			.withName(name)
			.withPosition(position)
			.withType(type)
			.withLabel(label)
			.withHelpText(helpText)
			.withPlaceholder(placeholder)
			.withWidget(widget)
			.withOptions(options)
			.withRequired(required)
			.withShowIfQuestion(showIfQuestion)
			.withShowIfValue(showIfValue).build();

		assertThat(entity).isNotNull().hasNoNullFieldsOrProperties();
		assertThat(entity.getId()).isEqualTo(id);
		assertThat(entity.getFormVersion()).isEqualTo(formVersion);
		assertThat(entity.getName()).isEqualTo(name);
		assertThat(entity.getPosition()).isEqualTo(position);
		assertThat(entity.getType()).isEqualTo(type);
		assertThat(entity.getLabel()).isEqualTo(label);
		assertThat(entity.getHelpText()).isEqualTo(helpText);
		assertThat(entity.getPlaceholder()).isEqualTo(placeholder);
		assertThat(entity.getWidget()).isEqualTo(widget);
		assertThat(entity.getOptions()).isEqualTo(options);
		assertThat(entity.isRequired()).isEqualTo(required);
		assertThat(entity.getShowIfQuestion()).isEqualTo(showIfQuestion);
		assertThat(entity.getShowIfValue()).isEqualTo(showIfValue);
	}

	@Test
	void testNoDirtOnCreatedBean() {
		assertThat(FormQuestionEntity.builder())
			.hasAllNullFieldsOrPropertiesExcept("position", "required");
		assertThat(new FormQuestionEntity())
			.hasAllNullFieldsOrPropertiesExcept("position", "required");
	}

}
