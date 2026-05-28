package com.mx.seeks.infrastructure.adapters.in.rest.mappers;

import com.mx.seeks.application.port.command.CreateEmployeeCommand;
import com.mx.seeks.infrastructure.adapters.in.rest.dto.CreateEmployeeRequest;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.function.Function;

@ApplicationScoped
public class CreateEmployeeRequestToCommand implements Function<CreateEmployeeRequest, CreateEmployeeCommand> {
    @Override
    public CreateEmployeeCommand apply(CreateEmployeeRequest employeeRequest) {
        return
                new CreateEmployeeCommand(employeeRequest.getFirstName(),
                        employeeRequest.getSecondName(),
                        employeeRequest.getLastName(),
                        employeeRequest.getSecondLastName(),
                        employeeRequest.getGender(),
                        employeeRequest.getBirthDate(),
                        employeeRequest.getJobPosition(),
                        employeeRequest.getEmail(),
                        employeeRequest.getSalary());


    }
}
