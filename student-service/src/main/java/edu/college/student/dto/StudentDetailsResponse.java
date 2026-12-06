package edu.college.student.dto;

@io.swagger.v3.oas.annotations.media.Schema(description = "Student record combined with the Department Service lookup result.")
public class StudentDetailsResponse {
	private Long id;
	private String firstName;
	private String lastName;
	private String email;
	private Long departmentId;
	private String departmentName;
	private String departmentCode;
	private boolean departmentAvailable;
	private String course;

	public Long getId() {
		return id;
	}

	public void setId(Long value) {
		this.id = value;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String value) {
		this.firstName = value;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String value) {
		this.lastName = value;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String value) {
		this.email = value;
	}

	public Long getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Long value) {
		this.departmentId = value;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String value) {
		this.departmentName = value;
	}

	public String getDepartmentCode() {
		return departmentCode;
	}

	public void setDepartmentCode(String value) {
		this.departmentCode = value;
	}

	public boolean getDepartmentAvailable() {
		return departmentAvailable;
	}

	public void setDepartmentAvailable(boolean value) {
		this.departmentAvailable = value;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String value) {
		this.course = value;
	}
}
