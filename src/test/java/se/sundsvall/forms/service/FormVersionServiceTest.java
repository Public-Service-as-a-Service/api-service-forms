package se.sundsvall.forms.service;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import se.sundsvall.dept44.problem.Problem;
import se.sundsvall.forms.integration.db.model.FormEntity;
import se.sundsvall.forms.integration.db.model.FormVersionEntity;
import se.sundsvall.forms.integration.db.repository.FormVersionRepository;
import se.sundsvall.forms.service.mapper.FormVersionMapper;

import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;

import static java.time.ZoneOffset.UTC;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.*;
import static org.springframework.http.HttpStatus.NOT_FOUND;
import static se.sundsvall.forms.integration.db.model.enums.FormVersionStatus.PUBLISHED;

@ExtendWith(MockitoExtension.class)
public class FormVersionServiceTest {

    private static final String MUNICIPALITY_ID = "2281";
    private static final OffsetDateTime FIXED_TIMESTAMP = OffsetDateTime.of(2026, 6, 15, 12, 0, 0, 0, UTC);

    @Mock
    private FormVersionRepository repositoryMock;

    @Mock(answer = Answers.CALLS_REAL_METHODS)
    private FormVersionMapper mapperMock;

    @InjectMocks
    private FormVersionService service;

    @AfterEach
    void ensureNoUnexpectedMockInteractions() {
        verifyNoMoreInteractions(repositoryMock, mapperMock);
    }

    @Test
    void getPublishedFormVersion() {
        final var formId = UUID.randomUUID().toString();
        final var versionId = UUID.randomUUID().toString();
        final var jsonSchema = "{\"type\":\"object\"}";
        final var uiSchema = "{\"ui:order\":[]}";

        final var entity = FormVersionEntity.create()
                .withId(versionId)
                .withForm(FormEntity.create().withId(formId).withMunicipalityId(MUNICIPALITY_ID))
                .withVersion(1)
                .withStatus(PUBLISHED)
                .withJsonSchema(jsonSchema)
                .withUiSchema(uiSchema)
                .withCreatedAt(FIXED_TIMESTAMP)
                .withPublishedAt(FIXED_TIMESTAMP);

        when(repositoryMock.findByFormIdAndFormMunicipalityIdAndStatus(formId, MUNICIPALITY_ID, PUBLISHED))
                .thenReturn(Optional.of(entity));

        final var result = service.getPublishedFormVersion(MUNICIPALITY_ID, formId);

        assertThat(result).isNotNull().satisfies(response -> {
            assertThat(response.getId()).isEqualTo(versionId);
            assertThat(response.getVersion()).isEqualTo(1);
            assertThat(response.getStatus()).isEqualTo(PUBLISHED);
            assertThat(response.getJsonSchema()).isEqualTo(jsonSchema);
            assertThat(response.getUiSchema()).isEqualTo(uiSchema);
            assertThat(response.getCreatedAt()).isEqualTo(FIXED_TIMESTAMP);
            assertThat(response.getPublishedAt()).isEqualTo(FIXED_TIMESTAMP);
        });

        verify(repositoryMock).findByFormIdAndFormMunicipalityIdAndStatus(formId, MUNICIPALITY_ID, PUBLISHED);
        verify(mapperMock).toFormVersionResponse(entity);
    }

    @Test
    void getPublishedFormVersion_notFound() {
        final var formId = UUID.randomUUID().toString();

        when(repositoryMock.findByFormIdAndFormMunicipalityIdAndStatus(formId, MUNICIPALITY_ID, PUBLISHED))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getPublishedFormVersion(MUNICIPALITY_ID, formId))
                .isInstanceOf(Problem.class)
                .hasFieldOrPropertyWithValue("status", NOT_FOUND)
                .hasMessageContaining("Not Found: No published version found for form with id '%s' and municipalityId '%s'".formatted(formId, MUNICIPALITY_ID));

        verify(repositoryMock).findByFormIdAndFormMunicipalityIdAndStatus(formId, MUNICIPALITY_ID, PUBLISHED);
        verifyNoInteractions(mapperMock);
    }
}
