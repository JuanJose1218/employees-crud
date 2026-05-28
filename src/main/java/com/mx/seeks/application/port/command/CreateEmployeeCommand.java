package com.mx.seeks.application.port.command;


import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateEmployeeCommand(String firstName,
                                    String secondName,
                                    String lastName,
                                    String secondLastName,
                                    String gender,
                                    LocalDate birthDate,
                                    String jobPosition,
                                    String email,
                                    BigDecimal salary) {
}
