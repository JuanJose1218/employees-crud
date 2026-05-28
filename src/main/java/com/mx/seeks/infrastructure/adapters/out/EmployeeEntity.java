package com.mx.seeks.infrastructure.adapters.out;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;

import java.math.BigDecimal;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "app_employees")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EmployeeEntity {

    @Id
    @GeneratedValue(generator = "UUID")
    @JdbcTypeCode(Types.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "first_name")
    private String firstName;
    @Column(name = "second_name")
    private String secondName;
    @Column(name = "last_name")
    private String lastName;
    @Column(name = "second_last_name")
    private String secondLastName;
    private String gender;
    @Column(name = "birth_date")
    private LocalDate birthDate;
    @Column(name = "job_position")
    private String jobPosition;
    @Column(name = "email")
    private String email;
    @Column(name = "salary")
    private BigDecimal salary;


    private String status;

    private Integer age;
    @Column(name = "employee_number")
    private String employeeNumber;
    @Column(name = "hire_date")
    private LocalDateTime hireDate;
    @Column(name = "update_at")
    private LocalDateTime updateAt;

    /*creacion*/
    public EmployeeEntity(String firstName,
                          String secondName,
                          String lastName,
                          String secondLastName,
                          Integer age,
                          String gender,
                          LocalDate birthDate,
                          String jobPosition,
                          LocalDateTime hireDate,
                          String status,
                          String email,
                          BigDecimal salary,
                          String employeeNumber) {
        this.firstName = firstName;
        this.secondName = secondName;
        this.lastName = lastName;
        this.secondLastName = secondLastName;
        this.age = age;
        this.gender = gender;
        this.birthDate = birthDate;
        this.jobPosition = jobPosition;
        this.hireDate = hireDate;
        this.status = status;
        this.email = email;
        this.salary = salary;
        this.employeeNumber = employeeNumber;
    }
}
