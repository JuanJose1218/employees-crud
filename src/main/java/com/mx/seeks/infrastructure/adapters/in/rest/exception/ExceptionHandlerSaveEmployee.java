package com.mx.seeks.infrastructure.adapters.in.rest.exception;

import com.mx.seeks.domain.exceptions.BusinessRuleException;
import com.mx.seeks.infrastructure.adapters.in.rest.dto.ErrorResponse;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import lombok.extern.slf4j.Slf4j;


@Provider
@Slf4j
public class ExceptionHandlerSaveEmployee implements ExceptionMapper<EmployeeNotSaveException> {

    @Override
    public Response toResponse(EmployeeNotSaveException exception) {
        return Response.status(Response.Status.CONFLICT).entity(new ErrorResponse(exception.getMessage())).build();
    }
}
