package com.mx.seeks.application.service;

import com.mx.seeks.application.port.in.GetEmployeesResponse;
import com.mx.seeks.application.port.in.GetEmployeesUseCase;
import com.mx.seeks.application.port.out.EmployeeRepository;
import com.mx.seeks.domain.exceptions.EntityNotFoundException;

import java.util.List;
import java.util.UUID;


public class GetEmployeesService implements GetEmployeesUseCase {

    private final EmployeeRepository employeeRepository;

    public GetEmployeesService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<GetEmployeesResponse> getAllEmployees() {
        return employeeRepository.getAll()
                .stream()
                .map(employee ->
                        new GetEmployeesResponse(employee.getId(),
                                employee.getFirstName(),
                                employee.getSecondName(),
                                employee.getLastName(),
                                employee.getSecondLastName(),
                                employee.getAge(),
                                employee.getGender(),
                                employee.getBirthDate(),
                                employee.getJobPosition(),
                                employee.getHireDate(),
                                employee.getStatus(),
                                employee.getEmployeeNumber(),
                                employee.getEmail(),
                                employee.getSalary()))
                .toList();

    }

    @Override
    public GetEmployeesResponse getEmployeeById(UUID id) {
        var employee = employeeRepository
                .getById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee with ID " + id + " not found"));

        return new GetEmployeesResponse(employee.getId(),
                employee.getFirstName(),
                employee.getSecondName(),
                employee.getLastName(),
                employee.getSecondLastName(),
                employee.getAge(),
                employee.getGender(),
                employee.getBirthDate(),
                employee.getJobPosition(),
                employee.getHireDate(),
                employee.getStatus(),
                employee.getEmployeeNumber(),
                employee.getEmail(),
                employee.getSalary());
    }

    @Override
    public List<GetEmployeesResponse> getEmployeesByName(String name) {
        return employeeRepository.getByName(name)
                .stream()
                .map(employee ->
                        new GetEmployeesResponse(employee.getId(),
                                employee.getFirstName(),
                                employee.getSecondName(),
                                employee.getLastName(),
                                employee.getSecondLastName(),
                                employee.getAge(),
                                employee.getGender(),
                                employee.getBirthDate(),
                                employee.getJobPosition(),
                                employee.getHireDate(),
                                employee.getStatus(),
                                employee.getEmployeeNumber(),
                                employee.getEmail(),
                                employee.getSalary()))
                .toList();
    }
}
