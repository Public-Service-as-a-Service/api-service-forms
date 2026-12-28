package se.sundsvall.forms.service.util;

import java.util.Locale;
import java.util.regex.Pattern;
import se.sundsvall.dept44.problem.Problem;
import se.sundsvall.dept44.problem.ThrowableProblem;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

/**
 * Represents a composite key for a form in the format
 * {@code {municipalityId}_{owner}_{formKey}}.
 * All parts are validated, and {@code owner} and {@code formKey}
 * are normalized to lowercase. Underscores are not allowed in {@code municipalityId}
 * or {@code owner}, but are permitted in {@code formKey}. Invalid input throws a
 * {@link ThrowableProblem} with HTTP status {@code 400 Bad Request}.
 *
 * @param municipalityId the municipality identifier
 * @param owner          the form owner, normalized to lowercase
 * @param formKey        the form key, normalized to lowercase (may contain underscores)
 */
public record FormCompositeKey(String municipalityId, String owner, String formKey) {

	private static final String SEPARATOR = "_";

	private static final Pattern MUNICIPALITY_ID_PATTERN = Pattern.compile("^\\d+$");
	private static final Pattern OWNER_PATTERN = Pattern.compile("^[a-zA-Z0-9-]+$");
	private static final Pattern FORM_KEY_PATTERN = Pattern.compile("^[a-zA-Z0-9-]++(?:_[a-zA-Z0-9-]++)*+$");

	public FormCompositeKey {
		municipalityId = validate("municipalityId", municipalityId, MUNICIPALITY_ID_PATTERN);
		owner = validate("owner", owner, OWNER_PATTERN).toLowerCase(Locale.ROOT);
		formKey = validate("formKey", formKey, FORM_KEY_PATTERN).toLowerCase(Locale.ROOT);
	}

	/**
	 * Parses a raw form key string on the format {@code {municipalityId}_{owner}_{formKey}}.
	 *
	 * @param  rawCompKey       the raw composite key string to parse
	 * @return                  a validated and normalized {@link FormCompositeKey}
	 * @throws ThrowableProblem with status {@code 400 Bad Request} if the format or any part is invalid
	 */
	public static FormCompositeKey parse(final String rawCompKey) {
		if (rawCompKey == null || rawCompKey.isBlank()) {
			throw invalidId("Form Composite Key must not be blank");
		}

		final var parts = rawCompKey.split(SEPARATOR, 3);
		if (parts.length != 3) {
			throw invalidId("Form id '%s' must follow the format {municipalityId}_{owner}_{formKey}".formatted(rawCompKey));
		}

		return new FormCompositeKey(parts[0], parts[1], parts[2]);
	}

	/**
	 * Validates, normalizes, and formats the given parts into a composite key string.
	 *
	 * @param  municipalityId   the numeric municipality identifier
	 * @param  owner            the form owner
	 * @param  formKey          the form key (may contain underscores)
	 * @return                  the formatted composite key string
	 * @throws ThrowableProblem with status {@code 400 Bad Request} if any part is invalid
	 */
	public static String format(final String municipalityId, final String owner, final String formKey) {
		return new FormCompositeKey(municipalityId, owner, formKey).format();
	}

	public String format() {
		return String.join(SEPARATOR, municipalityId, owner, formKey);
	}

	private static String validate(final String partName, final String value, final Pattern pattern) {
		if (value == null || value.isBlank()) {
			throw invalidId("Part '%s' in formId must not be blank".formatted(partName));
		}
		if (!pattern.matcher(value).matches()) {
			throw invalidId("Part '%s' contains invalid characters: '%s'".formatted(partName, value));
		}
		return value;
	}

	private static ThrowableProblem invalidId(final String detail) {
		return Problem.valueOf(BAD_REQUEST, detail);
	}
}
