package edu.college.teacher.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.college.teacher.dto.TeacherDetailsResponse;
import edu.college.teacher.dto.TeacherRequest;
import edu.college.teacher.dto.TeacherResponse;
import edu.college.teacher.service.impl.TeacherServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/teachers")
@Tag(name = "Teacher API", description = "Manage teacher records")
public class TeacherController {
	private final TeacherServiceImpl service;

	public TeacherController(TeacherServiceImpl service) {
		this.service = service;
	}

	@PostMapping
	@Operation(summary = "Create teacher", description = "Validates and stores a new teacher record.")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "Record created"),
			@ApiResponse(responseCode = "400", description = "Request validation failed"),
			@ApiResponse(responseCode = "409", description = "Unique value already exists") })
	public ResponseEntity<TeacherResponse> create(@Valid @RequestBody TeacherRequest body) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.create(body));
	}

	@GetMapping
	@Operation(summary = "Search and list teachers with pagination")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Matching records"),
			@ApiResponse(responseCode = "400", description = "Invalid filter, sort, or pagination") })
	public List<TeacherResponse> list(
			@Parameter(description = "Search field; supported: firstName, specialization, or qualification", example = "firstName") @RequestParam(required = false) String search,
			@Parameter(description = "Case-insensitive search text", example = "Computer") @RequestParam(required = false) String q,
			@Parameter(description = "Filter by logical department ID", example = "7") @RequestParam(required = false) Long departmentId,
			@Parameter(description = "Zero-based result page", example = "0") @RequestParam(defaultValue = "0") int page,
			@Parameter(description = "Page size from 1 to 100", example = "20") @RequestParam(defaultValue = "20") int size,
			@Parameter(description = "Allowed sort field: id, firstName, lastName, email, specialization, qualification, departmentId, status, createdAt", example = "id") @RequestParam(defaultValue = "id") String sort,
			@Parameter(description = "Sort direction: asc or desc", example = "asc") @RequestParam(defaultValue = "asc") String direction) {
		return service.list(search, q, departmentId, page, size, sort, direction);
	}

	@GetMapping("/{id}/details")
	@Operation(summary = "Get teacher with department details", description = "Returns the local record and the department lookup status.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Record and department availability"),
			@ApiResponse(responseCode = "404", description = "Local teacher record not found") })
	public TeacherDetailsResponse details(
			@Parameter(description = "Teacher ID returned by the create operation", example = "42") @PathVariable Long id) {
		return service.details(id);
	}

	@GetMapping("/{id}")
	@Operation(summary = "Get teacher by ID")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Record found"),
			@ApiResponse(responseCode = "404", description = "Record not found") })
	public TeacherResponse get(
			@Parameter(description = "Teacher ID returned by the create operation", example = "42") @PathVariable Long id) {
		return service.get(id);
	}

	@PutMapping("/{id}")
	@Operation(summary = "Update teacher", description = "Replaces editable values; omitted optional fields are cleared.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Record updated"),
			@ApiResponse(responseCode = "400", description = "Request validation failed"),
			@ApiResponse(responseCode = "404", description = "Record not found"),
			@ApiResponse(responseCode = "409", description = "Unique value already exists") })
	public TeacherResponse update(
			@Parameter(description = "Teacher ID returned by the create operation", example = "42") @PathVariable Long id,
			@Valid @RequestBody TeacherRequest body) {
		return service.update(id, body);
	}

	@DeleteMapping("/{id}")
	@Operation(summary = "Delete teacher")
	@ApiResponses({ @ApiResponse(responseCode = "204", description = "Record deleted"),
			@ApiResponse(responseCode = "404", description = "Record not found") })
	public ResponseEntity<Void> delete(
			@Parameter(description = "Teacher ID returned by the create operation", example = "42") @PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
