package se.sundsvall.forms.api.model.response;

import java.time.OffsetDateTime;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanEquals;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanHashCode;
import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanToString;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static com.google.code.beanmatchers.BeanMatchers.registerValueGenerator;
import static java.time.ZoneOffset.UTC;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.CoreMatchers.allOf;

class FormWithVersionResponseTest {

	private static final String ID = "2281_lop_sjukfranvaro";
	private static final String FORM_KEY = "sjukfranvaro";
	private static final String NAME = "Anmälan om sjukfrånvaro";
	private static final String DESCRIPTION = "Form for reporting sick leave";
	private static final String OWNER = "LoP";
	private static final String TARGET_ROLE = "EMPLOYEE";
	private static final String TARGET_NAMESPACE = "LOP";
	private static final String TARGET_CASE_TYPE = "SICK_LEAVE";
	private static final FormVersionResponse VERSION = FormVersionResponse.create().withId("versionId");
	private static final OffsetDateTime CREATED_AT = OffsetDateTime.of(2026, 12, 1, 10, 0, 0, 0, UTC);
	private static final AtomicInteger SEQUENCE = new AtomicInteger();

	@BeforeAll
	static void setup() {
		registerValueGenerator(() -> CREATED_AT.plusDays(SEQUENCE.incrementAndGet()), OffsetDateTime.class);
	}

	@Test
	void testBean() {
		org.hamcrest.MatcherAssert.assertThat(FormWithVersionResponse.class, allOf(
			hasValidBeanConstructor(),
			hasValidGettersAndSetters(),
			hasValidBeanHashCode(),
			hasValidBeanEquals(),
			hasValidBeanToString()));
	}

	@Test
	void builderPattern() {
		final var response = FormWithVersionResponse.create()
			.withFormCompKey(ID)
			.withFormKey(FORM_KEY)
			.withName(NAME)
			.withDescription(DESCRIPTION)
			.withOwner(OWNER)
			.withTargetRole(TARGET_ROLE)
			.withTargetNamespace(TARGET_NAMESPACE)
			.withTargetCaseType(TARGET_CASE_TYPE)
			.withCreatedAt(CREATED_AT)
			.withVersion(VERSION);

		assertFormWithVersionResponse(response);
	}

	@Test
	void settersAndGetters() {
		final var response = new FormWithVersionResponse();
		response.setFormCompKey(ID);
		response.setFormKey(FORM_KEY);
		response.setName(NAME);
		response.setDescription(DESCRIPTION);
		response.setOwner(OWNER);
		response.setTargetRole(TARGET_ROLE);
		response.setTargetNamespace(TARGET_NAMESPACE);
		response.setTargetCaseType(TARGET_CASE_TYPE);
		response.setCreatedAt(CREATED_AT);
		response.setVersion(VERSION);

		assertFormWithVersionResponse(response);
	}

	private static void assertFormWithVersionResponse(final FormWithVersionResponse response) {
		assertThat(response.getFormCompKey()).isEqualTo(ID);
		assertThat(response.getFormKey()).isEqualTo(FORM_KEY);
		assertThat(response.getName()).isEqualTo(NAME);
		assertThat(response.getDescription()).isEqualTo(DESCRIPTION);
		assertThat(response.getOwner()).isEqualTo(OWNER);
		assertThat(response.getTargetRole()).isEqualTo(TARGET_ROLE);
		assertThat(response.getTargetNamespace()).isEqualTo(TARGET_NAMESPACE);
		assertThat(response.getTargetCaseType()).isEqualTo(TARGET_CASE_TYPE);
		assertThat(response.getCreatedAt()).isEqualTo(CREATED_AT);
		assertThat(response.getVersion()).isEqualTo(VERSION);
		assertThat(response).hasNoNullFieldsOrProperties();
	}

	@Test
	void noDirtOnCreatedBean() {
		assertThat(FormWithVersionResponse.create()).hasAllNullFieldsOrProperties();
		assertThat(new FormWithVersionResponse()).hasAllNullFieldsOrProperties();
	}
}
