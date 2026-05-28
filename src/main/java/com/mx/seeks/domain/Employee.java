package com.mx.seeks.domain;


import com.mx.seeks.domain.exceptions.BusinessRuleException;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.UUID;

@Getter

@NoArgsConstructor
@EqualsAndHashCode
public class Employee {
    private static final int MINIMUM_AGE = 18;
    private UUID id;
    private String firstName;
    private String secondName;
    private String lastName;
    private String secondLastName;
    private String employeeNumber;

    private Integer age;
    private String gender;
    private LocalDate birthDate;
    private String jobPosition;
    private LocalDateTime hireDate;
    private EmployeeStatus status;
    private String email;
    private BigDecimal salary;
    private LocalDateTime updateAt;

    /*Constructor para craacion de empleado
     * */
    public void createEmployee(String firstName,
                               String secondName,
                               String lastName,
                               String secondLastName,
                               String gender,
                               LocalDate birthDate,
                               String jobPosition,
                               String employeeNumber,
                               String email,
                               BigDecimal salary) {
        var age = calculateAge(birthDate);
        if (age < MINIMUM_AGE) {
            throw new BusinessRuleException("The employee contains invalid data.");
        }
        validateSalary(salary);
        this.salary = salary;
        this.age = age;
        this.email = email;
        this.firstName = firstName;
        this.secondName = secondName;
        this.lastName = lastName;
        this.secondLastName = secondLastName;
        this.gender = gender;
        this.birthDate = birthDate;
        this.jobPosition = jobPosition;
        this.employeeNumber = employeeNumber;
        this.hireDate = LocalDateTime.now();
        this.status = EmployeeStatus.ACTIVE;


    }

    public Employee(UUID id,
                    String firstName,
                    String secondName,
                    String lastName,
                    String secondLastName,
                    Integer age,
                    String gender,
                    LocalDate birthDate,
                    String jobPosition,
                    LocalDateTime createdAt,
                    EmployeeStatus status,
                    String employeeNumber,
                    String email,
                    BigDecimal salary) {
        this.id = id;
        this.firstName = firstName;
        this.secondName = secondName;
        this.lastName = lastName;
        this.secondLastName = secondLastName;
        this.age = age;
        this.gender = gender;
        this.birthDate = birthDate;
        this.jobPosition = jobPosition;
        this.hireDate = createdAt;
        this.status = status;
        this.employeeNumber = employeeNumber;
        this.email = email;
        this.salary = salary;

    }


    public void updateInformation(UUID id,
                                  String jobPosition,
                                  String email,
                                  BigDecimal salary) {
        if (jobPosition == null && email == null && salary == null) {
            throw new BusinessRuleException("Employee cannot be null");

        }
        validateSalary(salary);
        this.id = id;
        this.salary = salary;
        if (StringUtils.isNotBlank(jobPosition)) {
            this.jobPosition = jobPosition;
        }
        if (StringUtils.isNotBlank(email)) {
            this.email = email;
        }
        this.updateAt = LocalDateTime.now();


    }

    public static void validateSalary(BigDecimal salary) {
        if (salary == null || salary.equals(BigDecimal.ZERO)) {
            throw new BusinessRuleException("salary must be greater than 0");
        }

    }


    public static int calculateAge(LocalDate birthDate) {
        var today = LocalDate.now();
        var period = Period.between(birthDate, today);
        return period.getYears();
    }

    public void inactive() {
        this.status = EmployeeStatus.INACTIVE;
        this.updateAt = LocalDateTime.now();
    }

    public void active() {
        this.status = EmployeeStatus.ACTIVE;
        this.updateAt = LocalDateTime.now();
    }


}
