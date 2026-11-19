package edu.college.student.dto;
import javax.validation.constraints.*;
import java.time.*;
@io.swagger.v3.oas.annotations.media.Schema(description="Validated request body for student create and update operations.")
public class StudentRequest {
 @NotBlank @Size(max=80)
 private String firstName;
 @NotBlank @Size(max=80)
 private String lastName;
 @NotBlank @Email @Size(max=160)
 private String email;
 @Size(min=7,max=20)
 private String phoneNumber;
 @Size(max=20)
 private String gender;
 
 private LocalDate dateOfBirth;
 @Size(max=300)
 private String address;
 @Size(max=100)
 private String city;
 @Size(max=100)
 private String state;
 @Size(max=100)
 private String country;
 @Size(max=20)
 private String postalCode;
 
 private LocalDate admissionDate;
 @NotBlank @Size(max=120)
 private String course;
 @Positive
 private Long departmentId;
 @NotBlank @Pattern(regexp="ACTIVE|INACTIVE|GRADUATED")
 private String status;
 public String getFirstName() { return firstName; }
 public void setFirstName(String firstName) { this.firstName=firstName; }
 public String getLastName() { return lastName; }
 public void setLastName(String lastName) { this.lastName=lastName; }
 public String getEmail() { return email; }
 public void setEmail(String email) { this.email=email; }
 public String getPhoneNumber() { return phoneNumber; }
 public void setPhoneNumber(String phoneNumber) { this.phoneNumber=phoneNumber; }
 public String getGender() { return gender; }
 public void setGender(String gender) { this.gender=gender; }
 public LocalDate getDateOfBirth() { return dateOfBirth; }
 public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth=dateOfBirth; }
 public String getAddress() { return address; }
 public void setAddress(String address) { this.address=address; }
 public String getCity() { return city; }
 public void setCity(String city) { this.city=city; }
 public String getState() { return state; }
 public void setState(String state) { this.state=state; }
 public String getCountry() { return country; }
 public void setCountry(String country) { this.country=country; }
 public String getPostalCode() { return postalCode; }
 public void setPostalCode(String postalCode) { this.postalCode=postalCode; }
 public LocalDate getAdmissionDate() { return admissionDate; }
 public void setAdmissionDate(LocalDate admissionDate) { this.admissionDate=admissionDate; }
 public String getCourse() { return course; }
 public void setCourse(String course) { this.course=course; }
 public Long getDepartmentId() { return departmentId; }
 public void setDepartmentId(Long departmentId) { this.departmentId=departmentId; }
 public String getStatus() { return status; }
 public void setStatus(String status) { this.status=status; }
}
