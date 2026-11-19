package edu.college.student.service;
import edu.college.student.service.impl.StudentServiceImpl; import edu.college.student.repository.StudentRepository; import edu.college.student.entity.Student; import edu.college.student.dto.StudentRequest; import edu.college.student.exception.DuplicateRecordException; import edu.college.student.client.DepartmentClient;  import org.junit.jupiter.api.*; import org.mockito.*; import java.util.*; import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;
class StudentServiceTest { @Mock StudentRepository repository; @Mock DepartmentClient client;  @InjectMocks StudentServiceImpl service;
 @BeforeEach void init(){MockitoAnnotations.initMocks(this);}
 @Test void createsRecord(){ StudentRequest request=new StudentRequest(); request.setEmail("ada@example.edu"); when(repository.existsByEmailIgnoreCase("ada@example.edu")).thenReturn(false); when(repository.save(any(Student.class))).thenAnswer(i->i.getArgument(0)); assertNotNull(service.create(request)); verify(repository).save(any(Student.class)); }
 @Test void rejectsDuplicate(){ StudentRequest request=new StudentRequest(); request.setEmail("ada@example.edu"); when(repository.existsByEmailIgnoreCase("ada@example.edu")).thenReturn(true); assertThrows(DuplicateRecordException.class,()->service.create(request)); verify(repository,never()).save(any(Student.class)); }
 @Test void missingRecordIsNotFound(){when(repository.findById(99L)).thenReturn(Optional.empty()); assertThrows(NoSuchElementException.class,()->service.get(99L));}
}
