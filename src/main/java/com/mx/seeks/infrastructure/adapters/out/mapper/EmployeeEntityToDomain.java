package com.mx.seeks.infrastructure.adapters.out.mapper;

import com.mx.seeks.domain.Employee;
import com.mx.seeks.domain.EmployeeStatus;
import com.mx.seeks.infrastructure.adapters.out.EmployeeEntity;
import jakarta.enterprise.context.ApplicationScoped;


import java.util.function.Function;

@ApplicationScoped
public class EmployeeEntityToDomain implements Function<EmployeeEntity, Employee> {
    @Override
    public Employee apply(EmployeeEntity employeeEntity) {
        return new Employee(
                employeeEntity.getId(),
                employeeEntity.getFirstName(),
                employeeEntity.getSecondName(),
                employeeEntity.getLastName(),
                employeeEntity.getSecondLastName(),
                employeeEntity.getAge(),
                employeeEntity.getGender(),
                employeeEntity.getBirthDate(),
                employeeEntity.getJobPosition(),
                employeeEntity.getHireDate(),
                EmployeeStatus.valueOf(employeeEntity.getStatus()),
                employeeEntity.getEmployeeNumber(), employeeEntity.getEmail(),
                employeeEntity.getSalary());

    }
}
