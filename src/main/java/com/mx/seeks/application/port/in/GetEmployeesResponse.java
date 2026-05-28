package com.mx.seeks.application.port.in;


import com.mx.seeks.domain.Employee;
import com.mx.seeks.domain.EmployeeStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;


public record GetEmployeesResponse(
        UUID id,
        String firstName,
        String secondName,
        String lastName,
        String secondLastName,
        Integer age, String gender,
        LocalDate birthDate,
        String jobPosition,
        LocalDateTime createdAt,
        EmployeeStatus status) {

    public GetEmployeesResponse(Employee employee) {
        this(
                employee.getId(),
                employee.getFirstName(),
                employee.getSecondName(),
                employee.getLastName(),
                employee.getSecondLastName(),
                employee.getAge(),
                employee.getGender(),
                employee.getBirthDate(),
                employee.getJobPosition(),
                employee.getHireDate(),
                employee.getStatus()
        );
    }

}
