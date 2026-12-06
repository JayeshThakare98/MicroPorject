package edu.college.department.dto;

import javax.validation.constraints.*;
import java.time.*;

@io.swagger.v3.oas.annotations.media.Schema(description = "Validated request body for department create and update operations.")
public class DepartmentRequest {
	@NotBlank
	@Size(max = 120)
	private String departmentName;
	@NotBlank
	@Size(max = 20)
	private String departmentCode;
	@Size(max = 500)
	private String description;
	@Size(max = 120)
	private String location;
	@Email
	@Size(max = 160)
	private String contactEmail;
	@NotBlank
	@Pattern(regexp = "ACTIVE|INACTIVE")
	private String status;

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public String getDepartmentCode() {
		return departmentCode;
	}

	public void setDepartmentCode(String departmentCode) {
		this.departmentCode = departmentCode;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getContactEmail() {
		return contactEmail;
	}

	public void setContactEmail(String contactEmail) {
		this.contactEmail = contactEmail;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
