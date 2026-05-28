package com.mx.seeks.application.port.command;


import com.mx.seeks.domain.EmployeeStatus;

import java.time.LocalDate;

public record UpdateEmployeeCommand(String firstName,
                                    String secondName,
                                    String lastName,
                                    String secondLastName,
                                    String gender,
                                    LocalDate birthDate,
                                    String jobPosition,
                                    EmployeeStatus isActive) {


}
