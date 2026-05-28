package com.mx.seeks.infrastructure.adapters.in.rest.exception;

import com.mx.seeks.domain.exceptions.EntityNotFoundException;
import com.mx.seeks.infrastructure.adapters.in.rest.dto.ErrorResponse;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import lombok.extern.slf4j.Slf4j;


@Provider
@Slf4j
public class ExceptionHandlerEntityNotFound implements ExceptionMapper<EntityNotFoundException> {

    @Override
    public Response toResponse(EntityNotFoundException exception) {
        return Response.status(Response.Status.NOT_FOUND).entity(new ErrorResponse(exception.getMessage())).build();
    }
}
