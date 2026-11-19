package edu.college.department.config;
import io.swagger.v3.oas.models.OpenAPI; import io.swagger.v3.oas.models.info.Info; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
@Configuration public class OpenApiConfig { @Bean public OpenAPI departmentApi(){return new OpenAPI().info(new Info().title("College Department Service API").description("REST API for managing department data").version("1.0.0"));} }
