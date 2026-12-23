package se.sundsvall.forms.service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import se.sundsvall.dept44.problem.Problem;
import se.sundsvall.forms.api.model.response.FormVersionResponse;
import se.sundsvall.forms.integration.db.model.FormEntity;
import se.sundsvall.forms.integration.db.repository.FormRepository;
import se.sundsvall.forms.service.mapper.FormMapper;

import static java.time.ZoneOffset.UTC;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;
import static se.sundsvall.forms.integration.db.model.enums.FormVersionStatus.PUBLISHED;

@ExtendWith(MockitoExtension.class)
class FormServiceTest {

	private static final String MUNICIPALITY_ID = "2281";
	private static final OffsetDateTime FIXED_TIMESTAMP = OffsetDateTime.of(2026, 6, 15, 12, 0, 0, 0, UTC);

	@Mock
	private FormRepository repositoryMock;

	@Mock(answer = Answers.CALLS_REAL_METHODS)
	private FormMapper mapperMock;

	@Mock
	private FormVersionService formVersionServiceMock;

	@InjectMocks
	private FormService service;

	@AfterEach
	void ensureNoUnexpectedMockInteractions() {
		verifyNoMoreInteractions(repositoryMock, mapperMock, formVersionServiceMock);
	}

	@Test
	void getPublishedListForms() {
		final var entities = List.of(FormEntity.create().withId("1"), FormEntity.create().withId("2"));
		when(repositoryMock.findAllByMunicipalityIdAndVersionStatus(MUNICIPALITY_ID, PUBLISHED)).thenReturn(entities);

		final var result = service.getPublishedListForms(MUNICIPALITY_ID);

		assertThat(result.getForms()).hasSize(2);
		verify(repositoryMock).findAllByMunicipalityIdAndVersionStatus(MUNICIPALITY_ID, PUBLISHED);
		verify(mapperMock).toListFormsResponse(entities);
		verify(mapperMock).toFormResponseList(entities);
		verify(mapperMock).toFormResponse(entities.getFirst());
		verify(mapperMock).toFormResponse(entities.getLast());
		verifyNoInteractions(formVersionServiceMock);
	}

	@Test
	void getPublishedListFormsWhenNoneExist() {
		when(repositoryMock.findAllByMunicipalityIdAndVersionStatus(MUNICIPALITY_ID, PUBLISHED)).thenReturn(List.of());

		final var result = service.getPublishedListForms(MUNICIPALITY_ID);

		assertThat(result.getForms()).isEmpty();
		verify(repositoryMock).findAllByMunicipalityIdAndVersionStatus(MUNICIPALITY_ID, PUBLISHED);
		verify(mapperMock).toListFormsResponse(List.of());
		verify(mapperMock).toFormResponseList(List.of());
		verifyNoInteractions(formVersionServiceMock);
	}

	// To be removed. Replaced by getPublishedFormByUqKey.
	@Test
	void getForm() {
		final var formId = UUID.randomUUID().toString();
		final var entity = createFormEntity(formId);
		final var version = FormVersionResponse.create()
			.withId(UUID.randomUUID().toString())
			.withVersion(1)
			.withStatus(PUBLISHED)
			.withJsonSchema("{\"type\":\"object\"}")
			.withUiSchema("{\"ui:order\":[]}");

		when(repositoryMock.findByIdAndMunicipalityId(formId, MUNICIPALITY_ID)).thenReturn(Optional.of(entity));
		when(formVersionServiceMock.getPublishedFormVersion(MUNICIPALITY_ID, formId)).thenReturn(version);

		final var result = service.getPublishedForm(MUNICIPALITY_ID, formId);

		assertThat(result).isNotNull();
		assertThat(result.getId()).isEqualTo("2281_lop_sjukfranvaro");
		assertThat(result.getName()).isEqualTo("Anmälan om sjukfrånvaro");
		assertThat(result.getVersion()).isEqualTo(version);

		verify(repositoryMock).findByIdAndMunicipalityId(formId, MUNICIPALITY_ID);
		verify(formVersionServiceMock).getPublishedFormVersion(MUNICIPALITY_ID, formId);
		verify(mapperMock).toFormWithVersionResponse(entity, version);
	}

	// To be removed. Replaced by getPublishedFormByUqKey_whenFormNotFound_throwsNotFound().
	@Test
	void getFormWhenFormNotFound() {
		final var formId = UUID.randomUUID().toString();

		when(repositoryMock.findByIdAndMunicipalityId(formId, MUNICIPALITY_ID)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.getPublishedForm(MUNICIPALITY_ID, formId))
			.isInstanceOf(Problem.class)
			.hasFieldOrPropertyWithValue("status", NOT_FOUND)
			.hasMessageContaining("Not Found: No form found with id '%s' and municipalityId '%s'".formatted(formId, MUNICIPALITY_ID));

		verify(repositoryMock).findByIdAndMunicipalityId(formId, MUNICIPALITY_ID);
		verifyNoInteractions(mapperMock, formVersionServiceMock);
	}

	// To be removed. Replaced by getPublishedFormByUqKey_whenNoPublishedVersion().
	@Test
	void getFormWhenNoPublishedVersion() {
		final var formId = UUID.randomUUID().toString();
		final var entity = createFormEntity(formId);
		final var problem = Problem.valueOf(NOT_FOUND, "No published version found");

		when(repositoryMock.findByIdAndMunicipalityId(formId, MUNICIPALITY_ID)).thenReturn(Optional.of(entity));
		when(formVersionServiceMock.getPublishedFormVersion(MUNICIPALITY_ID, formId)).thenThrow(problem);

		assertThatThrownBy(() -> service.getPublishedForm(MUNICIPALITY_ID, formId))
			.isSameAs(problem);

		verify(repositoryMock).findByIdAndMunicipalityId(formId, MUNICIPALITY_ID);
		verify(formVersionServiceMock).getPublishedFormVersion(MUNICIPALITY_ID, formId);
		verifyNoInteractions(mapperMock);
	}

