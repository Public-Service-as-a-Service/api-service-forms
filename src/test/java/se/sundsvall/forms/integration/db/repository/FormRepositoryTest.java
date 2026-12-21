package se.sundsvall.forms.integration.db.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import se.sundsvall.forms.integration.db.model.FormEntity;
import se.sundsvall.forms.integration.db.model.enums.FormTargetRole;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace.NONE;
import static se.sundsvall.forms.integration.db.model.enums.FormVersionStatus.DRAFT;
import static se.sundsvall.forms.integration.db.model.enums.FormVersionStatus.PUBLISHED;

/**
 * Tests for {@link FormRepository} against the database.
 *
 * @see "/src/test/resources/db/scripts/testdata-form-repository.sql for data setup"
 */
@Sql(scripts = {
	"/db/scripts/truncate.sql",
	"/db/scripts/testdata-form-repository.sql"
})
@DataJpaTest(showSql = false)
@AutoConfigureTestDatabase(replace = NONE)
@ActiveProfiles("junit")
class FormRepositoryTest {

	@Autowired
	private FormRepository formRepository;

	@Test
	void findAllByMunicipalityIdAndVersionStatus() {
		final var result = formRepository.findAllByMunicipalityIdAndVersionStatus("2281", PUBLISHED);

		assertThat(result)
			.extracting(FormEntity::getName)
			.containsExactly("A formulär med utkast", "B formulär publicerat");
	}

	@Test
	void findAllByMunicipalityIdAndVersionStatusWithDraft() {
		final var result = formRepository.findAllByMunicipalityIdAndVersionStatus("2281", DRAFT);

		assertThat(result)
			.extracting(FormEntity::getName)
			.containsExactly("A formulär med utkast", "C formulär bara utkast");
	}

	@Test
	void findAllByMunicipalityIdAndVersionStatusWhenNoneMatch() {
		assertThat(formRepository.findAllByMunicipalityIdAndVersionStatus("9999", PUBLISHED)).isEmpty();
	}

	@Test
	void saveFormWithSameMunicipalityOwnerAndKey_isRejected() {
		formRepository.saveAndFlush(form("2281", "lop", "sjukanmalan"));

		assertThatThrownBy(() -> formRepository.saveAndFlush(form("2281", "lop", "sjukanmalan")))
			.isInstanceOf(DataIntegrityViolationException.class);
	}

	@Test
	void saveFormWithSameKeyButDifferentOwner_isAllowed() {
		final var first = formRepository.saveAndFlush(form("2281", "lop", "sjukanmalan"));
		final var second = formRepository.saveAndFlush(form("2281", "hr", "sjukanmalan"));

		assertThat(first.getId()).isNotNull();
		assertThat(second.getId()).isNotNull().isNotEqualTo(first.getId());
	}

	@Test
	void saveFormWithSameOwnerAndKeyInDifferentMunicipality_isAllowed() {
		final var first = formRepository.saveAndFlush(form("2281", "lop", "sjukanmalan"));
		final var second = formRepository.saveAndFlush(form("2260", "lop", "sjukanmalan"));

		assertThat(first.getId()).isNotNull();
		assertThat(second.getId()).isNotNull().isNotEqualTo(first.getId());
	}

	private FormEntity form(final String municipalityId, final String owner, final String formKey) {
		return FormEntity.create()
			.withMunicipalityId(municipalityId)
			.withOwner(owner)
			.withFormKey(formKey)
			.withName("Test form")
			.withTargetRole(FormTargetRole.MANAGER);
	}
}
