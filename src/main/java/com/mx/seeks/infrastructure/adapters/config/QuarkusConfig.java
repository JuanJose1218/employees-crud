package com.mx.seeks.infrastructure.adapters.config;

import com.mx.seeks.application.port.in.CreateEmployeeUseCase;
import com.mx.seeks.application.port.in.DeleteEmployeesUseCase;
import com.mx.seeks.application.port.in.GetEmployeesUseCase;
import com.mx.seeks.application.port.in.UpdateEmployeeUseCase;
import com.mx.seeks.application.port.out.EmployeeRepository;
import com.mx.seeks.application.service.CreateEmployeeService;
import com.mx.seeks.application.service.DeleteEmployeeService;
import com.mx.seeks.application.service.GetEmployeesService;
import com.mx.seeks.application.service.UpdateEmployeeService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;

@ApplicationScoped
public class QuarkusConfig {

    @Produces
    @ApplicationScoped
    public CreateEmployeeUseCase createEmployeeUseCase(EmployeeRepository employeeRepository) {
        return new CreateEmployeeService(employeeRepository);

    }

    @Produces
    @ApplicationScoped
    public GetEmployeesUseCase getEmployeesUseCase(EmployeeRepository employeeRepository) {
        return new GetEmployeesService(employeeRepository);

    }

    @Produces
    @ApplicationScoped
    public DeleteEmployeesUseCase deleteEmployeesUseCase(EmployeeRepository employeeRepository) {
        return new DeleteEmployeeService(employeeRepository);

    }

    @Produces
    @ApplicationScoped
    public UpdateEmployeeUseCase updateEmployeeUseCase(EmployeeRepository employeeRepository) {
        return new UpdateEmployeeService(employeeRepository);

    }
}
