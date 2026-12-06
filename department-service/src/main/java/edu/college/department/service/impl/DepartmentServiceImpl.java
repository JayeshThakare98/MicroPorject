package edu.college.department.service.impl;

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

import edu.college.department.dto.DepartmentRequest;
import edu.college.department.dto.DepartmentResponse;
import edu.college.department.entity.Department;
import edu.college.department.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl {
	private static final Logger logger = LoggerFactory.getLogger(DepartmentServiceImpl.class);
	private final DepartmentRepository repo;

	public DepartmentServiceImpl(DepartmentRepository repo) {
		this.repo = repo;
	}

	private Department find(Long id) {
		return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Department not found with ID: " + id));
	}

	private boolean duplicate(DepartmentRequest r, Long id) {
		return repo.existsByDepartmentCodeIgnoreCaseAndIdNot(r.getDepartmentCode(), id);
	}

	// Persist a validated request after checking its unique business key.
	@Transactional
	public DepartmentResponse create(DepartmentRequest request) {
		logger.info("Creating department");
		if (repo.existsByDepartmentCodeIgnoreCase(request.getDepartmentCode()))
			throw new edu.college.department.exception.DuplicateRecordException("Duplicate department code");
		Department e = new Department();
		e.setDepartmentName(request.getDepartmentName());
		e.setDepartmentCode(request.getDepartmentCode());
		e.setDescription(request.getDescription());
		e.setLocation(request.getLocation());
		e.setContactEmail(request.getContactEmail());
		e.setStatus(request.getStatus());
		return DepartmentResponse.from(repo.save(e));
	}

	// Read the requested department from its owning database.
	@Transactional(readOnly = true)
	public DepartmentResponse get(Long id) {
		return DepartmentResponse.from(find(id));
	}

	// Apply whitelisted filters and sort fields before returning a bounded page.
	@Transactional(readOnly = true)
	public List<DepartmentResponse> list(String search, String q, int page, int size, String sort, String direction) {
		if (page < 0 || size < 1 || size > 100)
			throw new IllegalArgumentException("Page must be nonnegative and size must be between 1 and 100");
		String allowed = "id,departmentName,departmentCode,location,status,createdAt,updatedAt";
		if (!Arrays.asList(allowed.split(",")).contains(sort))
			throw new IllegalArgumentException("Unsupported sort field: " + sort);
		if (!"asc".equalsIgnoreCase(direction) && !"desc".equalsIgnoreCase(direction))
			throw new IllegalArgumentException("Sort direction must be asc or desc");
		List<Department> found;
		if (q != null && !q.trim().isEmpty()) {
			if ("departmentName".equals(search))
				found = repo.findByDepartmentNameContainingIgnoreCase(q);
			else if ("departmentCode".equals(search))
				found = repo.findByDepartmentCodeContainingIgnoreCase(q);
			else if ("location".equals(search))
				found = repo.findByLocationContainingIgnoreCase(q);
			else
				throw new IllegalArgumentException("Unsupported search field: " + search);
		} else
			found = repo.findAll();
		Collections.sort(found, new Comparator<Department>() {
			public int compare(Department a, Department b) {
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
		List<DepartmentResponse> result = new ArrayList<DepartmentResponse>();
		for (int i = from; i < found.size() && i < from + size; i++)
			result.add(DepartmentResponse.from(found.get(i)));
		return result;
	}

	private Object value(Department e, String name) {
		if ("id".equals(name))
			return e.getId();
		if ("departmentName".equals(name))
			return e.getDepartmentName();
		if ("departmentCode".equals(name))
			return e.getDepartmentCode();
		if ("location".equals(name))
			return e.getLocation();
		if ("status".equals(name))
			return e.getStatus();
		if ("createdAt".equals(name))
			return e.getCreatedAt();
		if ("updatedAt".equals(name))
			return e.getUpdatedAt();
		return null;
	}

	// Replace editable details while preserving the generated identity.
	@Transactional
	public DepartmentResponse update(Long id, DepartmentRequest request) {
		Department e = find(id);
		if (duplicate(request, id))
			throw new edu.college.department.exception.DuplicateRecordException("Duplicate department code");
		e.setDepartmentName(request.getDepartmentName());
		e.setDepartmentCode(request.getDepartmentCode());
		e.setDescription(request.getDescription());
		e.setLocation(request.getLocation());
		e.setContactEmail(request.getContactEmail());
		e.setStatus(request.getStatus());
		return DepartmentResponse.from(repo.save(e));
	}

	// Delete only after confirming the record exists locally.
	@Transactional
	public void delete(Long id) {
		repo.delete(find(id));
		logger.info("Deleted department ID: {}", id);
	}
}
