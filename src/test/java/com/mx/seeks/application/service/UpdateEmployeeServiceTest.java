package com.mx.seeks.application.service;


import com.mx.seeks.application.port.command.UpdateEmployeeCommand;
import com.mx.seeks.application.port.out.EmployeeRepository;
import com.mx.seeks.domain.Employee;
import com.mx.seeks.domain.EmployeeStatus;
import com.mx.seeks.domain.exceptions.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UpdateEmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;
    private UpdateEmployeeService updateEmployeeService;

    @BeforeEach
    void setUp() {
        updateEmployeeService = new UpdateEmployeeService(employeeRepository);
    }

    @Test
    void shouldUpdateEmployee() {
        var employeeId = UUID.randomUUID();
        var employeeMock = new Employee(
                employeeId, "Juan", "Carlos", "Pérez", "Gómez",
                30, "M", LocalDate.of(1996, 5, 20),
                "Java Developer", LocalDateTime.now(), EmployeeStatus.ACTIVE, "001",
                "test@test.com", BigDecimal.TEN
        );
        var updateEmployeeCommandMock = new UpdateEmployeeCommand(
                "",
                "",
                BigDecimal.TEN
        );

        doNothing().when(employeeRepository).update(employeeMock);
        when(employeeRepository.getById(employeeId)).thenReturn(Optional.of(employeeMock));

        updateEmployeeService.updateById(employeeId, updateEmployeeCommandMock);


        verify(employeeRepository, times(1)).getById(employeeId);
        verify(employeeRepository, times(1)).update(employeeMock);

    }

    @Test
    void shouldUpdateEmployeeWhenEmployeeNotExist() {
        var nonExistentId = UUID.randomUUID();


        when(employeeRepository.getById(nonExistentId))
                .thenThrow(new EntityNotFoundException("Employee not found"));

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () -> {
            updateEmployeeService.updateById(nonExistentId, any());
        });


        assertEquals("Employee not found", exception.getMessage());

        verify(employeeRepository, times(1)).getById(nonExistentId);
        verifyNoMoreInteractions(employeeRepository);
    }

    @Test
    void shouldDeleteEmployeeWhenEmployeeExist() {
        var employeeId = UUID.randomUUID();
        var mockEmployee =
                new Employee(
                        employeeId, "Juan", "Carlos", "Pérez", "Gómez",
                        30, "M", LocalDate.of(1996, 5, 20),
                        "Java Developer", LocalDateTime.now(), EmployeeStatus.ACTIVE, "001",
                        "test@test.com", BigDecimal.TEN
                );

        when(employeeRepository.getById(employeeId)).thenReturn(Optional.of(mockEmployee));
        doNothing().when(employeeRepository).update(mockEmployee);

        updateEmployeeService.activeEmployee(employeeId);

        verify(employeeRepository, times(1)).getById(employeeId);
        verify(employeeRepository, times(1)).update(mockEmployee);
    }

    @Test
    void shouldDeleteEmployeeWhenEmployeeNotExist() {
        var nonExistentId = UUID.randomUUID();


        when(employeeRepository.getById(nonExistentId))
                .thenThrow(new EntityNotFoundException("Employee not found"));

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () -> {
            updateEmployeeService.activeEmployee(nonExistentId);
        });


        assertEquals("Employee not found", exception.getMessage());

        verify(employeeRepository, times(1)).getById(nonExistentId);
        verifyNoMoreInteractions(employeeRepository);
    }



}
