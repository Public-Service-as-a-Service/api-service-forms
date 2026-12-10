package se.sundsvall.forms;

import se.sundsvall.dept44.ServiceApplication;
import se.sundsvall.forms.integration.db.model.FormDataEntity;

import static org.springframework.boot.SpringApplication.run;

@ServiceApplication
public class Application {
	public static void main(final String... args) {
		run(Application.class, args);
	}
}
