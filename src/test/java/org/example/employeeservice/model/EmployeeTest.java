package org.example.employeeservice.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    @Test
    void shouldCreateEmployeeUsingDefaultConstructor() {

        Employee employee = new Employee();

        assertNotNull(employee);
    }

    @Test
    void shouldSetAndGetAllEmployeeFields() {

        Employee employee = new Employee();

        employee.setId(1L);
        employee.setName("Rahul");
        employee.setEmail("rahul@example.com");
        employee.setDepartment("Engineering");

        assertEquals(1L, employee.getId());
        assertEquals("Rahul", employee.getName());
        assertEquals("rahul@example.com", employee.getEmail());
        assertEquals("Engineering", employee.getDepartment());
    }

    @Test
    void shouldCreateEmployeeUsingParameterizedConstructor() {

        Employee employee = new Employee(
                "Priya",
                "priya@example.com",
                "HR"
        );

        assertEquals("Priya", employee.getName());
        assertEquals("priya@example.com", employee.getEmail());
        assertEquals("HR", employee.getDepartment());
    }
}