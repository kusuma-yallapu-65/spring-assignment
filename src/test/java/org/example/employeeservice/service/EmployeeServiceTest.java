package org.example.employeeservice.service;

import org.example.employeeservice.dto.EmployeeRequest;
import org.example.employeeservice.dto.EmployeeResponse;
import org.example.employeeservice.model.Employee;
import org.example.employeeservice.exception.EmployeeNotFoundException;
import org.example.employeeservice.repository.EmployeeRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    private EmployeeRequest request;

    @BeforeEach
    void setUp() {
        request = new EmployeeRequest(
                "Rahul",
                "rahul@example.com",
                "Engineering"
        );
    }

    @Test
    void shouldCreateEmployee() {

        when(employeeRepository.save(any(Employee.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        EmployeeResponse response =
                employeeService.createEmployee(request);

        assertEquals("Rahul", response.name());
        assertEquals("rahul@example.com", response.email());
        assertEquals("Engineering", response.department());

        verify(employeeRepository).save(any(Employee.class));
    }

    @Test
    void shouldReturnAllEmployees() {

        Employee employee =
                new Employee("Rahul", "rahul@example.com", "Engineering");

        employee.setId(1L);

        when(employeeRepository.findAll())
                .thenReturn(List.of(employee));

        List<EmployeeResponse> employees =
                employeeService.getAllEmployees();

        assertEquals(1, employees.size());
        assertEquals("Rahul", employees.get(0).name());

        verify(employeeRepository).findAll();
    }

    @Test
    void shouldReturnEmployeeById() {

        Employee employee =
                new Employee("Rahul", "rahul@example.com", "Engineering");

        employee.setId(1L);

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        EmployeeResponse response =
                employeeService.getEmployeeById(1L);

        assertEquals(1L, response.id());
        assertEquals("Rahul", response.name());
    }

    @Test
    void shouldThrowExceptionWhenEmployeeDoesNotExist() {

        when(employeeRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                EmployeeNotFoundException.class,
                () -> employeeService.getEmployeeById(100L)
        );
    }

    @Test
    void shouldUpdateEmployee() {

        Employee employee =
                new Employee("Rahul", "rahul@example.com", "Engineering");

        employee.setId(1L);

        EmployeeRequest updatedRequest = new EmployeeRequest(
                "Rahul Kumar",
                "rahul.kumar@example.com",
                "Platform Engineering"
        );

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        when(employeeRepository.save(any(Employee.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        EmployeeResponse response =
                employeeService.updateEmployee(1L, updatedRequest);

        assertEquals("Rahul Kumar", response.name());
        assertEquals("rahul.kumar@example.com", response.email());
        assertEquals("Platform Engineering", response.department());
    }

    @Test
    void shouldThrowExceptionWhenUpdatingMissingEmployee() {

        when(employeeRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                EmployeeNotFoundException.class,
                () -> employeeService.updateEmployee(100L, request)
        );

        verify(employeeRepository, never()).save(any(Employee.class));
    }

    @Test
    void shouldDeleteEmployee() {

        Employee employee =
                new Employee("Rahul", "rahul@example.com", "Engineering");

        employee.setId(1L);

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        employeeService.deleteEmployee(1L);

        verify(employeeRepository).delete(employee);
    }

    @Test
    void shouldThrowExceptionWhenDeletingMissingEmployee() {

        when(employeeRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                EmployeeNotFoundException.class,
                () -> employeeService.deleteEmployee(100L)
        );

        verify(employeeRepository, never()).delete(any(Employee.class));
    }
}