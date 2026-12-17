package se.sundsvall.forms.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se.sundsvall.dept44.common.validators.annotation.ValidMunicipalityId;
import se.sundsvall.dept44.common.validators.annotation.ValidUuid;
import se.sundsvall.dept44.problem.Problem;
import se.sundsvall.dept44.problem.violations.ConstraintViolationProblem;
import se.sundsvall.forms.api.model.response.FormWithVersionResponse;
import se.sundsvall.forms.api.model.response.ListFormsResponse;
import se.sundsvall.forms.service.FormService;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;
import static org.springframework.http.MediaType.APPLICATION_PROBLEM_JSON_VALUE;
import static org.springframework.http.ResponseEntity.ok;

/**
 * Endpoints for listing forms with a published version and getting a form with its published version.
 */
@Validated
@RestController
@Tag(name = "Forms")
@RequestMapping("/{municipalityId}/forms")
@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = APPLICATION_PROBLEM_JSON_VALUE, schema = @Schema(oneOf = {
	Problem.class, ConstraintViolationProblem.class
})))
@ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(mediaType = APPLICATION_PROBLEM_JSON_VALUE, schema = @Schema(implementation = Problem.class)))
class FormResource {

	private final FormService formService;

	FormResource(final FormService formService) {
		this.formService = formService;
	}

	@Operation(summary = "Get forms", description = "Returns the forms in the municipality that have a published version, without schemas", responses = {
		@ApiResponse(responseCode = "200", description = "OK", useReturnTypeSchema = true)
	})
	@GetMapping(value = "/published", produces = APPLICATION_JSON_VALUE)
	ResponseEntity<ListFormsResponse> getListForms(
		@Parameter(name = "municipalityId", description = "Municipality ID", example = "2281") @ValidMunicipalityId @PathVariable final String municipalityId) {

		return ok(formService.getListForms(municipalityId));
	}

	@Operation(summary = "Get published form", description = "Returns a form with its published version, including JSON schema and UI schema", responses = {
		@ApiResponse(responseCode = "200", description = "OK", useReturnTypeSchema = true),
		@ApiResponse(responseCode = "404", description = "Form not found, or form has no published version", content = @Content(mediaType = APPLICATION_PROBLEM_JSON_VALUE, schema = @Schema(implementation = Problem.class)))
	})
	@GetMapping(value = "/published/{formId}", produces = APPLICATION_JSON_VALUE)
	ResponseEntity<FormWithVersionResponse> getPublishedForm(
		@Parameter(name = "municipalityId", description = "Municipality ID", example = "2281") @ValidMunicipalityId @PathVariable final String municipalityId,
		@Parameter(name = "formId", description = "Form ID", example = "7d3f6e1a-1b2c-4d5e-8f90-123456789001") @ValidUuid @PathVariable final String formId) {

		return ok(formService.getPublishedForm(municipalityId, formId));
	}
}
