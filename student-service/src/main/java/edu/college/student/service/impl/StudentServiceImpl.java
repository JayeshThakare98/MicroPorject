package edu.college.student.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.college.student.dto.DepartmentSummary;
import edu.college.student.dto.StudentDetailsResponse;
import edu.college.student.dto.StudentRequest;
import edu.college.student.dto.StudentResponse;
import edu.college.student.entity.Student;
import edu.college.student.exception.DepartmentNotFoundException;
import edu.college.student.repository.StudentRepository;

@Service
public class StudentServiceImpl {
	private static final Logger logger = LoggerFactory.getLogger(StudentServiceImpl.class);
	private final StudentRepository repo;
	private final edu.college.student.client.DepartmentClient departmentClient;

	public StudentServiceImpl(StudentRepository repo, edu.college.student.client.DepartmentClient departmentClient) {
		this.repo = repo;
		this.departmentClient = departmentClient;
	}

	private Student find(Long id) {
		return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Student not found with ID: " + id));
	}

	private boolean duplicate(StudentRequest r, Long id) {
		return repo.existsByEmailIgnoreCaseAndIdNot(r.getEmail(), id);
	}

	// Persist a validated request after checking its unique business key.
	@Transactional
	public StudentResponse create(StudentRequest request) {
		logger.info("Creating student");
		if (repo.existsByEmailIgnoreCase(request.getEmail()))
			throw new edu.college.student.exception.DuplicateRecordException("Duplicate email");
		Student e = new Student();
		e.setFirstName(request.getFirstName());
		e.setLastName(request.getLastName());
		e.setEmail(request.getEmail());
		e.setPhoneNumber(request.getPhoneNumber());
		e.setGender(request.getGender());
		e.setDateOfBirth(request.getDateOfBirth());
		e.setAddress(request.getAddress());
		e.setCity(request.getCity());
		e.setState(request.getState());
		e.setCountry(request.getCountry());
		e.setPostalCode(request.getPostalCode());
		e.setAdmissionDate(request.getAdmissionDate());
		e.setCourse(request.getCourse());
		e.setDepartmentId(request.getDepartmentId());
		e.setStatus(request.getStatus());
		return StudentResponse.from(repo.save(e));
	}

	// Read from this service database; department details are fetched separately.
	@Transactional(readOnly = true)
	public StudentResponse get(Long id) {
		return StudentResponse.from(find(id));
	}

	// Apply whitelisted filters and sort fields before returning a bounded page.
	@Transactional(readOnly = true)
	public List<StudentResponse> list(String search, String q, Long departmentId, int page, int size, String sort,
			String direction) {
		if (page < 0 || size < 1 || size > 100)
			throw new IllegalArgumentException("Page must be nonnegative and size must be between 1 and 100");
		String allowed = "id,firstName,lastName,email,city,course,departmentId,status,createdAt";
		if (!Arrays.asList(allowed.split(",")).contains(sort))
			throw new IllegalArgumentException("Unsupported sort field: " + sort);
		if (!"asc".equalsIgnoreCase(direction) && !"desc".equalsIgnoreCase(direction))
			throw new IllegalArgumentException("Sort direction must be asc or desc");
		List<Student> found;
		if (q != null && !q.trim().isEmpty()) {
			if ("city".equals(search))
				found = repo.findByCityContainingIgnoreCase(q);
			else if ("course".equals(search))
				found = repo.findByCourseContainingIgnoreCase(q);
			else if ("firstName".equals(search))
				found = repo.findByFirstNameContainingIgnoreCase(q);
			else
				throw new IllegalArgumentException("Unsupported search field: " + search);
		} else if (departmentId != null)
			found = repo.findByDepartmentId(departmentId);
		else
			found = repo.findAll();
		Collections.sort(found, new Comparator<Student>() {
			public int compare(Student a, Student b) {
				Object x = value(a, sort), y = value(b, sort);
				int c;
				if (x == null)
					c = y == null ? 0 : -1;
				else if (y == null)
					c = 1;
				else if (x instanceof Comparable)
					c = ((Comparable) x).compareTo(y);
				else
					c = x.toString().compareToIgnoreCase(y.toString());
				return "desc".equalsIgnoreCase(direction) ? -c : c;
			}
		});
		int from = page * size;
		List<StudentResponse> result = new ArrayList<StudentResponse>();
		for (int i = from; i < found.size() && i < from + size; i++)
			result.add(StudentResponse.from(found.get(i)));
		return result;
	}

	private Object value(Student e, String name) {
		if ("id".equals(name))
			return e.getId();
		if ("firstName".equals(name))
			return e.getFirstName();
		if ("lastName".equals(name))
			return e.getLastName();
		if ("email".equals(name))
			return e.getEmail();
		if ("city".equals(name))
			return e.getCity();
		if ("course".equals(name))
			return e.getCourse();
		if ("departmentId".equals(name))
			return e.getDepartmentId();
		if ("status".equals(name))
			return e.getStatus();
		if ("createdAt".equals(name))
			return e.getCreatedAt();
		return null;
	}

	// Replace the editable fields while preserving the database identity.
	@Transactional
	public StudentResponse update(Long id, StudentRequest request) {
		Student e = find(id);
		if (duplicate(request, id))
			throw new edu.college.student.exception.DuplicateRecordException("Duplicate email");
		e.setFirstName(request.getFirstName());
		e.setLastName(request.getLastName());
		e.setEmail(request.getEmail());
		e.setPhoneNumber(request.getPhoneNumber());
		e.setGender(request.getGender());
		e.setDateOfBirth(request.getDateOfBirth());
		e.setAddress(request.getAddress());
		e.setCity(request.getCity());
		e.setState(request.getState());
		e.setCountry(request.getCountry());
		e.setPostalCode(request.getPostalCode());
		e.setAdmissionDate(request.getAdmissionDate());
		e.setCourse(request.getCourse());
		e.setDepartmentId(request.getDepartmentId());
		e.setStatus(request.getStatus());
		return StudentResponse.from(repo.save(e));
	}

	@Transactional(readOnly = true)
	public StudentDetailsResponse details(Long id) {
		Student e = find(id);
		StudentDetailsResponse d = new StudentDetailsResponse();
		d.setId(e.getId());
		d.setFirstName(e.getFirstName());
		d.setLastName(e.getLastName());
		d.setEmail(e.getEmail());
		d.setDepartmentId(e.getDepartmentId());
		d.setCourse(e.getCourse());
		if (e.getDepartmentId() != null) {
			try {
				DepartmentSummary dep = departmentClient.getDepartment(e.getDepartmentId());
				if (dep != null) {
					d.setDepartmentName(dep.getDepartmentName());
					d.setDepartmentCode(dep.getDepartmentCode());
					d.setDepartmentAvailable(true);
				}
			} catch (DepartmentNotFoundException ex) {
				logger.warn("Department not found: {}", e.getDepartmentId());
			}
		}
		return d;
	}

	// Delete only after confirming the record exists locally.
	@Transactional
	public void delete(Long id) {
		repo.delete(find(id));
		logger.info("Deleted student ID: {}", id);
	}
}
