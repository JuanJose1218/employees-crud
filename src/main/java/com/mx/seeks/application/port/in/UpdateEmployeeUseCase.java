package com.mx.seeks.application.port.in;


import com.mx.seeks.application.port.command.UpdateEmployeeCommand;

import java.util.UUID;

public interface UpdateEmployeeUseCase {

    void updateById(UUID id, UpdateEmployeeCommand updateEmployeeRequest);
    void activeEmployee(UUID id);
}
