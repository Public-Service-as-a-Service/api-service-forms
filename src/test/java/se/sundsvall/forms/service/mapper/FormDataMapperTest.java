package se.sundsvall.forms.service.mapper;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import se.sundsvall.forms.api.model.request.FormDataRequest;
import se.sundsvall.forms.api.model.request.FormDataRequestStatus;
import se.sundsvall.forms.api.model.response.FormDataResponse;
import se.sundsvall.forms.integration.db.model.FormDataEntity;
import se.sundsvall.forms.integration.db.model.FormVersionEntity;
import se.sundsvall.forms.integration.db.model.enums.FormDataStatus;

import static java.time.ZoneOffset.UTC;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatNoException;

public class FormDataMapperTest {
	private static final FormDataMapper FORM_DATA_MAPPER = new FormDataMapper();
	private static final String ID = "b82bd8ac-1507-4d9a-958d-369261eecc15";
	private static final String FORM_VERSION_ID = "1c8f38a6-b492-4037-b7dc-de5bc6c629f0";
	private static final String DATA = "{\"firstSickDay\":\"2026-11-29\"}";
	private static final FormDataStatus ENTITY_STATUS = FormDataStatus.SUBMITTED;
	private static final FormDataRequestStatus REQUEST_STATUS = FormDataRequestStatus.SUBMITTED;
	private static final String SUBMITTED_BY = "joe01doe";
	private static final OffsetDateTime CREATED_AT = OffsetDateTime.of(2026, 12, 1, 10, 0, 0, 0, UTC);
	private static final OffsetDateTime UPDATED_AT = CREATED_AT.plusHours(1);
	private static final OffsetDateTime SUBMITTED_AT = CREATED_AT.plusHours(2);

	@Test
	void toFormDataResponse() {
		final var entity = getValidEntity();

		final var result = FORM_DATA_MAPPER.toFormDataResponse(entity);

		assertThat(result).hasNoNullFieldsOrProperties();
		assertFilledEntity(result);
	}

	@Test
	void toFormDataResponseWhenEntityIsEmpty() {
		final var entity = FormDataEntity.create();

		final var result = FORM_DATA_MAPPER.toFormDataResponse(entity);

		assertThat(result).isNotNull()
			.hasAllNullFieldsOrProperties();
	}

	@Test
	void toFormDataResponseFromNull() {
		assertThat(FORM_DATA_MAPPER.toFormDataResponse(null)).isNull();
	}

	@Test
	void toFormDataResponses() {
		final var entity = getValidEntity();

		final var result = FORM_DATA_MAPPER.toFormDataResponses(List.of(entity));

		assertThat(result).hasSize(1).satisfiesExactly(FormDataMapperTest::assertFilledEntity);
	}

	@Test
	void toFormDataResponsesWhenEntitiesContainNull() {
		final var entity = getValidEntity();

		final var entities = new ArrayList<>(List.of(entity));
		entities.addFirst(null);

		final var result = FORM_DATA_MAPPER.toFormDataResponses(entities);

		assertThat(result).hasSize(1).satisfiesExactly(FormDataMapperTest::assertFilledEntity);
	}

	@Test
	void toFormDataResponsesFromNull() {
		assertThat(FORM_DATA_MAPPER.toFormDataResponses(null)).isEmpty();
	}

	@Test
	void toFormDataEntity() {
		final var formVersion = FormVersionEntity.create().withId(FORM_VERSION_ID);
		final var request = FormDataRequest.create()
			.withFormVersionId(FORM_VERSION_ID)
			.withStatus(REQUEST_STATUS)
			.withData(DATA);

		final var result = FORM_DATA_MAPPER.toFormDataEntity(request, formVersion);

		assertThat(result.getFormVersion()).isSameAs(formVersion);
		assertThat(result.getStatus()).isEqualTo(ENTITY_STATUS);
		assertThat(result.getData()).isEqualTo(DATA);
		// Should never come from the request
		assertThat(result.getId()).isNull();
		assertThat(result.getCreatedAt()).isNull();
		assertThat(result.getUpdatedAt()).isNull();
		assertThat(result.getSubmittedAt()).isNull();
		assertThat(result.getSubmittedBy()).isNull();
	}

	@Test
	void toFormDataEntity_null() {
		assertThat(FORM_DATA_MAPPER.toFormDataEntity(null, FormVersionEntity.create())).isNull();
	}

	@ParameterizedTest
	@EnumSource(FormDataRequestStatus.class)
	void everyRequestStatusExistsInEntityStatus(final FormDataRequestStatus status) {
		assertThatNoException().isThrownBy(() -> FormDataStatus.valueOf(status.name()));
	}

	private static void assertFilledEntity(FormDataResponse response) {
		assertThat(response.getId()).isEqualTo(ID);
		assertThat(response.getFormVersionId()).isEqualTo(FORM_VERSION_ID);
		assertThat(response.getStatus()).isEqualTo(ENTITY_STATUS);
		assertThat(response.getData()).isEqualTo(DATA);
		assertThat(response.getSubmittedBy()).isEqualTo(SUBMITTED_BY);
		assertThat(response.getCreatedAt()).isEqualTo(CREATED_AT);
		assertThat(response.getUpdatedAt()).isEqualTo(UPDATED_AT);
		assertThat(response.getSubmittedAt()).isEqualTo(SUBMITTED_AT);
	}

	private static FormDataEntity getValidEntity() {
		return FormDataEntity.create()
			.withId(ID)
			.withFormVersion(FormVersionEntity.create().withId(FORM_VERSION_ID))
			.withStatus(ENTITY_STATUS)
			.withData(DATA)
			.withSubmittedBy(SUBMITTED_BY)
			.withCreatedAt(CREATED_AT)
			.withUpdatedAt(UPDATED_AT)
			.withSubmittedAt(SUBMITTED_AT);
	}

}
