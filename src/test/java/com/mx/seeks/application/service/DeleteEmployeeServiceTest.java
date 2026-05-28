package com.mx.seeks.application.service;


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
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DeleteEmployeeServiceTest {
    @Mock
    private EmployeeRepository employeeRepository;
    private DeleteEmployeeService deleteEmployeeService;

    @BeforeEach
    void setUp() {
        deleteEmployeeService = new DeleteEmployeeService(employeeRepository);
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
        doNothing().when(employeeRepository).deleteById(mockEmployee);

        deleteEmployeeService.deleteById(employeeId);

        verify(employeeRepository, times(1)).getById(employeeId);
        verify(employeeRepository, times(1)).deleteById(mockEmployee);
    }

    @Test
    void shouldDeleteEmployeeWhenEmployeeNotExist() {
        var nonExistentId = UUID.randomUUID();


        when(employeeRepository.getById(nonExistentId))
                .thenThrow(new EntityNotFoundException("Employee not found"));

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () -> {
            deleteEmployeeService.deleteById(nonExistentId);
        });


        assertEquals("Employee not found", exception.getMessage());

        verify(employeeRepository, times(1)).getById(nonExistentId);
        verifyNoMoreInteractions(employeeRepository);
    }

}
