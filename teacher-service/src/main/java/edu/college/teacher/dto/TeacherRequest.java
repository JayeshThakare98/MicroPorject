package edu.college.teacher.dto;
import javax.validation.constraints.*;
import java.time.*;
@io.swagger.v3.oas.annotations.media.Schema(description="Validated request body for teacher create and update operations.")
public class TeacherRequest {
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
 @NotBlank @Size(max=160)
 private String qualification;
 @Size(max=160)
 private String specialization;
 @Min(0) @Max(60)
 private Integer experienceYears;
 
 private LocalDate joiningDate;
 @Positive
 private Long departmentId;
 @NotBlank @Pattern(regexp="ACTIVE|INACTIVE")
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
 public String getQualification() { return qualification; }
 public void setQualification(String qualification) { this.qualification=qualification; }
 public String getSpecialization() { return specialization; }
 public void setSpecialization(String specialization) { this.specialization=specialization; }
 public Integer getExperienceYears() { return experienceYears; }
 public void setExperienceYears(Integer experienceYears) { this.experienceYears=experienceYears; }
 public LocalDate getJoiningDate() { return joiningDate; }
 public void setJoiningDate(LocalDate joiningDate) { this.joiningDate=joiningDate; }
 public Long getDepartmentId() { return departmentId; }
 public void setDepartmentId(Long departmentId) { this.departmentId=departmentId; }
 public String getStatus() { return status; }
 public void setStatus(String status) { this.status=status; }
}
