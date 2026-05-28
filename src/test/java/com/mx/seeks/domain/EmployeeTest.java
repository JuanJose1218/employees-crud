package com.mx.seeks.domain;


import com.mx.seeks.domain.exceptions.BusinessRuleException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeTest {
    @Test
    void shouldCreateEmployeeWhenAgeIsLegal() {
        var employeeId = UUID.randomUUID();
        Employee employee = new Employee(
                employeeId, "Juan", "Carlos", "Pérez", "Gómez",
                30, "M", LocalDate.of(1996, 5, 20),
                "Java Developer", LocalDateTime.now(), EmployeeStatus.ACTIVE, "001",
                "test@test.com", BigDecimal.TEN
        );


        assertNotNull(employee);
        assertEquals("Juan", employee.getFirstName());
    }

    @Test
    void shouldThrowExceptionWhenEmployeeIsUnderage() {

        var exception = assertThrows(BusinessRuleException.class, () -> {
            new Employee().createEmployee("Juan", "Carlos", "Pérez", "Gómez",
                    "M", LocalDate.of(2020, 5, 20), "Java Developer", "30",
                    "test@test.com", BigDecimal.TEN);
        });

        assertEquals("The employee contains invalid data.", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenEmployeeIsUpdate() {
        var employeeId = UUID.randomUUID();
        var exception = assertThrows(BusinessRuleException.class, () -> {
            new Employee().updateInformation(employeeId, "Java Developer", "test@test.com", BigDecimal.ZERO);;
        });

        assertEquals("salary must be greater than 0", exception.getMessage());
    }
}
