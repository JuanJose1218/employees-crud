package com.mx.seeks.application.port.in;


import com.mx.seeks.application.port.command.CreateEmployeeCommand;

public interface CreateEmployeeUseCase {
    CreateEmployeeResponse create(CreateEmployeeCommand employeeCommands);
}
