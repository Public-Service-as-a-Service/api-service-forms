package se.sundsvall.forms.api.model;

import java.time.OffsetDateTime;
import java.util.Random;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanEquals;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanHashCode;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static com.google.code.beanmatchers.BeanMatchers.registerValueGenerator;
import static java.time.OffsetDateTime.now;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.AllOf.allOf;
import static se.sundsvall.forms.integration.db.model.enums.FormVersionStatus.PUBLISHED;

/**
 * Tests for FormVersion.
 */
class FormVersionTest {

	@BeforeAll
	static void setup() {
		registerValueGenerator(() -> now().plusDays(new Random().nextInt()), OffsetDateTime.class);
	}

	@Test
	void testBean() {
		assertThat(FormVersion.class, allOf(
			hasValidBeanConstructor(),
			hasValidGettersAndSetters(),
			hasValidBeanHashCode(),
			hasValidBeanEquals()));
	}

	@Test
	void testToString() {
		final var formVersion = FormVersion.create()
			.withId("id")
			.withVersion(1)
			.withStatus(PUBLISHED)
			.withJsonSchema("{}")
			.withUiSchema("{}");

		assertThat(formVersion.toString())
			.contains("FormVersion")
			.contains("id=id")
			.contains("version=1")
			.contains("status=PUBLISHED")
			.contains("jsonSchema={}")
			.contains("uiSchema={}");
	}

	@Test
	void testBuilderMethods() {
		final var id = "7a2d3b4f-2222-4d4d-8b8b-000000000001";
		final var version = 1;
		final var status = PUBLISHED;
		final var jsonSchema = "{\"type\":\"object\"}";
		final var uiSchema = "{\"ui:order\":[]}";
		final var publishedAt = now();

		final var formVersion = FormVersion.create()
			.withId(id)
			.withVersion(version)
			.withStatus(status)
			.withJsonSchema(jsonSchema)
			.withUiSchema(uiSchema)
			.withPublishedAt(publishedAt);

		assertThat(formVersion).isNotNull().hasNoNullFieldsOrProperties();
		assertThat(formVersion.getId()).isEqualTo(id);
		assertThat(formVersion.getVersion()).isEqualTo(version);
		assertThat(formVersion.getStatus()).isEqualTo(status);
		assertThat(formVersion.getJsonSchema()).isEqualTo(jsonSchema);
		assertThat(formVersion.getUiSchema()).isEqualTo(uiSchema);
		assertThat(formVersion.getPublishedAt()).isEqualTo(publishedAt);
	}

	@Test
	void testNoDirtOnCreatedBean() {
		assertThat(FormVersion.create()).hasAllNullFieldsOrProperties();
		assertThat(new FormVersion()).hasAllNullFieldsOrProperties();
	}
}
