package com.mx.seeks.application.port.out;

import com.mx.seeks.domain.Employee;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EmployeeRepository {

    void save(Employee employee);

    List<Employee> getAll();

    Optional<Employee> getById(UUID id);

    void deleteById(Employee employee);

    List<Employee> getByName(String name);

    void update(Employee employee);
}
