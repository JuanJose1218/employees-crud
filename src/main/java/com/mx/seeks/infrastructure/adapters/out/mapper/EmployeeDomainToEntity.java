package com.mx.seeks.infrastructure.adapters.out.mapper;

import com.mx.seeks.domain.Employee;
import com.mx.seeks.infrastructure.adapters.out.EmployeeEntity;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.function.Function;

@ApplicationScoped
public class EmployeeDomainToEntity implements Function<Employee, EmployeeEntity> {
    @Override
    public EmployeeEntity apply(Employee employeeDomain) {
        return new EmployeeEntity(
                // employeeDomain.getId(),
                employeeDomain.getFirstName(),
                employeeDomain.getSecondName(),
                employeeDomain.getLastName(),
                employeeDomain.getSecondLastName(),
                employeeDomain.getAge(),
                employeeDomain.getGender(),
                employeeDomain.getBirthDate(),
                employeeDomain.getJobPosition(),
                employeeDomain.getHireDate(),
                employeeDomain.getStatus().name(),
                employeeDomain.getEmail(),
                employeeDomain.getSalary(),
                employeeDomain.getEmployeeNumber()
        );
    }
}
