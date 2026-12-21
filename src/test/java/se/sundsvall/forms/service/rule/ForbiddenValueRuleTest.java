package se.sundsvall.forms.service.rule;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import se.sundsvall.dept44.problem.violations.Violation;
import se.sundsvall.forms.integration.db.model.FormDataEntity;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class ForbiddenValueRuleTest {
    private final FormDataEntity formData = FormDataEntity.create();

    private final ForbiddenValueRule rule = new ForbiddenValueRule();
    private static final Map<String, List<String>> PARAMETERS = Map.of(
            "field", List.of("/firstname"),
            "value", List.of("kalle", "olle"));

    //name
    @Test
    void getName(){
        assertThat(rule.getName()).isEqualTo("FORBIDDEN_VALUE");
    }
    //description
    @Test
    void getDescription(){
        assertThat(rule.getDescription()).isNotBlank();
    }
    //forbidden values
    @ParameterizedTest
    @ValueSource(strings = {
            "Kalle", "kalle", "KALLE", "Olle"
    })
    void validate_forbiddenValueReturnsValidation(String value){
        formData.setData("""
                {"firstname": "%s"}
                """.formatted(value));

        assertThat(rule.validate(formData, PARAMETERS))
                .extracting(Violation::field)
                .containsExactly("/firstname");
    }
    //valid values
    @ParameterizedTest
    @ValueSource(strings = {
            "Anna", "Kalle Anka", "kall", ""
    })
    void validate_allowedValue(final String name) {
        formData.setData("""
			{ "firstname": "%s" }
			""".formatted(name));

        assertThat(rule.validate(formData, PARAMETERS)).isEmpty();
    }
    //number
    @Test
    void validate_numberValue() {
        final var parameters = Map.of(
                "field", List.of("/age"),
                "value", List.of("42"));
        formData.setData("""
			{ "age": 42 }
			""");

        assertThat(rule.validate(formData, parameters))
                .extracting(Violation::field)
                .containsExactly("/age");
    }
    //empty value
    @ParameterizedTest
    @ValueSource(strings = {
            "{}",
            "{ \"firstname\": null }",
            "{ \"firstname\": { \"value\": \"Kalle\" } }",
            "{ \"lastname\": \"Kalle\" }"
    })
    void validate_noValueToCheck(final String data) {
        formData.setData(data);
        assertThat(rule.validate(formData, PARAMETERS)).isEmpty();
    }
    //invalid json
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = "{ not json")
    void validate_invalidData(final String data) {
        formData.setData(data);
        assertThat(rule.validate(formData, PARAMETERS)).isEmpty();
    }

}
