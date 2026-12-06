package edu.college.department.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import edu.college.department.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
	List<Department> findByDepartmentNameContainingIgnoreCase(String q);

	List<Department> findByDepartmentCodeContainingIgnoreCase(String q);

	List<Department> findByLocationContainingIgnoreCase(String q);

	boolean existsByDepartmentCodeIgnoreCase(String code);

	boolean existsByDepartmentCodeIgnoreCaseAndIdNot(String code, Long id);
}
