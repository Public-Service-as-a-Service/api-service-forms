package se.sundsvall.forms.integration.service.mapper;

import java.util.Collections;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import se.sundsvall.forms.api.model.request.FormQuestionRequest;
import se.sundsvall.forms.api.model.response.FormQuestionResponse;
import se.sundsvall.forms.integration.db.model.FormQuestionEntity;
import se.sundsvall.forms.integration.db.model.FormVersionEntity;
import se.sundsvall.forms.service.mapper.FormQuestionMapper;

import static org.assertj.core.api.Assertions.assertThat;

public class FormQuestionMapperTest {

	private final FormQuestionMapper mapper = new FormQuestionMapper();

	@Test
	void toFormQuestionResponse() {
		final var id = UUID.randomUUID().toString();
		final var formVersionId = UUID.randomUUID().toString();
		final var showIfQuestionId = UUID.randomUUID().toString();

		final var formVersion = FormVersionEntity.create().withId(formVersionId);
		final var showIfQuestion = FormQuestionEntity.create().withId(showIfQuestionId);

		final var entity = FormQuestionEntity.create()
			.withId(id)
			.withFormVersion(formVersion)
			.withName("firstSickDay")
			.withPosition(1)
			.withType("DATE")
			.withLabel("When was your first sick day?")
			.withHelpText("Enter the date of your first sick day")
			.withPlaceholder("YYYY-MM-DD")
			.withWidget("DATE_PICKER")
			.withOptions("{\"options\":[\"YES\",\"NO\"]}")
			.withRequired(true)
			.withShowIfQuestion(showIfQuestion)
			.withShowIfValue("MONTHLY");

		final var result = mapper.toFormQuestionResponse(entity);

		assertThat(result).isNotNull();
		assertThat(result.getId()).isEqualTo(id);
		assertThat(result.getFormVersionId()).isEqualTo(formVersionId);
		assertThat(result.getName()).isEqualTo("firstSickDay");
		assertThat(result.getPosition()).isEqualTo(1);
		assertThat(result.getType()).isEqualTo("DATE");
		assertThat(result.getLabel()).isEqualTo("When was your first sick day?");
		assertThat(result.getHelpText()).isEqualTo("Enter the date of your first sick day");
		assertThat(result.getPlaceholder()).isEqualTo("YYYY-MM-DD");
		assertThat(result.getWidget()).isEqualTo("DATE_PICKER");
		assertThat(result.getOptions()).isEqualTo("{\"options\":[\"YES\",\"NO\"]}");
		assertThat(result.isRequired()).isTrue();
		assertThat(result.getShowIfQuestionId()).isEqualTo(showIfQuestionId);
		assertThat(result.getShowIfValue()).isEqualTo("MONTHLY");
	}

	@Test
	void toFormQuestionResponseWhenNull() {
		assertThat(mapper.toFormQuestionResponse(null)).isNull();
	}

	@Test
	void toFormQuestionResponseList() {
		final var entity1 = FormQuestionEntity.create()
			.withId(UUID.randomUUID().toString())
			.withName("q1");
		final var entity2 = FormQuestionEntity.create()
			.withId(UUID.randomUUID().toString())
			.withName("q2");

		final List<FormQuestionResponse> result = mapper.toFormQuestionResponseList(List.of(entity1, entity2));

		assertThat(result).hasSize(2);
		assertThat(result.get(0).getName()).isEqualTo("q1");
		assertThat(result.get(1).getName()).isEqualTo("q2");
	}

	@Test
	void toFormQuestionResponseList_whenNullOrEmpty() {
		assertThat(mapper.toFormQuestionResponseList(null)).isEmpty();
		assertThat(mapper.toFormQuestionResponseList(Collections.emptyList())).isEmpty();
	}

	@Test
	void toFormQuestionEntity() {
		final var formVersionId = UUID.randomUUID().toString();
		final var showIfQuestionId = UUID.randomUUID().toString();

		final var formVersion = FormVersionEntity.create().withId(formVersionId);
		final var showIfQuestion = FormQuestionEntity.create().withId(showIfQuestionId);

		final var request = FormQuestionRequest.create()
			.withFormVersionId(formVersionId)
			.withName("firstSickDay")
			.withPosition(1)
			.withType("DATE")
			.withLabel("When was your first sick day?")
			.withHelpText("Enter the date of your first sick day")
			.withPlaceholder("YYYY-MM-DD")
			.withWidget("DATE_PICKER")
			.withOptions("{\"options\":[\"YES\",\"NO\"]}")
			.withRequired(true)
			.withShowIfQuestionId(showIfQuestionId)
			.withShowIfValue("MONTHLY");

		final var result = mapper.toFormQuestionEntity(request, formVersion, showIfQuestion);

		assertThat(result).isNotNull();
		assertThat(result.getId()).isNull();
		assertThat(result.getFormVersion()).isSameAs(formVersion);
		assertThat(result.getName()).isEqualTo("firstSickDay");
		assertThat(result.getPosition()).isEqualTo(1);
		assertThat(result.getType()).isEqualTo("DATE");
		assertThat(result.getLabel()).isEqualTo("When was your first sick day?");
		assertThat(result.getHelpText()).isEqualTo("Enter the date of your first sick day");
		assertThat(result.getPlaceholder()).isEqualTo("YYYY-MM-DD");
		assertThat(result.getWidget()).isEqualTo("DATE_PICKER");
		assertThat(result.getOptions()).isEqualTo("{\"options\":[\"YES\",\"NO\"]}");
		assertThat(result.isRequired()).isTrue();
		assertThat(result.getShowIfQuestion()).isSameAs(showIfQuestion);
		assertThat(result.getShowIfValue()).isEqualTo("MONTHLY");
	}

	@Test
	void toFormQuestionEntity_withoutShowIfQuestion() {
		final var formVersion = FormVersionEntity.create().withId(UUID.randomUUID().toString());
		final var request = FormQuestionRequest.create()
			.withName("firstSickDay")
			.withPosition(1)
			.withType("DATE")
			.withLabel("When was your first sick day?");

		final var result = mapper.toFormQuestionEntity(request, formVersion, null);

		assertThat(result).isNotNull();
		assertThat(result.getFormVersion()).isSameAs(formVersion);
		assertThat(result.getShowIfQuestion()).isNull();
		assertThat(result.getShowIfValue()).isNull();
	}

	@Test
	void toFormQuestionEntityWhenRequestIsNull() {
		final var formVersion = FormVersionEntity.create().withId(UUID.randomUUID().toString());
		assertThat(mapper.toFormQuestionEntity(null, formVersion, null)).isNull();
	}
}
