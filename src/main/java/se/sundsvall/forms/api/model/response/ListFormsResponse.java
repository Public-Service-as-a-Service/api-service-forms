package se.sundsvall.forms.api.model.response;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import java.util.Objects;

import static io.swagger.v3.oas.annotations.media.Schema.AccessMode.READ_ONLY;

/**
 * Response with a list of forms. The list is wrapped so that new fields can be added without breaking the API.
 */
@Schema(description = "Response with a list of forms", accessMode = READ_ONLY)
public class ListFormsResponse {

	@ArraySchema(arraySchema = @Schema(description = "List of forms", accessMode = READ_ONLY),
		schema = @Schema(implementation = FormResponse.class, accessMode = READ_ONLY))
	private List<FormResponse> forms;

	public static ListFormsResponse create() {
		return new ListFormsResponse();
	}

	public List<FormResponse> getForms() {
		return forms;
	}

	public void setForms(final List<FormResponse> forms) {
		this.forms = forms;
	}

	public ListFormsResponse withForms(final List<FormResponse> forms) {
		this.forms = forms;
		return this;
	}

	@Override
	public String toString() {
		return "ListFormsResponse{" +
			"forms=" + forms +
			'}';
	}

	@Override
	public boolean equals(final Object o) {
		if (o == null || getClass() != o.getClass())
			return false;
		final ListFormsResponse that = (ListFormsResponse) o;
		return Objects.equals(forms, that.forms);
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(forms);
	}
}
