package se.sundsvall.forms.integration.db.model;

import java.sql.Blob;
import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanEqualsExcluding;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanHashCodeExcluding;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static com.google.code.beanmatchers.BeanMatchers.registerValueGenerator;
import static java.time.OffsetDateTime.now;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.AllOf.allOf;
import static org.mockito.Mockito.mock;

/**
 * Tests for FormAttachmentEntity.
 */
class FormAttachmentEntityTest {

	@BeforeAll
	static void setup() {
		registerValueGenerator(() -> FormDataEntity.create().withId(UUID.randomUUID().toString()), FormDataEntity.class);
		registerValueGenerator(() -> now().plusDays(new Random().nextInt()), OffsetDateTime.class);
		registerValueGenerator(() -> mock(Blob.class), Blob.class);
	}

	@Test
	void testBean() {
		assertThat(FormAttachmentEntity.class, allOf(
			hasValidBeanConstructor(),
			hasValidGettersAndSetters(),
			hasValidBeanHashCodeExcluding("content"),
			hasValidBeanEqualsExcluding("content")));
	}

	@Test
	void testBuilderMethods() {
		final var id = UUID.randomUUID().toString();
		final var formData = FormDataEntity.create().withId(UUID.randomUUID().toString());
		final var attachmentType = "doctorsCertificate";
		final var fileName = "intyg.pdf";
		final var contentType = "application/pdf";
		final var sizeBytes = 1024L;
		final var content = mock(Blob.class);
		final var createdAt = now();

		final var entity = FormAttachmentEntity.create()
			.withId(id)
			.withFormData(formData)
			.withAttachmentType(attachmentType)
			.withFileName(fileName)
			.withContentType(contentType)
			.withSizeBytes(sizeBytes)
			.withContent(content)
			.withCreatedAt(createdAt);

		assertThat(entity).isNotNull().hasNoNullFieldsOrProperties();
		assertThat(entity.getId()).isEqualTo(id);
		assertThat(entity.getFormData()).isEqualTo(formData);
		assertThat(entity.getAttachmentType()).isEqualTo(attachmentType);
		assertThat(entity.getFileName()).isEqualTo(fileName);
		assertThat(entity.getContentType()).isEqualTo(contentType);
		assertThat(entity.getSizeBytes()).isEqualTo(sizeBytes);
		assertThat(entity.getContent()).isSameAs(content);
		assertThat(entity.getCreatedAt()).isEqualTo(createdAt);
	}

	@Test
	void testToString() {
		final var entity = FormAttachmentEntity.create()
			.withId("id")
			.withFormData(FormDataEntity.create().withId("form-data-id"))
			.withAttachmentType("doctorsCertificate")
			.withFileName("intyg.pdf")
			.withContentType("application/pdf")
			.withSizeBytes(1024L)
			.withContent(mock(Blob.class));

		assertThat(entity.toString())
			.contains("FormAttachmentEntity")
			.contains("id=id")
			.contains("formDataId=form-data-id")
			.contains("attachmentType=doctorsCertificate")
			.contains("fileName=intyg.pdf")
			.contains("contentType=application/pdf")
			.contains("sizeBytes=1024")
			.doesNotContain("content=");
	}

	@Test
	void testEqualsAndHashCodeIgnoresContent() {
		final var entity1 = FormAttachmentEntity.create()
			.withId("id")
			.withContent(mock(Blob.class));

		final var entity2 = FormAttachmentEntity.create()
			.withId("id")
			.withContent(mock(Blob.class));

		assertThat(entity1).isEqualTo(entity2);
		assertThat(entity1).hasSameHashCodeAs(entity2);
	}

	@Test
	void testEqualsAndHashCodeComparesFormDataById() {
		final var formDataId = UUID.randomUUID().toString();

		final var entity1 = FormAttachmentEntity.create()
			.withId("id")
			.withFormData(FormDataEntity.create().withId(formDataId).withData("{}"));

		final var entity2 = FormAttachmentEntity.create()
			.withId("id")
			.withFormData(FormDataEntity.create().withId(formDataId).withData("{\"a\":1}"));

		assertThat(entity1).isEqualTo(entity2);
		assertThat(entity1).hasSameHashCodeAs(entity2);
	}

	@Test
	void testPrePersist() {
		final var entity = FormAttachmentEntity.create();

		entity.prePersist();

		assertThat(entity.getCreatedAt()).isCloseTo(now(), within(2, ChronoUnit.SECONDS));
	}

	@Test
	void testNoDirtOnCreatedBean() {
		assertThat(FormAttachmentEntity.create()).hasAllNullFieldsOrProperties();
		assertThat(new FormAttachmentEntity()).hasAllNullFieldsOrProperties();
	}
}