	private static FormEntity createFormEntity(final String id) {
		return FormEntity.create()
			.withId(id)
			.withMunicipalityId(MUNICIPALITY_ID)
			.withFormKey("sjukfranvaro")
			.withName("Anmälan om sjukfrånvaro")
			.withDescription("description")
			.withOwner("LoP")
			.withTargetNamespace("LOP")
			.withTargetCaseType("SICK_LEAVE")
			.withCreatedAt(FIXED_TIMESTAMP);
	}

	// Replaces getForm().
	@Test
	void getPublishedFormByUqKey() {
		final var formId = "2281_LoP_sjukfranvaro";
		final var entityId = UUID.randomUUID().toString();
		final var entity = createFormEntity(entityId);
		final var version = FormVersionResponse.create()
			.withId(UUID.randomUUID().toString())
			.withVersion(1)
			.withStatus(PUBLISHED)
			.withJsonSchema("{\"type\":\"object\"}")
			.withUiSchema("{\"ui:order\":[]}");

		when(repositoryMock.findByMunicipalityIdAndOwnerAndFormKey(MUNICIPALITY_ID, "lop", "sjukfranvaro"))
			.thenReturn(Optional.of(entity));
		when(formVersionServiceMock.getPublishedFormVersion(MUNICIPALITY_ID, entityId))
			.thenReturn(version);

		final var result = service.getPublishedFormByUqKey(MUNICIPALITY_ID, formId);

		assertThat(result).isNotNull();
		assertThat(result.getId()).isEqualTo("2281_lop_sjukfranvaro");
		assertThat(result.getName()).isEqualTo("Anmälan om sjukfrånvaro");
		assertThat(result.getVersion()).isEqualTo(version);

		verify(repositoryMock).findByMunicipalityIdAndOwnerAndFormKey(MUNICIPALITY_ID, "lop", "sjukfranvaro");
		verify(formVersionServiceMock).getPublishedFormVersion(MUNICIPALITY_ID, entityId);
		verify(mapperMock).toFormWithVersionResponse(entity, version);
	}

	@Test
	void getPublishedFormByUqKey_invalidCompositeKey_throwsBadRequest() {
		assertThatThrownBy(() -> service.getPublishedFormByUqKey(MUNICIPALITY_ID, "invalid-id"))
			.isInstanceOf(Problem.class)
			.hasFieldOrPropertyWithValue("status", org.springframework.http.HttpStatus.BAD_REQUEST);

		verifyNoInteractions(repositoryMock, mapperMock, formVersionServiceMock);
	}

	@Test
	void getPublishedFormByUqKey_municipalityMismatch_throwsBadRequest() {
		final var formId = "2260_lop_sjukfranvaro";

		assertThatThrownBy(() -> service.getPublishedFormByUqKey(MUNICIPALITY_ID, formId))
			.isInstanceOf(Problem.class)
			.hasFieldOrPropertyWithValue("status", BAD_REQUEST)
			.hasMessageContaining("Provided municipality id '2281' does not match the composite key: '2260'");

		verifyNoInteractions(repositoryMock, mapperMock, formVersionServiceMock);
	}

	// Replaces getFormWhenFormNotFound.
	@Test
	void getPublishedFormByUqKey_whenFormNotFound_throwsNotFound() {
		final var formId = "2281_lop_sjukfranvaro";

		when(repositoryMock.findByMunicipalityIdAndOwnerAndFormKey(MUNICIPALITY_ID, "lop", "sjukfranvaro"))
			.thenReturn(Optional.empty());

		assertThatThrownBy(() -> service.getPublishedFormByUqKey(MUNICIPALITY_ID, formId))
			.isInstanceOf(Problem.class)
			.hasFieldOrPropertyWithValue("status", NOT_FOUND)
			.hasMessageContaining("Form with id '%s' not found".formatted(formId));

		verify(repositoryMock).findByMunicipalityIdAndOwnerAndFormKey(MUNICIPALITY_ID, "lop", "sjukfranvaro");
		verifyNoInteractions(mapperMock, formVersionServiceMock);
	}

	// Replaces getFormWhenNoPublishedVersion.
	@Test
	void getPublishedFormByUqKey_whenNoPublishedVersion() {
		final var formId = "2281_lop_sjukfranvaro";
		final var entityId = UUID.randomUUID().toString();
		final var entity = createFormEntity(entityId);
		final var problem = Problem.valueOf(NOT_FOUND, "No published version found");

		when(repositoryMock.findByMunicipalityIdAndOwnerAndFormKey(MUNICIPALITY_ID, "lop", "sjukfranvaro"))
			.thenReturn(Optional.of(entity));
		when(formVersionServiceMock.getPublishedFormVersion(MUNICIPALITY_ID, entityId))
			.thenThrow(problem);

		assertThatThrownBy(() -> service.getPublishedFormByUqKey(MUNICIPALITY_ID, formId))
			.isSameAs(problem);

		verify(repositoryMock).findByMunicipalityIdAndOwnerAndFormKey(MUNICIPALITY_ID, "lop", "sjukfranvaro");
		verify(formVersionServiceMock).getPublishedFormVersion(MUNICIPALITY_ID, entityId);
		verifyNoInteractions(mapperMock);
	}

}
