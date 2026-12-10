package se.sundsvall.forms.api.model;

import java.time.OffsetDateTime;
import java.util.Random;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanEquals;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanHashCode;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanToString;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static com.google.code.beanmatchers.BeanMatchers.registerValueGenerator;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.AllOf.allOf;

class FormTest {

    @BeforeAll
    static void setup() {
        registerValueGenerator(() -> OffsetDateTime.now().plusDays(new Random().nextInt()), OffsetDateTime.class);
    }

    @Test
    void testBean() {
        assertThat(Form.class, allOf(
                hasValidBeanConstructor(),
                hasValidGettersAndSetters(),
                hasValidBeanHashCode(),
                hasValidBeanEquals(),
                hasValidBeanToString()));
    }

    @Test
    void testBuilderMethods() {

        final var createdAt = OffsetDateTime.now();
        final var description = "description";
        final var formKey = "formKey";
        final var id = "id";
        final var name = "name";
        final var owner = "owner";
        final var targetCaseType = "targetCaseType";
        final var targetNamespace = "targetNamespace";

        final var bean = Form.create()
                .withCreatedAt(createdAt)
                .withDescription(description)
                .withFormKey(formKey)
                .withId(id)
                .withName(name)
                .withOwner(owner)
                .withTargetCaseType(targetCaseType)
                .withTargetNamespace(targetNamespace);

        assertThat(bean).isNotNull().hasNoNullFieldsOrProperties();
        assertThat(bean.getCreatedAt()).isEqualTo(createdAt);
        assertThat(bean.getDescription()).isEqualTo(description);
        assertThat(bean.getFormKey()).isEqualTo(formKey);
        assertThat(bean.getId()).isEqualTo(id);
        assertThat(bean.getName()).isEqualTo(name);
        assertThat(bean.getOwner()).isEqualTo(owner);
        assertThat(bean.getTargetCaseType()).isEqualTo(targetCaseType);
        assertThat(bean.getTargetNamespace()).isEqualTo(targetNamespace);
    }

    @Test
    void testNoDirtOnCreatedBean() {
        assertThat(Form.create()).hasAllNullFieldsOrProperties();
        assertThat(new Form()).hasAllNullFieldsOrProperties();
    }
}