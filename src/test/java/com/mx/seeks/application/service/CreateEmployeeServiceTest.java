package com.mx.seeks.application.service;

import com.mx.seeks.application.port.command.CreateEmployeeCommand;
import com.mx.seeks.application.port.out.EmployeeRepository;
import com.mx.seeks.domain.exceptions.BusinessRuleException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CreateEmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;
    private CreateEmployeeService createEmployeeService;

    @BeforeEach
    void setUp() {
        createEmployeeService = new CreateEmployeeService(employeeRepository);
    }

    @Test
    void shouldCreateEmployeeWhenDataIsValid() {

        var mockEmployeesCommand =
                new CreateEmployeeCommand("Juan", "Carlos", "Pérez", "Gómez",
                        "M", LocalDate.of(1996, 5, 20),
                        "Java Developer", "algo@example.com", BigDecimal.TEN);


        doNothing().when(employeeRepository).save(any());

        var result = createEmployeeService.create(mockEmployeesCommand);

        assertEquals("guradado exitoso", result.getMessage());
        verify(employeeRepository, times(1)).save(any());

    }

    @Test
    void shouldCreateEmployeeWhenDataIsNotValid() {

        var mockEmployeesCommand =
                new CreateEmployeeCommand("Juan", "Carlos", "Pérez", "Gómez",
                        "M", LocalDate.of(2025, 5, 20),
                        "Java Developer", "algo@example.com", BigDecimal.TEN);


        var exception = assertThrows(BusinessRuleException.class, () -> {
            createEmployeeService.create(mockEmployeesCommand);
        });

        assertEquals("The employee contains invalid data.", exception.getMessage());
        verify(employeeRepository, never()).save(any());

    }

    @Test
    void shouldCreateEmployeeWhenDataIsNotValidSalary() {

        var mockEmployeesCommand =
                new CreateEmployeeCommand("Juan", "Carlos", "Pérez", "Gómez",
                        "M", LocalDate.of(2000, 5, 20),
                        "Java Developer", "algo@example.com", BigDecimal.ZERO);


        var exception = assertThrows(BusinessRuleException.class, () -> {
            createEmployeeService.create(mockEmployeesCommand);
        });

        assertEquals("salary must be greater than 0", exception.getMessage());
        verify(employeeRepository, never()).save(any());

    }
}
