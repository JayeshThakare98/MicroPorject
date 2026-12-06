package edu.college.teacher.service.impl;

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

import edu.college.teacher.dto.DepartmentSummary;
import edu.college.teacher.dto.TeacherDetailsResponse;
import edu.college.teacher.dto.TeacherRequest;
import edu.college.teacher.dto.TeacherResponse;
import edu.college.teacher.entity.Teacher;
import edu.college.teacher.exception.DepartmentNotFoundException;
import edu.college.teacher.repository.TeacherRepository;

@Service
public class TeacherServiceImpl {
	private static final Logger logger = LoggerFactory.getLogger(TeacherServiceImpl.class);
	private final TeacherRepository repo;
	private final edu.college.teacher.client.DepartmentClient departmentClient;

	public TeacherServiceImpl(TeacherRepository repo, edu.college.teacher.client.DepartmentClient departmentClient) {
		this.repo = repo;
		this.departmentClient = departmentClient;
	}

	private Teacher find(Long id) {
		return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Teacher not found with ID: " + id));
	}

	private boolean duplicate(TeacherRequest r, Long id) {
		return repo.existsByEmailIgnoreCaseAndIdNot(r.getEmail(), id);
	}

	// Persist a validated request after checking its unique business key.
	@Transactional
	public TeacherResponse create(TeacherRequest request) {
		logger.info("Creating teacher");
		if (repo.existsByEmailIgnoreCase(request.getEmail()))
			throw new edu.college.teacher.exception.DuplicateRecordException("Duplicate email");
		Teacher e = new Teacher();
		e.setFirstName(request.getFirstName());
		e.setLastName(request.getLastName());
		e.setEmail(request.getEmail());
		e.setPhoneNumber(request.getPhoneNumber());
		e.setGender(request.getGender());
		e.setQualification(request.getQualification());
		e.setSpecialization(request.getSpecialization());
		e.setExperienceYears(request.getExperienceYears());
		e.setJoiningDate(request.getJoiningDate());
		e.setDepartmentId(request.getDepartmentId());
		e.setStatus(request.getStatus());
		return TeacherResponse.from(repo.save(e));
	}

	// Read from this service database; department details are fetched separately.
	@Transactional(readOnly = true)
	public TeacherResponse get(Long id) {
		return TeacherResponse.from(find(id));
	}

	// Apply whitelisted filters and sort fields before returning a bounded page.
	@Transactional(readOnly = true)
	public List<TeacherResponse> list(String search, String q, Long departmentId, int page, int size, String sort,
			String direction) {
		if (page < 0 || size < 1 || size > 100)
			throw new IllegalArgumentException("Page must be nonnegative and size must be between 1 and 100");
		String allowed = "id,firstName,lastName,email,specialization,qualification,departmentId,status,createdAt";
		if (!Arrays.asList(allowed.split(",")).contains(sort))
			throw new IllegalArgumentException("Unsupported sort field: " + sort);
		if (!"asc".equalsIgnoreCase(direction) && !"desc".equalsIgnoreCase(direction))
			throw new IllegalArgumentException("Sort direction must be asc or desc");
		List<Teacher> found;
		if (q != null && !q.trim().isEmpty()) {
			if ("specialization".equals(search))
				found = repo.findBySpecializationContainingIgnoreCase(q);
			else if ("qualification".equals(search))
				found = repo.findByQualificationContainingIgnoreCase(q);
			else if ("firstName".equals(search))
				found = repo.findByFirstNameContainingIgnoreCase(q);
			else
				throw new IllegalArgumentException("Unsupported search field: " + search);
		} else if (departmentId != null)
			found = repo.findByDepartmentId(departmentId);
		else
			found = repo.findAll();
		Collections.sort(found, new Comparator<Teacher>() {
			public int compare(Teacher a, Teacher b) {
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
		List<TeacherResponse> result = new ArrayList<TeacherResponse>();
		for (int i = from; i < found.size() && i < from + size; i++)
			result.add(TeacherResponse.from(found.get(i)));
		return result;
	}

	private Object value(Teacher e, String name) {
		if ("id".equals(name))
			return e.getId();
		if ("firstName".equals(name))
			return e.getFirstName();
		if ("lastName".equals(name))
			return e.getLastName();
		if ("email".equals(name))
			return e.getEmail();
		if ("specialization".equals(name))
			return e.getSpecialization();
		if ("qualification".equals(name))
			return e.getQualification();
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
	public TeacherResponse update(Long id, TeacherRequest request) {
		Teacher e = find(id);
		if (duplicate(request, id))
			throw new edu.college.teacher.exception.DuplicateRecordException("Duplicate email");
		e.setFirstName(request.getFirstName());
		e.setLastName(request.getLastName());
		e.setEmail(request.getEmail());
		e.setPhoneNumber(request.getPhoneNumber());
		e.setGender(request.getGender());
		e.setQualification(request.getQualification());
		e.setSpecialization(request.getSpecialization());
		e.setExperienceYears(request.getExperienceYears());
		e.setJoiningDate(request.getJoiningDate());
		e.setDepartmentId(request.getDepartmentId());
		e.setStatus(request.getStatus());
		return TeacherResponse.from(repo.save(e));
	}

	@Transactional(readOnly = true)
	public TeacherDetailsResponse details(Long id) {
		Teacher e = find(id);
		TeacherDetailsResponse d = new TeacherDetailsResponse();
		d.setId(e.getId());
		d.setFirstName(e.getFirstName());
		d.setLastName(e.getLastName());
		d.setEmail(e.getEmail());
		d.setDepartmentId(e.getDepartmentId());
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
		logger.info("Deleted teacher ID: {}", id);
	}
}
