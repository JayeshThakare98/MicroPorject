package edu.college.student.config;
import io.swagger.v3.oas.models.OpenAPI; import io.swagger.v3.oas.models.info.Info; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
@Configuration public class OpenApiConfig { @Bean public OpenAPI studentApi(){return new OpenAPI().info(new Info().title("College Student Service API").description("REST API for managing student data").version("1.0.0"));} }
