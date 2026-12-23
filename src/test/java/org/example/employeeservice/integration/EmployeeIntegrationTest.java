package org.example.employeeservice.integration;

import org.example.employeeservice.model.Employee;
import org.example.employeeservice.repository.EmployeeRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class EmployeeIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EmployeeRepository employeeRepository;

    @BeforeEach
    void cleanDatabase() {
        employeeRepository.deleteAll();
    }

    @Test
    void shouldCreateEmployee() throws Exception {

        String request = """
                {
                    "name": "Rahul",
                    "email": "rahul@example.com",
                    "department": "Engineering"
                }
                """;

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Rahul"))
                .andExpect(jsonPath("$.email")
                        .value("rahul@example.com"));

        org.junit.jupiter.api.Assertions.assertEquals(
                1,
                employeeRepository.count()
        );
    }

    @Test
    void shouldReturnAllEmployees() throws Exception {

        employeeRepository.save(
                new Employee(
                        "Rahul",
                        "rahul@example.com",
                        "Engineering"
                )
        );

        employeeRepository.save(
                new Employee(
                        "Priya",
                        "priya@example.com",
                        "HR"
                )
        );

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void shouldReturnEmployeeById() throws Exception {

        Employee employee = employeeRepository.save(
                new Employee(
                        "Rahul",
                        "rahul@example.com",
                        "Engineering"
                )
        );

        mockMvc.perform(get("/api/employees/" + employee.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Rahul"));
    }

    @Test
    void shouldUpdateEmployee() throws Exception {

        Employee employee = employeeRepository.save(
                new Employee(
                        "Rahul",
                        "rahul@example.com",
                        "Engineering"
                )
        );

        String request = """
                {
                    "name": "Rahul Kumar",
                    "email": "rahul.kumar@example.com",
                    "department": "Platform Engineering"
                }
                """;

        mockMvc.perform(put("/api/employees/" + employee.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Rahul Kumar"))
                .andExpect(jsonPath("$.department")
                        .value("Platform Engineering"));
    }

    @Test
    void shouldDeleteEmployee() throws Exception {

        Employee employee = employeeRepository.save(
                new Employee(
                        "Rahul",
                        "rahul@example.com",
                        "Engineering"
                )
        );

        mockMvc.perform(delete("/api/employees/" + employee.getId()))
                .andExpect(status().isNoContent());

        org.junit.jupiter.api.Assertions.assertEquals(
                0,
                employeeRepository.count()
        );
    }

    @Test
    void shouldReturnNotFoundForMissingEmployee() throws Exception {

        mockMvc.perform(get("/api/employees/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error")
                        .value("Employee not found with ID: 999"));
    }

    @Test
    void shouldReturnBadRequestForInvalidEmployee() throws Exception {

        String invalidRequest = """
                {
                    "name": "",
                    "email": "invalid-email",
                    "department": ""
                }
                """;

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidRequest))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error")
                        .value("Invalid employee request"));
    }
}