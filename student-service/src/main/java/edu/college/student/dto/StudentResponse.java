package edu.college.student.dto;
import java.time.*;
import edu.college.student.entity.Student;
@io.swagger.v3.oas.annotations.media.Schema(description="Student record returned by student operations.")
public class StudentResponse { private Long id;
 private String firstName;
 private String lastName;
 private String email;
 private String phoneNumber;
 private String gender;
 private LocalDate dateOfBirth;
 private String address;
 private String city;
 private String state;
 private String country;
 private String postalCode;
 private LocalDate admissionDate;
 private String course;
 private Long departmentId;
 private String status;
 private LocalDateTime createdAt; private LocalDateTime updatedAt;
 public static StudentResponse from(Student e) { StudentResponse r=new StudentResponse(); r.id=e.getId(); r.firstName=e.getFirstName();
 r.lastName=e.getLastName();
 r.email=e.getEmail();
 r.phoneNumber=e.getPhoneNumber();
 r.gender=e.getGender();
 r.dateOfBirth=e.getDateOfBirth();
 r.address=e.getAddress();
 r.city=e.getCity();
 r.state=e.getState();
 r.country=e.getCountry();
 r.postalCode=e.getPostalCode();
 r.admissionDate=e.getAdmissionDate();
 r.course=e.getCourse();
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
