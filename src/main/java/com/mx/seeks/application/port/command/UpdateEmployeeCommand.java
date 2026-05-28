package com.mx.seeks.application.port.command;


import java.math.BigDecimal;

public record UpdateEmployeeCommand(String jobPosition,
                                    String email,
                                    BigDecimal salary) {


}
