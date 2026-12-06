package edu.college.department.dto;

import java.time.*;
import edu.college.department.entity.Department;

@io.swagger.v3.oas.annotations.media.Schema(description = "Department record returned by department operations.")
public class DepartmentResponse {
	private Long id;
	private String departmentName;
	private String departmentCode;
	private String description;
	private String location;
	private String contactEmail;
	private String status;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	public static DepartmentResponse from(Department e) {
		DepartmentResponse r = new DepartmentResponse();
		r.id = e.getId();
		r.departmentName = e.getDepartmentName();
		r.departmentCode = e.getDepartmentCode();
		r.description = e.getDescription();
		r.location = e.getLocation();
		r.contactEmail = e.getContactEmail();
		r.status = e.getStatus();
		r.createdAt = e.getCreatedAt();
		r.updatedAt = e.getUpdatedAt();
		return r;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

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
