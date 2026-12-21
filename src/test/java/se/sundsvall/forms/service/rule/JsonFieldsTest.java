package se.sundsvall.forms.service.rule;

import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class JsonFieldsTest {
	private static final String JSON = """
		{
			"firstname": "Kalle",
			"empty": "",
			"age": 42,
			"active": true,
			"nothing": null,
			"address": {
				"city": "Sundsvall",
				"zip": "85230"
			},
			"children": ["Anna", "Bo"]
		}
		""";

	@ParameterizedTest
	@CsvSource(nullValues = "NULL", value = {
		"/firstname, Kalle",
		"/address/city, Sundsvall",
		"/children/1, Bo",
		"/empty, ''",
		"/active, true",
		"/nothing, NULL",
		"/age, 42",
		"/missing, NULL"
	})
	void readValueAsText_returnsExpected(final String pointer, final String expected) {
		assertThat(JsonFields.readValueAsText(JSON, pointer))
			.isEqualTo(Optional.ofNullable(expected));
	}

	@ParameterizedTest
	@CsvSource(nullValues = "NULL", value = {
		"/firstname, Kalle",
		"/address/city, Sundsvall",
		"/children/1, Bo",
		"/empty, ''",
		"/active, NULL",
		"/nothing, NULL",
		"/age, NULL",
		"/missing, NULL"
	})
	void readText_returnsExpected(final String pointer, final String expected) {
		assertThat(JsonFields.readText(JSON, pointer))
			.isEqualTo(Optional.ofNullable(expected));
	}

	@ParameterizedTest
	@CsvSource(nullValues = "NULL", value = {
		"/firstname, NULL",
		"/age, 42",
		"/missing, NULL"
	})
	void readNumber_returnsExpected(final String pointer, final BigDecimal expected) {
		assertThat(JsonFields.readNumber(JSON, pointer))
			.isEqualTo(Optional.ofNullable(expected));
	}

	@ParameterizedTest
	@CsvSource(nullValues = "NULL", value = {
		"/firstname, NULL",
		"/active, true",
		"/age, NULL",
		"/missing, NULL"

	})
	void readBoolean_returnsExpected(final String pointer, final Boolean expected) {
		assertThat(JsonFields.readBoolean(JSON, pointer))
			.isEqualTo(Optional.ofNullable(expected));
	}

    @Test
    void readNode() {
        assertThat(JsonFields.readNode(JSON, "/address")).hasValueSatisfying(node -> assertThat(node.isObject()).isTrue());
        assertThat(JsonFields.readNode(JSON, "/nothing")).isEmpty();
        assertThat(JsonFields.readNode(JSON, "/missing")).isEmpty();
    }

	@Test
	void readText_nullJson() {
		assertThat(JsonFields.readText(null, "/firstname")).isEmpty();
	}

	@Test
	void readText_invalidJson() {
		assertThat(JsonFields.readText("{ not a valid json", "/firstname")).isEmpty();
	}

	@Test
	void readText_pointerWithoutSlash() {
		assertThatThrownBy(() -> JsonFields.readText(JSON, "firstname"))
			.isInstanceOf(IllegalArgumentException.class);
	}
}
