package edu.college.student.controller;

import edu.college.student.dto.*;
import edu.college.student.service.impl.StudentServiceImpl;
import java.util.List;
import javax.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Student API", description = "Manage student records")
public class StudentController {
	private final StudentServiceImpl service;

	public StudentController(StudentServiceImpl service) {
		this.service = service;
	}

	@PostMapping
	@Operation(summary = "Create student", description = "Validates and stores a new student record.")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "Record created"),
			@ApiResponse(responseCode = "400", description = "Request validation failed"),
			@ApiResponse(responseCode = "409", description = "Unique value already exists") })
	public ResponseEntity<StudentResponse> create(@Valid @RequestBody StudentRequest body) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.create(body));
	}

	@GetMapping
	@Operation(summary = "Search and list students with pagination")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Matching records"),
			@ApiResponse(responseCode = "400", description = "Invalid filter, sort, or pagination") })
	public List<StudentResponse> list(
			@Parameter(description = "Search field; supported: firstName, city, or course", example = "firstName") @RequestParam(required = false) String search,
			@Parameter(description = "Case-insensitive search text", example = "Computer") @RequestParam(required = false) String q,
			@Parameter(description = "Filter by logical department ID", example = "7") @RequestParam(required = false) Long departmentId,
			@Parameter(description = "Zero-based result page", example = "0") @RequestParam(defaultValue = "0") int page,
			@Parameter(description = "Page size from 1 to 100", example = "20") @RequestParam(defaultValue = "20") int size,
			@Parameter(description = "Allowed sort field: id, firstName, lastName, email, city, course, departmentId, status, createdAt", example = "id") @RequestParam(defaultValue = "id") String sort,
			@Parameter(description = "Sort direction: asc or desc", example = "asc") @RequestParam(defaultValue = "asc") String direction) {
		return service.list(search, q, departmentId, page, size, sort, direction);
	}

	@GetMapping("/{id}/details")
	@Operation(summary = "Get student with department details", description = "Returns the local record and the department lookup status.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Record and department availability"),
			@ApiResponse(responseCode = "404", description = "Local student record not found") })
	public StudentDetailsResponse details(
			@Parameter(description = "Student ID returned by the create operation", example = "42") @PathVariable Long id) {
		return service.details(id);
	}

	@GetMapping("/{id}")
	@Operation(summary = "Get student by ID")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Record found"),
			@ApiResponse(responseCode = "404", description = "Record not found") })
	public StudentResponse get(
			@Parameter(description = "Student ID returned by the create operation", example = "42") @PathVariable Long id) {
		return service.get(id);
	}

	@PutMapping("/{id}")
	@Operation(summary = "Update student", description = "Replaces editable values; omitted optional fields are cleared.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Record updated"),
			@ApiResponse(responseCode = "400", description = "Request validation failed"),
			@ApiResponse(responseCode = "404", description = "Record not found"),
			@ApiResponse(responseCode = "409", description = "Unique value already exists") })
	public StudentResponse update(
			@Parameter(description = "Student ID returned by the create operation", example = "42") @PathVariable Long id,
			@Valid @RequestBody StudentRequest body) {
		return service.update(id, body);
	}

	@DeleteMapping("/{id}")
	@Operation(summary = "Delete student")
	@ApiResponses({ @ApiResponse(responseCode = "204", description = "Record deleted"),
			@ApiResponse(responseCode = "404", description = "Record not found") })
	public ResponseEntity<Void> delete(
			@Parameter(description = "Student ID returned by the create operation", example = "42") @PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
