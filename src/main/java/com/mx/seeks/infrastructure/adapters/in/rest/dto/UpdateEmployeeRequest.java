package com.mx.seeks.infrastructure.adapters.in.rest.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Schema(description = "Modelo de datos requerido para actualizar un empleado existente")
public class UpdateEmployeeRequest {

    @Schema(description = "Puesto del empleado", example = "Dev")
    private String jobPosition;
    @Email
    @NotBlank(message = "email was not empty")
    @Schema(description = "email del empleado", example = "test@test.com", required = true)
    private String email;
    @NotNull(message = "salary was not empty")
    @Schema(description = "Salario del empleado", example = "10000", required = true)
    private BigDecimal salary;
}
