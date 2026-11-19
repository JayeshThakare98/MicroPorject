package edu.college.teacher.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import edu.college.teacher.entity.Teacher;
public interface TeacherRepository extends JpaRepository<Teacher,Long> { List<Teacher> findByFirstNameContainingIgnoreCase(String q); List<Teacher> findByDepartmentId(Long id); boolean existsByEmailIgnoreCase(String email); boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id); List<Teacher> findBySpecializationContainingIgnoreCase(String q); List<Teacher> findByQualificationContainingIgnoreCase(String q); }
