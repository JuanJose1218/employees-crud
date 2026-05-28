package com.mx.seeks.infrastructure.adapters.out;

import com.mx.seeks.application.port.out.EmployeeRepository;
import com.mx.seeks.domain.Employee;
import com.mx.seeks.infrastructure.adapters.in.rest.exception.EmployeeNotSaveException;
import com.mx.seeks.infrastructure.adapters.out.mapper.EmployeeDomainToEntity;
import com.mx.seeks.infrastructure.adapters.out.mapper.EmployeeEntityToDomain;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.HibernateException;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
@RequiredArgsConstructor
@Slf4j
public class EmployeePanacheAdapter implements EmployeeRepository {

    private final EmployeePanacheRepository employeePanacheRepository;
    private final EmployeeEntityToDomain employeeEntityToDomain;
    private final EmployeeDomainToEntity employeeDomainToEntity;

    @Override
    @Transactional
    public void save(Employee employeeDomain) {
        try {
            var entity = new EmployeeEntity(
                    employeeDomain.getFirstName(),
                    employeeDomain.getSecondName(),
                    employeeDomain.getLastName(),
                    employeeDomain.getSecondLastName(),
                    employeeDomain.getAge(),
                    employeeDomain.getGender(),
                    employeeDomain.getBirthDate(),
                    employeeDomain.getJobPosition(),
                    employeeDomain.getHireDate(),
                    employeeDomain.getStatus().name(),
                    employeeDomain.getEmail(),
                    employeeDomain.getSalary(),
                    employeeDomain.getEmployeeNumber()
            );
            employeePanacheRepository.persist(entity);

        } catch (HibernateException e) {
            log.info("no se pudo guardar los empleados");
            throw new EmployeeNotSaveException("Cannot save employee");


        }


    }

    @Override
    public List<Employee> getAll() {
        return employeePanacheRepository.find("status", "ACTIVE")
                .stream().map(employeeEntityToDomain).toList();

    }

    @Override
    public Optional<Employee> getById(UUID id) {
        return employeePanacheRepository.findByIdOptional(id).map(employeeEntityToDomain);


    }

    @Override
    @Transactional
    public void deleteById(Employee employee) {
        var entity = employeeDomainToEntity.apply(employee);
        employeePanacheRepository.getEntityManager().merge(entity);


    }

    @Override
    public List<Employee> getByName(String name) {
        return employeePanacheRepository.findByName(name).stream().map(employeeEntityToDomain).toList();

    }

    @Override
    @Transactional
    public void update(Employee employee) {
        var entity = employeeDomainToEntity.apply(employee);
        employeePanacheRepository.getEntityManager().merge(entity);

    }
}
