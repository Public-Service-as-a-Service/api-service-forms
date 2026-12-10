package se.sundsvall.forms.integration.db.model;

import java.time.OffsetDateTime;
import java.util.Random;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanEquals;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanHashCode;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanToString;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static com.google.code.beanmatchers.BeanMatchers.registerValueGenerator;
import static java.time.OffsetDateTime.now;
import static java.time.temporal.ChronoUnit.SECONDS;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.AllOf.allOf;

class FormEntityTest {

	@BeforeAll
	static void setup() {
		registerValueGenerator(() -> now().plusDays(new Random().nextInt()), OffsetDateTime.class);
	}

	@Test
	void testBean() {
		assertThat(FormEntity.class, allOf(
			hasValidBeanConstructor(),
			hasValidGettersAndSetters(),
			hasValidBeanHashCode(),
			hasValidBeanEquals(),
			hasValidBeanToString()));
	}

	@Test
	void testBuilderMethods() {

		final var createdAt = now().minusDays(1);
		final var description = "description";
		final var formKey = "formKey";
		final var id = "id";
		final var municipalityId = "municipalityId";
		final var name = "name";
		final var owner = "owner";
		final var targetCaseType = "targetCaseType";
		final var targetNamespace = "targetNamespace";

		final var bean = FormEntity.builder()
			.withCreatedAt(createdAt)
			.withDescription(description)
			.withFormKey(formKey)
			.withId(id)
			.withMunicipalityId(municipalityId)
			.withName(name)
			.withOwner(owner)
			.withTargetCaseType(targetCaseType)
			.withTargetNamespace(targetNamespace).build();

		assertThat(bean).isNotNull().hasNoNullFieldsOrProperties();
		assertThat(bean.getCreatedAt()).isEqualTo(createdAt);
		assertThat(bean.getDescription()).isEqualTo(description);
		assertThat(bean.getFormKey()).isEqualTo(formKey);
		assertThat(bean.getId()).isEqualTo(id);
		assertThat(bean.getMunicipalityId()).isEqualTo(municipalityId);
		assertThat(bean.getName()).isEqualTo(name);
		assertThat(bean.getOwner()).isEqualTo(owner);
		assertThat(bean.getTargetCaseType()).isEqualTo(targetCaseType);
		assertThat(bean.getTargetNamespace()).isEqualTo(targetNamespace);
	}

	@Test
	void testNoDirtOnCreatedBean() {
		assertThat(FormEntity.builder()).hasAllNullFieldsOrProperties();
		assertThat(new FormEntity()).hasAllNullFieldsOrProperties();
	}

	@Test
	void testPrePersist() {
		final var bean = FormEntity.builder().build();

		bean.prePersist();

		assertThat(bean.getCreatedAt()).isCloseTo(now(), within(2, SECONDS));
	}
}
