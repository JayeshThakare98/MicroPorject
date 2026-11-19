package edu.college.student.controller;
import edu.college.student.dto.*; import edu.college.student.service.impl.StudentServiceImpl;
import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest; import org.springframework.boot.test.mock.mockito.MockBean; import org.springframework.test.web.servlet.MockMvc; import java.util.Collections;
import static org.mockito.ArgumentMatchers.*; import static org.mockito.Mockito.*; import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*; import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(StudentController.class)
class StudentControllerTest { @Autowired private MockMvc mvc; @MockBean private StudentServiceImpl service; @MockBean private edu.college.student.client.DepartmentClient client; 
 private StudentResponse response(){StudentResponse value=new StudentResponse();value.setId(7L);return value;}
 @Test void createsWith201() throws Exception {when(service.create(any(StudentRequest.class))).thenReturn(response());mvc.perform(post("/api/students").contentType("application/json").content("{\"firstName\":\"Ada\",\"lastName\":\"Lovelace\",\"email\":\"ada@example.edu\",\"course\":\"Computing\",\"status\":\"ACTIVE\"}")).andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(7));}
 @Test void rejectsInvalidRequestWith400() throws Exception {mvc.perform(post("/api/students").contentType("application/json").content("{}")).andExpect(status().isBadRequest());}
 @Test void readsRecordWith200() throws Exception {when(service.get(7L)).thenReturn(response());mvc.perform(get("/api/students/7")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(7));}
 @Test void listsRecordsWith200() throws Exception {when(service.list(any(),any(),any(),anyInt(),anyInt(),anyString(),anyString())).thenReturn(Collections.<StudentResponse>emptyList());mvc.perform(get("/api/students")).andExpect(status().isOk()).andExpect(content().json("[]"));}
 @Test void deletesWith204() throws Exception {doNothing().when(service).delete(7L);mvc.perform(delete("/api/students/7")).andExpect(status().isNoContent());}
 @Test void updatesWith200() throws Exception {when(service.update(eq(7L),any(StudentRequest.class))).thenReturn(response());mvc.perform(put("/api/students/7").contentType("application/json").content("{\"firstName\":\"Ada\",\"lastName\":\"Lovelace\",\"email\":\"ada@example.edu\",\"course\":\"Computing\",\"status\":\"ACTIVE\"}")).andExpect(status().isOk());}
 @Test void loadsDetailsWith200() throws Exception {when(service.details(7L)).thenReturn(new StudentDetailsResponse());mvc.perform(get("/api/students/7/details")).andExpect(status().isOk());}
}
