package edu.college.teacher.dto;
import java.time.*;
import edu.college.teacher.entity.Teacher;
@io.swagger.v3.oas.annotations.media.Schema(description="Teacher record returned by teacher operations.")
public class TeacherResponse { private Long id;
 private String firstName;
 private String lastName;
 private String email;
 private String phoneNumber;
 private String gender;
 private String qualification;
 private String specialization;
 private Integer experienceYears;
 private LocalDate joiningDate;
 private Long departmentId;
 private String status;
 private LocalDateTime createdAt; private LocalDateTime updatedAt;
 public static TeacherResponse from(Teacher e) { TeacherResponse r=new TeacherResponse(); r.id=e.getId(); r.firstName=e.getFirstName();
 r.lastName=e.getLastName();
 r.email=e.getEmail();
 r.phoneNumber=e.getPhoneNumber();
 r.gender=e.getGender();
 r.qualification=e.getQualification();
 r.specialization=e.getSpecialization();
 r.experienceYears=e.getExperienceYears();
 r.joiningDate=e.getJoiningDate();
 r.departmentId=e.getDepartmentId();
 r.status=e.getStatus(); r.createdAt=e.getCreatedAt(); r.updatedAt=e.getUpdatedAt(); return r; }
 public Long getId() { return id; } public void setId(Long id) { this.id=id; } public LocalDateTime getCreatedAt() { return createdAt; } public LocalDateTime getUpdatedAt() { return updatedAt; }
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
