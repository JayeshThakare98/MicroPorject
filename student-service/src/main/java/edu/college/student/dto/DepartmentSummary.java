package edu.college.student.dto;

public class DepartmentSummary {
	private Long id;
	private String departmentName;
	private String departmentCode;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String n) {
		departmentName = n;
	}

	public String getDepartmentCode() {
		return departmentCode;
	}

	public void setDepartmentCode(String c) {
		departmentCode = c;
	}
}
