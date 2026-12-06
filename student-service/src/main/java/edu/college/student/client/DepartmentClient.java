package edu.college.student.client;

import edu.college.student.dto.DepartmentSummary;
import edu.college.student.exception.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.*;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.*;

@Component
public class DepartmentClient {
	private static final Logger logger = LoggerFactory.getLogger(DepartmentClient.class);
	private final RestTemplate restTemplate;

	public DepartmentClient(RestTemplate restTemplate) {
		this.restTemplate = restTemplate;
	}

	@CircuitBreaker(name = "departmentService", fallbackMethod = "fallback")
	public DepartmentSummary getDepartment(Long id) {
		logger.info("Requesting department ID {} from Department Service", id);
		try {
			return restTemplate.getForObject("http://department-service/api/departments/{id}", DepartmentSummary.class,
					id);
		} catch (HttpClientErrorException.NotFound e) {
			throw new DepartmentNotFoundException(id);
		} catch (ResourceAccessException e) {
			logger.warn("Department Service is unavailable");
			throw new RemoteServiceUnavailableException("Department Service is unavailable", e);
		} catch (HttpServerErrorException e) {
			throw new RemoteServiceUnavailableException("Department Service returned an error", e);
		}
	}

	public DepartmentSummary fallback(Long id, Throwable error) {
		if (error instanceof DepartmentNotFoundException)
			throw (DepartmentNotFoundException) error;
		logger.warn("Department lookup fallback for ID {}: {}", id, error.toString());
		return null;
	}
}
