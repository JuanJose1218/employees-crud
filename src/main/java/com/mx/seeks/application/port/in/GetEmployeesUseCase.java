package com.mx.seeks.application.port.in;

import java.util.List;
import java.util.UUID;

public interface GetEmployeesUseCase {
    List<GetEmployeesResponse> getAllEmployees();

    GetEmployeesResponse getEmployeeById(UUID id);

    List<GetEmployeesResponse> getEmployeesByName(String name);
}
