package se.sundsvall.forms.integration.db.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;
import se.sundsvall.forms.integration.db.model.FormEntity;

import static java.time.OffsetDateTime.now;
import static java.time.temporal.ChronoUnit.SECONDS;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.within;
import static org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace.NONE;
import static org.springframework.transaction.annotation.Propagation.NOT_SUPPORTED;

/**
 * Form repository tests.
 *
 * @see src/test/resources/db/scripts/formRepositoryTest.sql for data setup.
 */
@DataJpaTest
@AutoConfigureTestDatabase(replace = NONE)
@ActiveProfiles("junit")
@Sql(scripts = {
	"/db/scripts/truncate.sql",
	"/db/scripts/formRepositoryTest.sql"
})
@Transactional(propagation = NOT_SUPPORTED)
class FormRepositoryTest {

	private static final String ID_OF_FORM = "7d3f6e1a-1b2c-4d5e-8f90-123456789001";
	private static final String MUNICIPALITY_ID = "2281";
	private static final String FORM_KEY = "sjukfranvaro";

	@Autowired
	private FormRepository repository;

	@Test
	void testCreate() {

		// Arrange
		final var entity = FormEntity.builder()
			.withMunicipalityId(MUNICIPALITY_ID)
			.withFormKey("tjanstledighet")
			.withName("Ansökan om tjänstledighet")
			.withDescription("description")
			.withOwner("Lön och pension")
			.withTargetNamespace("LOP")
			.withTargetCaseType("LEAVE_OF_ABSENCE")
			.build();

		// Act
		final var persistedEntity = repository.save(entity);

		// Assert
		assertThat(persistedEntity.getId()).isNotNull();
		assertThat(repository.findById(persistedEntity.getId())).isPresent();
		assertThat(persistedEntity).usingRecursiveComparison().ignoringFields("id", "createdAt").isEqualTo(entity);
		assertThat(persistedEntity.getCreatedAt()).isCloseTo(now(), within(2, SECONDS));
	}

	@Test
	void findById() {

		// Act
		final var persistedEntity = repository.findById(ID_OF_FORM);

		// Assert
		assertThat(persistedEntity).isPresent();
		assertThat(persistedEntity.get().getFormKey()).isEqualTo(FORM_KEY);
	}

	@Test
	void update() {

		// Arrange
		final var persistedEntity = repository.findById(ID_OF_FORM).orElseThrow();
		persistedEntity.setDescription("new description");

		// Act
		repository.save(persistedEntity);

		// Assert
		assertThat(repository.findById(ID_OF_FORM).orElseThrow().getDescription()).isEqualTo("new description");
	}

	@Test
	void deleteById() {

		// Arrange
		assertThat(repository.findById(ID_OF_FORM)).isPresent();

		// Act
		repository.deleteById(ID_OF_FORM);

		// Assert
		assertThat(repository.findById(ID_OF_FORM)).isEmpty();
	}

	@Test
	void findByMunicipalityIdAndFormKey() {

		// Act
		final var result = repository.findByMunicipalityIdAndFormKey(MUNICIPALITY_ID, FORM_KEY);

		// Assert
		assertThat(result).isPresent();
		assertThat(result.get().getId()).isEqualTo(ID_OF_FORM);
		assertThat(result.get().getMunicipalityId()).isEqualTo(MUNICIPALITY_ID);
		assertThat(result.get().getFormKey()).isEqualTo(FORM_KEY);
	}

	@Test
	void findByMunicipalityIdAndFormKeyNotFound() {

		// Act
		final var result = repository.findByMunicipalityIdAndFormKey(MUNICIPALITY_ID, "does-not-exist");

		// Assert
		assertThat(result).isNotPresent();
	}

	@Test
	void findByMunicipalityIdAndFormKeyWrongMunicipality() {

		// Act
		final var result = repository.findByMunicipalityIdAndFormKey("9999", FORM_KEY);

		// Assert
		assertThat(result).isNotPresent();
	}

	@Test
	void createWithDuplicateMunicipalityIdAndFormKey() {

		// Arrange
		final var duplicate = FormEntity.builder()
			.withMunicipalityId(MUNICIPALITY_ID)
			.withFormKey(FORM_KEY)
			.withName("Duplicate")
			.build();

		// Act and assert
		assertThatThrownBy(() -> repository.saveAndFlush(duplicate))
			.isInstanceOf(DataIntegrityViolationException.class);
	}
}
