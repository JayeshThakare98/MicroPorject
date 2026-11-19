package edu.college.department.controller;
import edu.college.department.dto.*; import edu.college.department.service.impl.DepartmentServiceImpl;
import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest; import org.springframework.boot.test.mock.mockito.MockBean; import org.springframework.test.web.servlet.MockMvc; import java.util.Collections;
import static org.mockito.ArgumentMatchers.*; import static org.mockito.Mockito.*; import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*; import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(DepartmentController.class)
class DepartmentControllerTest { @Autowired private MockMvc mvc; @MockBean private DepartmentServiceImpl service; 
 private DepartmentResponse response(){DepartmentResponse value=new DepartmentResponse();value.setId(7L);return value;}
 @Test void createsWith201() throws Exception {when(service.create(any(DepartmentRequest.class))).thenReturn(response());mvc.perform(post("/api/departments").contentType("application/json").content("{\"departmentName\":\"Computer Science\",\"departmentCode\":\"CSE\",\"status\":\"ACTIVE\"}")).andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(7));}
 @Test void rejectsInvalidRequestWith400() throws Exception {mvc.perform(post("/api/departments").contentType("application/json").content("{}")).andExpect(status().isBadRequest());}
 @Test void readsRecordWith200() throws Exception {when(service.get(7L)).thenReturn(response());mvc.perform(get("/api/departments/7")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(7));}
 @Test void listsRecordsWith200() throws Exception {when(service.list(any(),any(),anyInt(),anyInt(),anyString(),anyString())).thenReturn(Collections.<DepartmentResponse>emptyList());mvc.perform(get("/api/departments")).andExpect(status().isOk()).andExpect(content().json("[]"));}
 @Test void deletesWith204() throws Exception {doNothing().when(service).delete(7L);mvc.perform(delete("/api/departments/7")).andExpect(status().isNoContent());}
 @Test void updatesWith200() throws Exception {when(service.update(eq(7L),any(DepartmentRequest.class))).thenReturn(response());mvc.perform(put("/api/departments/7").contentType("application/json").content("{\"departmentName\":\"Computer Science\",\"departmentCode\":\"CSE\",\"status\":\"ACTIVE\"}")).andExpect(status().isOk());}
}
