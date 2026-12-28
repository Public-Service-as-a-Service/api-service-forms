package se.sundsvall.forms.service.mapper;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import se.sundsvall.forms.api.model.request.FormRequest;
import se.sundsvall.forms.api.model.response.FormVersionResponse;
import se.sundsvall.forms.integration.db.model.FormEntity;
import se.sundsvall.forms.integration.db.model.enums.FormTargetRole;

import static java.time.ZoneOffset.UTC;
import static org.assertj.core.api.Assertions.assertThat;

class FormMapperTest {

	private static final FormMapper FORM_MAPPER = new FormMapper();
	private static final OffsetDateTime FIXED_CREATED = OffsetDateTime.of(2026, 12, 1, 10, 0, 0, 0, UTC);

	@Test
	void toFormResponse() {

		final var formEntity = createFormEntity("sjukfranvaro");

		final var result = FORM_MAPPER.toFormResponse(formEntity);

		assertThat(result).isNotNull();
		assertThat(result.getFormCompKey()).isEqualTo("2281_lop_sjukfranvaro");
		assertThat(result.getFormKey()).isEqualTo("sjukfranvaro");
		assertThat(result.getName()).isEqualTo("Anmälan om sjukfrånvaro");
		assertThat(result.getDescription()).isEqualTo("description");
		assertThat(result.getOwner()).isEqualTo("LoP");
		assertThat(result.getTargetRole()).isEqualTo(FormTargetRole.MANAGER.name());
		assertThat(result.getTargetNamespace()).isEqualTo("LOP");
		assertThat(result.getTargetCaseType()).isEqualTo("SICK_LEAVE");
		assertThat(result.getCreatedAt()).isEqualTo(FIXED_CREATED);
	}

	@Test
	void toFormResponseIdIsLowercase() {

		final var formEntity = createFormEntity("SjukFranvaro");

		final var result = FORM_MAPPER.toFormResponse(formEntity);

		assertThat(result.getFormCompKey()).isEqualTo("2281_lop_sjukfranvaro");
	}

	@ParameterizedTest
	@MethodSource("formEntitiesWithMissingIdPart")
	void toFormResponseIdIsNullWhenPartIsMissing(final FormEntity formEntity) {

		final var result = FORM_MAPPER.toFormResponse(formEntity);

		assertThat(result).isNotNull();
		assertThat(result.getFormCompKey()).isNull();
	}

	@Test
	void toFormResponseWhenNull() {
		assertThat(FORM_MAPPER.toFormResponse(null)).isNull();
	}

	@Test
	void toFormResponseList() {

		final var formEntities = List.of(createFormEntity("sjukfranvaro"), createFormEntity("semester"));

		final var result = FORM_MAPPER.toFormResponseList(formEntities);

		assertThat(result).hasSize(2);
		assertThat(result.getFirst().getFormCompKey()).isEqualTo("2281_lop_sjukfranvaro");
		assertThat(result.getLast().getFormCompKey()).isEqualTo("2281_lop_semester");
	}

	@Test
	void toFormResponseListWhenNullOrEmpty() {
		assertThat(FORM_MAPPER.toFormResponseList(null)).isEmpty();
		assertThat(FORM_MAPPER.toFormResponseList(List.of())).isEmpty();
	}

	@Test
	void toFormResponseListFiltersNullElements() {

		final var formEntities = new ArrayList<FormEntity>();
		formEntities.add(createFormEntity("sjukfranvaro"));
		formEntities.add(null);

		final var result = FORM_MAPPER.toFormResponseList(formEntities);

		assertThat(result).hasSize(1);
	}

	@Test
	void toFormEntity() {
		final var request = FormRequest.create()
			.withFormKey("sjukfranvaro")
			.withName("Anmälan om sjukfrånvaro")
			.withDescription("description")
			.withOwner("LoP")
			.withTargetRole(FormTargetRole.MANAGER.name())
			.withTargetNamespace("LOP")
			.withTargetCaseType("SICK_LEAVE");

		final var result = FORM_MAPPER.toFormEntity(request, "2281");

		assertThat(result).isNotNull();
		assertThat(result.getId()).isNull();
		assertThat(result.getMunicipalityId()).isEqualTo("2281");
		assertThat(result.getFormKey()).isEqualTo("sjukfranvaro");
		assertThat(result.getName()).isEqualTo("Anmälan om sjukfrånvaro");
		assertThat(result.getDescription()).isEqualTo("description");
		assertThat(result.getOwner()).isEqualTo("LoP");
		assertThat(result.getTargetRole()).isEqualTo(FormTargetRole.MANAGER);
		assertThat(result.getTargetNamespace()).isEqualTo("LOP");
		assertThat(result.getTargetCaseType()).isEqualTo("SICK_LEAVE");
		assertThat(result.getCreatedAt()).isNull();
	}

