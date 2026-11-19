package edu.college.teacher.controller;
import edu.college.teacher.dto.*; import edu.college.teacher.service.impl.TeacherServiceImpl;
import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest; import org.springframework.boot.test.mock.mockito.MockBean; import org.springframework.test.web.servlet.MockMvc; import java.util.Collections;
import static org.mockito.ArgumentMatchers.*; import static org.mockito.Mockito.*; import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*; import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(TeacherController.class)
class TeacherControllerTest { @Autowired private MockMvc mvc; @MockBean private TeacherServiceImpl service; @MockBean private edu.college.teacher.client.DepartmentClient client; 
 private TeacherResponse response(){TeacherResponse value=new TeacherResponse();value.setId(7L);return value;}
 @Test void createsWith201() throws Exception {when(service.create(any(TeacherRequest.class))).thenReturn(response());mvc.perform(post("/api/teachers").contentType("application/json").content("{\"firstName\":\"Grace\",\"lastName\":\"Hopper\",\"email\":\"grace@example.edu\",\"qualification\":\"MSc\",\"status\":\"ACTIVE\"}")).andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(7));}
 @Test void rejectsInvalidRequestWith400() throws Exception {mvc.perform(post("/api/teachers").contentType("application/json").content("{}")).andExpect(status().isBadRequest());}
 @Test void readsRecordWith200() throws Exception {when(service.get(7L)).thenReturn(response());mvc.perform(get("/api/teachers/7")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(7));}
 @Test void listsRecordsWith200() throws Exception {when(service.list(any(),any(),any(),anyInt(),anyInt(),anyString(),anyString())).thenReturn(Collections.<TeacherResponse>emptyList());mvc.perform(get("/api/teachers")).andExpect(status().isOk()).andExpect(content().json("[]"));}
 @Test void deletesWith204() throws Exception {doNothing().when(service).delete(7L);mvc.perform(delete("/api/teachers/7")).andExpect(status().isNoContent());}
 @Test void updatesWith200() throws Exception {when(service.update(eq(7L),any(TeacherRequest.class))).thenReturn(response());mvc.perform(put("/api/teachers/7").contentType("application/json").content("{\"firstName\":\"Grace\",\"lastName\":\"Hopper\",\"email\":\"grace@example.edu\",\"qualification\":\"MSc\",\"status\":\"ACTIVE\"}")).andExpect(status().isOk());}
 @Test void loadsDetailsWith200() throws Exception {when(service.details(7L)).thenReturn(new TeacherDetailsResponse());mvc.perform(get("/api/teachers/7/details")).andExpect(status().isOk());}
}
