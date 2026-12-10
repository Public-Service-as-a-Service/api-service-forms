package se.sundsvall.forms.integration.db.model;

import java.time.OffsetDateTime;
import java.util.Random;
import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.sundsvall.forms.integration.db.model.enums.FormDataStatus;

import static com.google.code.beanmatchers.BeanMatchers.*;
import static java.time.OffsetDateTime.now;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.AllOf.allOf;

public class FormDataEntityTest {
	@BeforeAll
	static void setup() {
		registerValueGenerator(
			() -> now().plusDays(new Random().nextInt()),
			OffsetDateTime.class);
		registerValueGenerator(
			() -> FormVersionEntity.builder().withId(UUID.randomUUID().toString()).build(),
			FormVersionEntity.class);
	}

	@Test
	void testBean() {
		assertThat(
			FormDataEntity.class,
			allOf(
				hasValidBeanConstructor(),
				hasValidGettersAndSetters(),
				hasValidBeanHashCode(),
				hasValidBeanEquals()));
	}

	@Test
	void testToString() {
		final var formVersion = FormVersionEntity.builder().withId("version-id").build();

		final var entity = FormDataEntity.builder()
			.withId("data-id")
			.withFormVersion(formVersion)
			.withStatus(FormDataStatus.DRAFT)
			.withData("{\"name\":\"Test\"}")
			.withSubmittedBy("test-user")
			.withCreatedAt(OffsetDateTime.now())
			.withUpdatedAt(OffsetDateTime.now())
			.withSubmittedAt(OffsetDateTime.now()).build();

		assertThat(entity.toString())
			.contains("FormDataEntity")
			.contains("id=data-id")
			.contains("formVersion=version-id")
			.contains("status=" + FormDataStatus.DRAFT)
			.contains("dataLength=15")
			.contains("submittedBy=test-user")
			.contains("createdAt=" + entity.getCreatedAt())
			.contains("updatedAt=" + entity.getUpdatedAt())
			.contains("submittedAt=" + entity.getSubmittedAt());
	}

	@Test
	void testBuilderMethods() {
		final var id = UUID.randomUUID().toString();
		final var formVersion = FormVersionEntity.builder()
			.withId(UUID.randomUUID().toString()).build();
		final var status = FormDataStatus.DRAFT;
		final var data = "{\"name\":\"Test\"}";
		final var submittedBy = "test-user";
		final var createdAt = OffsetDateTime.now();
		final var updatedAt = OffsetDateTime.now().plusDays(1);
		final var submittedAt = OffsetDateTime.now().plusDays(2);

		final var entity = FormDataEntity.builder()
			.withId(id)
			.withFormVersion(formVersion)
			.withStatus(status)
			.withData(data)
			.withSubmittedBy(submittedBy)
			.withCreatedAt(createdAt)
			.withUpdatedAt(updatedAt)
			.withSubmittedAt(submittedAt).build();

		assertThat(entity)
			.isNotNull()
			.hasNoNullFieldsOrProperties();

		assertThat(entity.getId()).isEqualTo(id);
		assertThat(entity.getFormVersion()).isEqualTo(formVersion);
		assertThat(entity.getStatus()).isEqualTo(status);
		assertThat(entity.getData()).isEqualTo(data);
		assertThat(entity.getSubmittedBy()).isEqualTo(submittedBy);
		assertThat(entity.getCreatedAt()).isEqualTo(createdAt);
		assertThat(entity.getUpdatedAt()).isEqualTo(updatedAt);
		assertThat(entity.getSubmittedAt()).isEqualTo(submittedAt);
	}

	@Test
	void testNoDirtOnCreatedBean() {
		assertThat(FormDataEntity.builder())
			.hasAllNullFieldsOrProperties();

		assertThat(new FormDataEntity())
			.hasAllNullFieldsOrProperties();
	}

	@Test
	void testPrePersist() {
		final var entity = FormDataEntity.builder().build();

		entity.prePersist();

		assertThat(entity.getCreatedAt()).isNotNull();
		assertThat(entity.getCreatedAt().getNano() % 1_000_000)
			.isZero();
	}
}
