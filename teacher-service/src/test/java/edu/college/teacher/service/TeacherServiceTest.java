package edu.college.teacher.service;
import edu.college.teacher.service.impl.TeacherServiceImpl; import edu.college.teacher.repository.TeacherRepository; import edu.college.teacher.entity.Teacher; import edu.college.teacher.dto.TeacherRequest; import edu.college.teacher.exception.DuplicateRecordException; import edu.college.teacher.client.DepartmentClient;  import org.junit.jupiter.api.*; import org.mockito.*; import java.util.*; import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;
class TeacherServiceTest { @Mock TeacherRepository repository; @Mock DepartmentClient client;  @InjectMocks TeacherServiceImpl service;
 @BeforeEach void init(){MockitoAnnotations.initMocks(this);}
 @Test void createsRecord(){ TeacherRequest request=new TeacherRequest(); request.setEmail("grace@example.edu"); when(repository.existsByEmailIgnoreCase("grace@example.edu")).thenReturn(false); when(repository.save(any(Teacher.class))).thenAnswer(i->i.getArgument(0)); assertNotNull(service.create(request)); verify(repository).save(any(Teacher.class)); }
 @Test void rejectsDuplicate(){ TeacherRequest request=new TeacherRequest(); request.setEmail("grace@example.edu"); when(repository.existsByEmailIgnoreCase("grace@example.edu")).thenReturn(true); assertThrows(DuplicateRecordException.class,()->service.create(request)); verify(repository,never()).save(any(Teacher.class)); }
 @Test void missingRecordIsNotFound(){when(repository.findById(99L)).thenReturn(Optional.empty()); assertThrows(NoSuchElementException.class,()->service.get(99L));}
}
