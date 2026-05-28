package com.mx.seeks.infrastructure.adapters.out;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.UUID;

@ApplicationScoped

public class EmployeePanacheRepository implements PanacheRepositoryBase<EmployeeEntity, UUID> {

    public List<EmployeeEntity> findByName(String name) {

        return list("firstName LIKE ?1 or secondName LIKE ?1", "%" + name + "%");
    }


}
