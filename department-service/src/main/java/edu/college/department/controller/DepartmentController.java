package edu.college.department.controller;

import edu.college.department.dto.*;
import edu.college.department.service.impl.DepartmentServiceImpl;
import java.util.List;
import javax.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/departments")
@Tag(name = "Department API", description = "Manage department records")
public class DepartmentController {
	private final DepartmentServiceImpl service;

	public DepartmentController(DepartmentServiceImpl service) {
		this.service = service;
	}

	@PostMapping
	@Operation(summary = "Create department", description = "Validates and stores a new department record.")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "Record created"),
			@ApiResponse(responseCode = "400", description = "Request validation failed"),
			@ApiResponse(responseCode = "409", description = "Unique value already exists") })
	public ResponseEntity<DepartmentResponse> create(@Valid @RequestBody DepartmentRequest body) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.create(body));
	}

	@GetMapping
	@Operation(summary = "Search and list departments with pagination")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Matching records"),
			@ApiResponse(responseCode = "400", description = "Invalid filter, sort, or pagination") })
	public List<DepartmentResponse> list(
			@Parameter(description = "Search field; supported: departmentName, departmentCode, or location", example = "departmentName") @RequestParam(required = false) String search,
			@Parameter(description = "Case-insensitive search text", example = "Computer") @RequestParam(required = false) String q,
			@Parameter(description = "Zero-based result page", example = "0") @RequestParam(defaultValue = "0") int page,
			@Parameter(description = "Page size from 1 to 100", example = "20") @RequestParam(defaultValue = "20") int size,
			@Parameter(description = "Allowed sort field: id, departmentName, departmentCode, location, status, createdAt, updatedAt", example = "id") @RequestParam(defaultValue = "id") String sort,
			@Parameter(description = "Sort direction: asc or desc", example = "asc") @RequestParam(defaultValue = "asc") String direction) {
		return service.list(search, q, page, size, sort, direction);
	}

	@GetMapping("/{id}")
	@Operation(summary = "Get department by ID")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Record found"),
			@ApiResponse(responseCode = "404", description = "Record not found") })
	public DepartmentResponse get(
			@Parameter(description = "Department ID returned by the create operation", example = "42") @PathVariable Long id) {
		return service.get(id);
	}

	@PutMapping("/{id}")
	@Operation(summary = "Update department", description = "Replaces editable values; omitted optional fields are cleared.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Record updated"),
			@ApiResponse(responseCode = "400", description = "Request validation failed"),
			@ApiResponse(responseCode = "404", description = "Record not found"),
			@ApiResponse(responseCode = "409", description = "Unique value already exists") })
	public DepartmentResponse update(
			@Parameter(description = "Department ID returned by the create operation", example = "42") @PathVariable Long id,
			@Valid @RequestBody DepartmentRequest body) {
		return service.update(id, body);
	}

	@DeleteMapping("/{id}")
	@Operation(summary = "Delete department")
	@ApiResponses({ @ApiResponse(responseCode = "204", description = "Record deleted"),
			@ApiResponse(responseCode = "404", description = "Record not found") })
	public ResponseEntity<Void> delete(
			@Parameter(description = "Department ID returned by the create operation", example = "42") @PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
