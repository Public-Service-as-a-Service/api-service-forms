package se.sundsvall.forms.service.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import se.sundsvall.dept44.problem.ThrowableProblem;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.springframework.http.HttpStatus.BAD_REQUEST;

class FormCompositeKeyTest {

	@Test
	void parseValidId() {
		final var result = FormCompositeKey.parse("2281_LoP_sjukanmalan");

		assertThat(result.municipalityId()).isEqualTo("2281");
		assertThat(result.owner()).isEqualTo("lop");
		assertThat(result.formKey()).isEqualTo("sjukanmalan");
	}

	@Test
	void parseValidId_withUnderscoreInFormKey_andNormalizesToLowerCase() {
		final var result = FormCompositeKey.parse("2281_LoP_Sjuk_Anmalan");

		assertThat(result.municipalityId()).isEqualTo("2281");
		assertThat(result.owner()).isEqualTo("lop");
		assertThat(result.formKey()).isEqualTo("sjuk_anmalan");
	}

	@Test
	void formatBuildsExpectedString() {
		final var formatted = FormCompositeKey.format("2281", "LoP", "Sjuk_Anmalan");

		assertThat(formatted).isEqualTo("2281_lop_sjuk_anmalan");
	}

	@ParameterizedTest
	@ValueSource(strings = {
		"2281",
		"2281_LoP",
		"sjukanmalan"
	})
	void parseTooFewParts_throwsBadRequest(final String rawId) {
		assertThatThrownBy(() -> FormCompositeKey.parse(rawId))
			.isInstanceOf(ThrowableProblem.class)
			.hasFieldOrPropertyWithValue("status", BAD_REQUEST)
			.hasMessageContaining("{municipalityId}_{owner}_{formKey}");
	}

	@ParameterizedTest
	@NullAndEmptySource
	@ValueSource(strings = {
		"   ",
		"_LoP_sjukanmalan",
		"2281__sjukanmalan",
		"2281_LoP_",
		"2281_ _sjukanmalan"
	})
	void parseBlankOrEmptyPart_throwsBadRequest(final String rawId) {
		assertThatThrownBy(() -> FormCompositeKey.parse(rawId))
			.isInstanceOf(ThrowableProblem.class)
			.hasFieldOrPropertyWithValue("status", BAD_REQUEST);
	}

	@ParameterizedTest
	@ValueSource(strings = {
		"2281_Lo P_sjukanmalan",
		"2281_Lön_sjukanmalan",
		"2281_LoP_sjuk!anmalan",
		"2281_LoP_sjuk/anmalan",
		"2281!_LoP_sjukanmalan"
	})
	void parseInvalidCharacters_throwsBadRequest(final String rawId) {
		assertThatThrownBy(() -> FormCompositeKey.parse(rawId))
			.isInstanceOf(ThrowableProblem.class)
			.hasFieldOrPropertyWithValue("status", BAD_REQUEST)
			.hasMessageContaining("invalid characters");
	}

	@Test
	void formatWithInvalidPart_throwsBadRequest() {
		assertThatThrownBy(() -> FormCompositeKey.format("2281", "Lo_P", "sjukanmalan"))
			.isInstanceOf(ThrowableProblem.class)
			.hasFieldOrPropertyWithValue("status", BAD_REQUEST);
	}

	@ParameterizedTest
	@ValueSource(strings = {
			"2281_LoP_sjuk",
			"2281_LoP_sjuk-anmalan",
			"2281_LoP_sjuk_anmalan",
			"2281_LoP_123-sjuk_456-test",
			"2281_LoP_A"
	})
	void parseValidFormKey_normalizesToLowerCase(final String rawId) {
		final var result = FormCompositeKey.parse(rawId);

		assertThat(result.municipalityId()).isEqualTo("2281");
		assertThat(result.owner()).isEqualTo("lop");
		assertThat(result.formKey()).isEqualTo(rawId.split("_", 3)[2].toLowerCase(java.util.Locale.ROOT));
	}

	@ParameterizedTest
	@ValueSource(strings = {
			"2281_LoP__sjuk",
			"2281_LoP_sjuk_",
			"2281_LoP_sjuk__anmalan",
			"2281_LoP_sjuk_anmalan_",
	})
	void parseInvalidFormKeyBoundariesOrConsecutiveSeparators_throwsBadRequest(final String rawId) {
		assertThatThrownBy(() -> FormCompositeKey.parse(rawId))
				.isInstanceOf(ThrowableProblem.class)
				.hasFieldOrPropertyWithValue("status", BAD_REQUEST);
	}

	@Test
	void parseVeryLongValidFormKey_doesNotOverflowStack() {
		final var longFormKey = "a".repeat(20_000) + "_b".repeat(1) + "_" + "c".repeat(20_000);
		final var rawId = "2281_LoP_" + longFormKey;

		final var result = FormCompositeKey.parse(rawId);

		assertThat(result.formKey()).isEqualTo(longFormKey);
	}

	@Test
	void parseVeryLongInvalidFormKeyWithTrailingUnderscore_throwsBadRequestWithoutStackOverflow() {
		final var rawId = "2281_LoP_" + "a".repeat(30_000) + "_";

		assertThatThrownBy(() -> FormCompositeKey.parse(rawId))
				.isInstanceOf(ThrowableProblem.class)
				.hasFieldOrPropertyWithValue("status", BAD_REQUEST);
	}

	@ParameterizedTest
	@ValueSource(strings = {
			"_sjuk",
			"sjuk_",
			"sjuk__anmalan",
	})
	void formatWithInvalidFormKey_throwsBadRequest(final String invalidFormKey) {
		assertThatThrownBy(() -> FormCompositeKey.format("2281", "LoP", invalidFormKey))
				.isInstanceOf(ThrowableProblem.class)
				.hasFieldOrPropertyWithValue("status", BAD_REQUEST);
	}

	@ParameterizedTest
	@ValueSource(strings = {
			"2281_LoP_sjukanmälan",
			"2281_LoP_frånvaro",
			"2281_LoP_lön",
			"2281_LoP_ÅÄÖ"
	})
	void parseFormKeyWithSwedishCharacters_throwsBadRequest(final String rawId) {
		assertThatThrownBy(() -> FormCompositeKey.parse(rawId))
				.isInstanceOf(ThrowableProblem.class)
				.hasFieldOrPropertyWithValue("status", BAD_REQUEST)
				.hasMessageContaining("invalid characters");
	}



}
