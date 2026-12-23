package org.example.employeeservice.dto;

public record EmployeeResponse(
        Long id,
        String name,
        String email,
        String department
) {
}