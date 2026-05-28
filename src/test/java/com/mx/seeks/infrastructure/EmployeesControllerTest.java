package com.mx.seeks.infrastructure;

import com.mx.seeks.application.port.in.*;
import com.mx.seeks.domain.Employee;
import com.mx.seeks.domain.EmployeeStatus;
import com.mx.seeks.domain.exceptions.EntityNotFoundException;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import jakarta.validation.ConstraintViolationException;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@QuarkusTest
public class EmployeesControllerTest {

    @InjectMock
    CreateEmployeeUseCase createEmployeeUseCase;
    @InjectMock
    GetEmployeesUseCase getEmployeesUseCase;
    @InjectMock
    DeleteEmployeesUseCase deleteEmployeesUseCase;

    @InjectMock
    UpdateEmployeeUseCase updateEmployeeUseCase;

    @Test
    void shouldReturn201WhenEmployeeIsCreated() {

        when(createEmployeeUseCase.create(any()))
                .thenReturn(new CreateEmployeeResponse("guardado exitoso"));

        given()
                .contentType(ContentType.JSON)
                .body("""
                           {\
                               "firstName": "Juan",
                               "secondName": "Pablo",
                               "lastName": "Lopez",
                               "secondLastName": "Sanchez",
                               "gender": "M",
                               "birthDate": "31-01-1998",
                               "jobPosition": "QA",
                               "email": "test3@example.com",
                               "salary": 100000
                           }\
                       \s""")
                .when()
                .post("/employees")
                .then()
                .statusCode(201);
    }
    @Test
    void shouldReturn400WhenEmployeeIsBadRequest() {

        when(createEmployeeUseCase.create(any())).thenThrow(new ConstraintViolationException(Collections.emptySet()));

        given()
                .contentType(ContentType.JSON)
                .body("[{\"name\": \"Juan\", \"age\": 25}]")
                .when()
                .post("/employees")
                .then()
                .statusCode(400);
    }

    @Test
    void shouldReturn200WhenGetAllEmployees() {
        when(getEmployeesUseCase.getAllEmployees()).thenReturn(Collections.emptyList());

        given()
                .when()
                .get("/employees")
                .then()
                .statusCode(200);
    }

    @Test
    void shouldReturn200WhenGetEmployeeByName() {
        var mockName = "Juan";
        when(getEmployeesUseCase.getEmployeesByName(mockName)).thenReturn(Collections.emptyList());

        given()
                .when()
                .queryParam("name", mockName)
                .get("/employees/search")
                .then()
                .statusCode(200);
    }

    @Test
    void shouldReturn200WhenGetEmployeeById() {
        var mockId = UUID.randomUUID();

        when(getEmployeesUseCase.getEmployeeById(mockId)).thenReturn(new GetEmployeesResponse(mockId,"Juan", "Carlos", "Pérez", "Gómez",
                30, "M", LocalDate.of(1996, 5, 20),
                "Java Developer", LocalDateTime.now(), EmployeeStatus.ACTIVE, "001",
                "test@test.com", BigDecimal.TEN));

        given()
                .when()
                .pathParam("id", mockId)
                .get("/employees/{id}")
                .then()
                .statusCode(200);
    }

    @Test
    void shouldReturn404WhenGetEmployeeById() {
        var mockId = UUID.randomUUID();
        when(getEmployeesUseCase.getEmployeeById(mockId))
                .thenThrow(new EntityNotFoundException("Employee not found"));

        given()
                .pathParam("id", mockId)
                .when()
                .get("/employees/{id}")
                .then()
                .statusCode(404);
    }

    @Test
    void shouldReturn200WhenDeleteEmployeeById() {
        var mockId = UUID.randomUUID();
        doNothing().when(deleteEmployeesUseCase).deleteById(mockId);
        given()
                .when()
                .pathParam("id", mockId)
                .delete("/employees/{id}")
                .then()
                .statusCode(204);

    }

    @Test
    void shouldReturn404WhenDeleteEmployeeById() {
        var mockId = UUID.randomUUID();
        doThrow(new EntityNotFoundException("Employee not found"))
                .when(deleteEmployeesUseCase).deleteById(mockId);

        given()
                .pathParam("id", mockId)
                .when()
                .delete("/employees/{id}")
                .then()
                .statusCode(404);
    }

    @Test
    void shouldReturn204WhenUpdateEmployee() {
        var mockId = UUID.randomUUID();
        doNothing().when(updateEmployeeUseCase).updateById(any(), any());

        given()
                .contentType(ContentType.JSON)
                .body("""
                         {\
                                 "firstName": "Juan",
                                 "secondName": "Pablo",
                                 "lastName": "Perez",
                                 "secondLastName": "Flores",
                                 "gender": "M",
                                 "birthDate": "05-04-1993",
                                 "jobPosition": "Dev"
                             }\
                        \s""")
                .when()
                .pathParam("id", mockId)
                .put("/employees/{id}")
                .then()
                .statusCode(204);
    }

    @Test
    void shouldReturn404WhenUpdateEmployee() {
        var mockId = UUID.randomUUID();
        when(getEmployeesUseCase.getEmployeeById(mockId))
                .thenThrow(new EntityNotFoundException("Employee not found"));

        given()
                .contentType(ContentType.JSON)
                .body("""
                         {\
                                 "firstName": "Juan",
                                 "secondName": "Pablo",
                                 "lastName": "Perez",
                                 "secondLastName": "Flores",
                                 "gender": "M",
                                 "birthDate": "05-04-1993",
                                 "jobPosition": "Dev"
                             }\
                        \s""")
                .when()
                .pathParam("id", mockId)
                .put("/employees/{id}")
                .then()
                .statusCode(204);
    }


    @Test
    void shouldReturn200WhenActvieEmployeeById() {
        var mockId = UUID.randomUUID();
        doNothing().when(updateEmployeeUseCase).activeEmployee(mockId);
        given()
                .when()
                .pathParam("id", mockId)
                .patch("/employees/{id}")
                .then()
                .statusCode(204);

    }

    @Test
    void shouldReturn404WhenActiveEmployeeById() {
        var mockId = UUID.randomUUID();
        doThrow(new EntityNotFoundException("Employee not found"))
                .when(updateEmployeeUseCase).activeEmployee(mockId);

        given()
                .pathParam("id", mockId)
                .when()
                .patch("/employees/{id}")
                .then()
                .statusCode(404);
    }

}