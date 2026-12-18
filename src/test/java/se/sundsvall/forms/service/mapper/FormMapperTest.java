package se.sundsvall.forms.service.mapper;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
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

		final var formEntity = createFormEntity("id");

		final var result = FORM_MAPPER.toFormResponse(formEntity);

		assertThat(result).isNotNull();
		assertThat(result.getId()).isEqualTo("id");
		assertThat(result.getFormKey()).isEqualTo("sjukfranvaro");
		assertThat(result.getName()).isEqualTo("Anmälan om sjukfrånvaro");
		assertThat(result.getDescription()).isEqualTo("description");
		assertThat(result.getOwner()).isEqualTo("Lön och pension");
		assertThat(result.getTargetRole()).isEqualTo(FormTargetRole.MANAGER.name());
		assertThat(result.getTargetNamespace()).isEqualTo("LOP");
		assertThat(result.getTargetCaseType()).isEqualTo("SICK_LEAVE");
		assertThat(result.getCreatedAt()).isEqualTo(FIXED_CREATED);
	}

	@Test
	void toFormResponseWhenNull() {
		assertThat(FORM_MAPPER.toFormResponse(null)).isNull();
	}

	@Test
	void toFormResponseList() {

		final var formEntities = List.of(createFormEntity("id1"), createFormEntity("id2"));

		final var result = FORM_MAPPER.toFormResponseList(formEntities);

		assertThat(result).hasSize(2);
		assertThat(result.getFirst().getId()).isEqualTo("id1");
		assertThat(result.getLast().getId()).isEqualTo("id2");
	}

	@Test
	void toFormResponseListWhenNullOrEmpty() {
		assertThat(FORM_MAPPER.toFormResponseList(null)).isEmpty();
		assertThat(FORM_MAPPER.toFormResponseList(List.of())).isEmpty();
	}

	@Test
	void toFormResponseListFiltersNullElements() {

		final var formEntities = new ArrayList<FormEntity>();
		formEntities.add(createFormEntity("id"));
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
			.withOwner("Lön och pension")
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
		assertThat(result.getOwner()).isEqualTo("Lön och pension");
		assertThat(result.getTargetRole()).isEqualTo(FormTargetRole.MANAGER);
		assertThat(result.getTargetNamespace()).isEqualTo("LOP");
		assertThat(result.getTargetCaseType()).isEqualTo("SICK_LEAVE");
		assertThat(result.getCreatedAt()).isNull();
	}

	@Test
	void toFormWithVersionResponse() {
		final var formEntity = createFormEntity("id");
		final var version = FormVersionResponse.create().withId("versionId");

		final var result = FORM_MAPPER.toFormWithVersionResponse(formEntity, version);

		assertThat(result).isNotNull();
		assertThat(result.getId()).isEqualTo("id");
		assertThat(result.getFormKey()).isEqualTo("sjukfranvaro");
		assertThat(result.getName()).isEqualTo("Anmälan om sjukfrånvaro");
		assertThat(result.getDescription()).isEqualTo("description");
		assertThat(result.getOwner()).isEqualTo("Lön och pension");
		assertThat(result.getTargetRole()).isEqualTo(FormTargetRole.MANAGER.name());
		assertThat(result.getTargetNamespace()).isEqualTo("LOP");
		assertThat(result.getTargetCaseType()).isEqualTo("SICK_LEAVE");
		assertThat(result.getCreatedAt()).isEqualTo(FIXED_CREATED);
		assertThat(result.getVersion()).isEqualTo(version);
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

	private static FormEntity createFormEntity(final String id) {
		return FormEntity.create()
			.withId(id)
			.withMunicipalityId("2281")
			.withFormKey("sjukfranvaro")
			.withName("Anmälan om sjukfrånvaro")
			.withDescription("description")
			.withOwner("Lön och pension")
			.withTargetRole(FormTargetRole.MANAGER)
			.withTargetNamespace("LOP")
			.withTargetCaseType("SICK_LEAVE")
			.withCreatedAt(FIXED_CREATED);
	}

	@Test
	void toListFormsResponse() {
		final var entity = FormEntity.create().withId("id").withName("Anmälan om sjukfrånvaro");

		final var result = FORM_MAPPER.toListFormsResponse(List.of(entity));

		assertThat(result.getForms()).hasSize(1).first().satisfies(form -> {
			assertThat(form.getId()).isEqualTo("id");
			assertThat(form.getName()).isEqualTo("Anmälan om sjukfrånvaro");
		});
	}

	@Test
	void toListFormsResponseWhenNull() {
		assertThat(FORM_MAPPER.toListFormsResponse(null).getForms()).isEmpty();
	}
}
