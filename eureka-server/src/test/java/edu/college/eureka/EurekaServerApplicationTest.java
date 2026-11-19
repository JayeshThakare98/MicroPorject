package edu.college.eureka;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
class EurekaServerApplicationTest { @Test void applicationClassLoads() { assertNotNull(new EurekaServerApplication()); } }
