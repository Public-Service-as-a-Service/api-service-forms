package se.sundsvall.forms.integration.db.model;

import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanEquals;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanHashCode;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static com.google.code.beanmatchers.BeanMatchers.registerValueGenerator;
import static java.time.OffsetDateTime.now;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.AllOf.allOf;
import static se.sundsvall.forms.integration.db.model.enums.FormVersionStatus.PUBLISHED;

/**
 * Tests for FormVersionEntity.
 */
class FormVersionEntityTest {

	@BeforeAll
	static void setup() {
		registerValueGenerator(() -> FormEntity.builder().withId(UUID.randomUUID().toString()).build(), FormEntity.class);
		registerValueGenerator(() -> now().plusDays(new Random().nextInt()), OffsetDateTime.class);
	}

	@Test
	void testBean() {
		assertThat(FormVersionEntity.class, allOf(
			hasValidBeanConstructor(),
			hasValidGettersAndSetters(),
			hasValidBeanHashCode(),
			hasValidBeanEquals()));
	}

	@Test
	void testToString() {
		final var form = FormEntity.builder().withId("form-id").build();

		final var entity = FormVersionEntity.builder()
			.withId("id")
			.withForm(form)
			.withVersion(1)
			.withStatus(PUBLISHED)
			.withJsonSchema("{}")
				.build();

		assertThat(entity.toString())
			.contains("FormVersionEntity")
			.contains("id=id")
			.contains("formId=form-id")
			.contains("version=1")
			.contains("status=PUBLISHED")
			.contains("jsonSchema={}");
	}

	@Test
	void testBuilderMethods() {
		final var id = UUID.randomUUID().toString();
		final var form = FormEntity.builder().withId(UUID.randomUUID().toString()).build();
		final var version = 1;
		final var status = PUBLISHED;
		final var jsonSchema = "{\"type\":\"object\"}";
		final var uiSchema = "{\"ui:order\":[]}";
		final var createdAt = now();
		final var publishedAt = now().plusHours(1);

		final var entity = FormVersionEntity.builder()
			.withId(id)
			.withForm(form)
			.withVersion(version)
			.withStatus(status)
			.withJsonSchema(jsonSchema)
			.withUiSchema(uiSchema)
			.withCreatedAt(createdAt)
			.withPublishedAt(publishedAt)
				.build();

		assertThat(entity).isNotNull().hasNoNullFieldsOrProperties();
		assertThat(entity.getId()).isEqualTo(id);
		assertThat(entity.getForm()).isEqualTo(form);
		assertThat(entity.getVersion()).isEqualTo(version);
		assertThat(entity.getStatus()).isEqualTo(status);
		assertThat(entity.getJsonSchema()).isEqualTo(jsonSchema);
		assertThat(entity.getUiSchema()).isEqualTo(uiSchema);
		assertThat(entity.getCreatedAt()).isEqualTo(createdAt);
		assertThat(entity.getPublishedAt()).isEqualTo(publishedAt);
	}

	@Test
	void testPrePersist() {
		final var entity = FormVersionEntity.builder().build();

		entity.prePersist();

		assertThat(entity.getCreatedAt()).isCloseTo(now(), within(2, ChronoUnit.SECONDS));
	}

	@Test
	void testNoDirtOnCreatedBean() {
		assertThat(FormVersionEntity.builder()).hasAllNullFieldsOrProperties();
		assertThat(new FormVersionEntity()).hasAllNullFieldsOrProperties();
	}

	@Test
	void testEqualsAndHashCodeComparesFormById() {
		final var formId = UUID.randomUUID().toString();

		final var entity1 = FormVersionEntity.builder()
			.withId("id")
			.withForm(FormEntity.builder().withId(formId).withName("name").build()).build();

		final var entity2 = FormVersionEntity.builder()
			.withId("id")
			.withForm(FormEntity.builder().withId(formId).withName("another name").build()).build();

		assertThat(entity1).isEqualTo(entity2);
		assertThat(entity1).hasSameHashCodeAs(entity2);
	}
}
