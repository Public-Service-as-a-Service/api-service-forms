package se.sundsvall.forms;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mockStatic;

public class ApplicationTest {

	@Test
	void testMain() {
		try (final MockedStatic<SpringApplication> springApplication = mockStatic(SpringApplication.class)) {
			Application.main();

			springApplication.verify(() -> SpringApplication.run(Application.class, new String[] {}));
		}
	}

	@Test
	void testConstructor() {
		assertThat(new Application()).isNotNull();
	}
}
