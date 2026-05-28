package com.mx.seeks.application.service;


import com.mx.seeks.application.port.command.CreateEmployeeCommand;
import com.mx.seeks.application.port.in.CreateEmployeeResponse;
import com.mx.seeks.application.port.in.CreateEmployeeUseCase;
import com.mx.seeks.application.port.out.EmployeeRepository;
import com.mx.seeks.domain.Employee;

public class CreateEmployeeService implements CreateEmployeeUseCase {

    private final EmployeeRepository employeeRepository;

    public CreateEmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public CreateEmployeeResponse create(CreateEmployeeCommand employeeCommands) {
        var employeeDomain = new Employee();
        var countEmployees = employeeRepository.getAll().size() + 1;
        var employeeNumber = String.format("EMP-%04d", countEmployees);
        employeeDomain.createEmployee(
                employeeCommands.firstName(),
                employeeCommands.secondName(),
                employeeCommands.lastName(),
                employeeCommands.secondLastName(),
                employeeCommands.gender(),
                employeeCommands.birthDate(),
                employeeCommands.jobPosition(),
                employeeNumber,
                employeeCommands.email(),
                employeeCommands.salary());
        employeeRepository.save(employeeDomain);
        return new CreateEmployeeResponse("guradado exitoso");
    }
}
