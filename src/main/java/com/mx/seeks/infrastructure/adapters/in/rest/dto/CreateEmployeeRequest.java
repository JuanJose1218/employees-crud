package com.mx.seeks.infrastructure.adapters.in.rest.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Schema(description = "Modelo de datos requerido para registrar un nuevo empleado")
public class CreateEmployeeRequest {
    @Schema(description = "Primer nombre del empleado", example = "Juan", required = true)
    @NotBlank(message = "name was not empty")
    private String firstName;
    @Schema(description = "Segundo nombre del empleado", example = "Juan", required = true)
    private String secondName;
    @Schema(description = "Primer apellido del empleado", example = "Perez", required = true)
    @NotBlank(message = "lastName was not empty")
    private String lastName;
    @Schema(description = "Segundo apellido del empleado", example = "Juan", required = true)
    private String secondLastName;
    @Schema(description = "Genero del empleado", example = "M", required = true)
    @NotBlank(message = "gender was not empty")
    private String gender;
    @Schema(description = "Fecha de nacimiento del empleado", example = "Juan", required = true)
    @JsonFormat(pattern = "dd-MM-yyyy")
    @NotNull(message = "The birth date cannot be null")
    private LocalDate birthDate;
    @NotBlank(message = "jobPosition was not empty")
    @Schema(description = "Puesto del empleado", example = "Dev", required = true)
    private String jobPosition;
    @Email
    @NotBlank(message = "email was not empty")
    @Schema(description = "email del empleado", example = "test@test.com", required = true)
    private String email;
    @NotNull(message = "salary was not empty")
    @Schema(description = "Salario del empleado", example = "10000", required = true)
    private BigDecimal salary;
}
