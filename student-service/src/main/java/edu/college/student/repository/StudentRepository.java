package edu.college.student.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import edu.college.student.entity.Student;
public interface StudentRepository extends JpaRepository<Student,Long> { List<Student> findByFirstNameContainingIgnoreCase(String q); List<Student> findByDepartmentId(Long id); boolean existsByEmailIgnoreCase(String email); boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id); List<Student> findByCityContainingIgnoreCase(String q); List<Student> findByCourseContainingIgnoreCase(String q); }