	@Test
	void toFormWithVersionResponse() {
		final var formEntity = createFormEntity("sjukfranvaro");
		final var version = FormVersionResponse.create().withId("versionId");

		final var result = FORM_MAPPER.toFormWithVersionResponse(formEntity, version);

		assertThat(result).isNotNull();
		assertThat(result.getFormCompKey()).isEqualTo("2281_lop_sjukfranvaro");
		assertThat(result.getFormKey()).isEqualTo("sjukfranvaro");
		assertThat(result.getName()).isEqualTo("Anmälan om sjukfrånvaro");
		assertThat(result.getDescription()).isEqualTo("description");
		assertThat(result.getOwner()).isEqualTo("LoP");
		assertThat(result.getTargetRole()).isEqualTo(FormTargetRole.MANAGER.name());
		assertThat(result.getTargetNamespace()).isEqualTo("LOP");
		assertThat(result.getTargetCaseType()).isEqualTo("SICK_LEAVE");
		assertThat(result.getCreatedAt()).isEqualTo(FIXED_CREATED);
		assertThat(result.getVersion()).isEqualTo(version);
	}

	@ParameterizedTest
	@MethodSource("formEntitiesWithMissingIdPart")
	void toFormWithVersionResponseIdIsNullWhenPartIsMissing(final FormEntity formEntity) {

		final var result = FORM_MAPPER.toFormWithVersionResponse(formEntity, FormVersionResponse.create());

		assertThat(result).isNotNull();
		assertThat(result.getFormCompKey()).isNull();
	}

	@Test
	void toFormWithVersionResponseWhenNull() {
		assertThat(FORM_MAPPER.toFormWithVersionResponse(null, FormVersionResponse.create())).isNull();
	}

	@Test
	void toFormEntityWhenNull() {
		assertThat(FORM_MAPPER.toFormEntity(null, "2281")).isNull();
	}

	@ParameterizedTest
	@EnumSource(FormTargetRole.class)
	void toFormEntityMapsTargetRole(final FormTargetRole targetRole) {
		final var request = FormRequest.create().withTargetRole(targetRole.name());

		final var result = FORM_MAPPER.toFormEntity(request, "2281");

		assertThat(result.getTargetRole()).isEqualTo(targetRole);
	}

	@Test
	void toFormEntityWhenTargetRoleIsNull() {
		final var request = FormRequest.create().withTargetRole(null);

		final var result = FORM_MAPPER.toFormEntity(request, "2281");

		assertThat(result.getTargetRole()).isNull();
	}

	@ParameterizedTest
	@EnumSource(FormTargetRole.class)
	void toFormResponseMapsTargetRole(final FormTargetRole targetRole) {
		final var formEntity = FormEntity.create().withTargetRole(targetRole);

		final var result = FORM_MAPPER.toFormResponse(formEntity);

		assertThat(result.getTargetRole()).isEqualTo(targetRole.toString());
	}

	@Test
	void toFormResponseWhenTargetRoleIsNull() {
		final var formEntity = FormEntity.create().withTargetRole(null);

		final var result = FORM_MAPPER.toFormResponse(formEntity);

		assertThat(result.getTargetRole()).isNull();
	}

	@Test
	void toListFormsResponse() {
		final var result = FORM_MAPPER.toListFormsResponse(List.of(createFormEntity("sjukfranvaro")));

		assertThat(result.getForms()).hasSize(1).first().satisfies(form -> {
			assertThat(form.getFormCompKey()).isEqualTo("2281_lop_sjukfranvaro");
			assertThat(form.getName()).isEqualTo("Anmälan om sjukfrånvaro");
		});
	}

	@Test
	void toListFormsResponseWhenNull() {
		assertThat(FORM_MAPPER.toListFormsResponse(null).getForms()).isEmpty();
	}

	private static Stream<FormEntity> formEntitiesWithMissingIdPart() {
		return Stream.of(
			createFormEntity("sjukfranvaro").withMunicipalityId(null),
			createFormEntity("sjukfranvaro").withOwner(null),
			createFormEntity("sjukfranvaro").withFormKey(null));
	}

	private static FormEntity createFormEntity(final String formKey) {
		return FormEntity.create()
			.withId("id")
			.withMunicipalityId("2281")
			.withFormKey(formKey)
			.withName("Anmälan om sjukfrånvaro")
			.withDescription("description")
			.withOwner("LoP")
			.withTargetRole(FormTargetRole.MANAGER)
			.withTargetNamespace("LOP")
			.withTargetCaseType("SICK_LEAVE")
			.withCreatedAt(FIXED_CREATED);
	}
}
