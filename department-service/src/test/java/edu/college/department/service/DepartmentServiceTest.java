package edu.college.department.service;
import edu.college.department.service.impl.DepartmentServiceImpl; import edu.college.department.repository.DepartmentRepository; import edu.college.department.entity.Department; import edu.college.department.dto.DepartmentRequest; import edu.college.department.exception.DuplicateRecordException;  import org.junit.jupiter.api.*; import org.mockito.*; import java.util.*; import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;
class DepartmentServiceTest { @Mock DepartmentRepository repository;  @InjectMocks DepartmentServiceImpl service;
 @BeforeEach void init(){MockitoAnnotations.initMocks(this);}
 @Test void createsRecord(){ DepartmentRequest request=new DepartmentRequest(); request.setDepartmentCode("CSE"); when(repository.existsByDepartmentCodeIgnoreCase("CSE")).thenReturn(false); when(repository.save(any(Department.class))).thenAnswer(i->i.getArgument(0)); assertNotNull(service.create(request)); verify(repository).save(any(Department.class)); }
 @Test void rejectsDuplicate(){ DepartmentRequest request=new DepartmentRequest(); request.setDepartmentCode("CSE"); when(repository.existsByDepartmentCodeIgnoreCase("CSE")).thenReturn(true); assertThrows(DuplicateRecordException.class,()->service.create(request)); verify(repository,never()).save(any(Department.class)); }
 @Test void missingRecordIsNotFound(){when(repository.findById(99L)).thenReturn(Optional.empty()); assertThrows(NoSuchElementException.class,()->service.get(99L));}
}
