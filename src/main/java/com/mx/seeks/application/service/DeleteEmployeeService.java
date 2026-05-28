package com.mx.seeks.application.service;

import com.mx.seeks.application.port.in.DeleteEmployeesUseCase;
import com.mx.seeks.application.port.out.EmployeeRepository;
import com.mx.seeks.domain.exceptions.EntityNotFoundException;

import java.util.UUID;


public class DeleteEmployeeService implements DeleteEmployeesUseCase {

    private final EmployeeRepository employeeRepository;

    public DeleteEmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void deleteById(UUID id) {
       var employee =  employeeRepository.getById(id).orElseThrow(() -> new EntityNotFoundException("Employee with ID " + id + " not found"));
        employee.inactive();
        employeeRepository.deleteById(employee);

    }
}
