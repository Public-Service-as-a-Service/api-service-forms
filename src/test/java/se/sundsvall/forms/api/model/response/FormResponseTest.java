package se.sundsvall.forms.api.model.response;

import java.time.OffsetDateTime;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class FormResponseTest {

	@Test
	void testBuilderMethods() {

		final var createdAt = OffsetDateTime.now();
		final var description = "description";
		final var formKey = "formKey";
		final var id = "id";
		final var name = "name";
		final var owner = "owner";
		final var targetCaseType = "targetCaseType";
		final var targetNamespace = "targetNamespace";

		final var bean = FormResponse.builder()
			.withCreatedAt(createdAt)
			.withDescription(description)
			.withFormKey(formKey)
			.withId(id)
			.withName(name)
			.withOwner(owner)
			.withTargetCaseType(targetCaseType)
			.withTargetNamespace(targetNamespace)
			.build();

		assertThat(bean).isNotNull().hasNoNullFieldsOrProperties();
		assertThat(bean.createdAt()).isEqualTo(createdAt);
		assertThat(bean.description()).isEqualTo(description);
		assertThat(bean.formKey()).isEqualTo(formKey);
		assertThat(bean.id()).isEqualTo(id);
		assertThat(bean.name()).isEqualTo(name);
		assertThat(bean.owner()).isEqualTo(owner);
		assertThat(bean.targetCaseType()).isEqualTo(targetCaseType);
		assertThat(bean.targetNamespace()).isEqualTo(targetNamespace);
	}

	@Test
	void testWithMethods() {

		final var bean = FormResponse.builder()
			.withId("id")
			.withName("name")
			.build();

		final var changed = bean.withName("new name");

		assertThat(changed.name()).isEqualTo("new name");
		assertThat(changed.id()).isEqualTo("id");
		assertThat(bean.name()).isEqualTo("name");
	}

	@Test
	void testNoDirtOnEmptyBean() {
		assertThat(FormResponse.builder().build()).hasAllNullFieldsOrProperties();
	}
}
