package com.mx.seeks.application.service;

import com.mx.seeks.application.port.command.UpdateEmployeeCommand;
import com.mx.seeks.application.port.in.UpdateEmployeeUseCase;
import com.mx.seeks.application.port.out.EmployeeRepository;
import com.mx.seeks.domain.exceptions.EntityNotFoundException;

import java.util.UUID;

public class UpdateEmployeeService implements UpdateEmployeeUseCase {

    private final EmployeeRepository employeeRepository;

    public UpdateEmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void updateById(UUID id, UpdateEmployeeCommand updateEmployeeRequest) {
        var employee = employeeRepository.getById(id).orElseThrow(() -> new EntityNotFoundException("Employee with ID " + id + " not found"));

        employee.updateInformation(
                id,
                updateEmployeeRequest.jobPosition(),
                updateEmployeeRequest.email(),
                updateEmployeeRequest.salary()
        );
        employeeRepository.update(employee);


    }

    @Override
    public void activeEmployee(UUID id) {
        var employee =  employeeRepository.getById(id).orElseThrow(() -> new EntityNotFoundException("Employee with ID " + id + " not found"));
        employee.active();
        employeeRepository.update(employee);
    }
}
