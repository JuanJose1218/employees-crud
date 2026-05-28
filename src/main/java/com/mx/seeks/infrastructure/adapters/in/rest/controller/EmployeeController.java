package com.mx.seeks.infrastructure.adapters.in.rest.controller;


import com.mx.seeks.application.port.in.CreateEmployeeUseCase;
import com.mx.seeks.application.port.in.DeleteEmployeesUseCase;
import com.mx.seeks.application.port.in.GetEmployeesUseCase;
import com.mx.seeks.application.port.in.UpdateEmployeeUseCase;
import com.mx.seeks.infrastructure.adapters.in.rest.dto.CreateEmployeeRequest;
import com.mx.seeks.infrastructure.adapters.in.rest.dto.UpdateEmployeeRequest;
import com.mx.seeks.infrastructure.adapters.in.rest.mappers.CreateEmployeeRequestToCommand;
import com.mx.seeks.infrastructure.adapters.in.rest.mappers.UpdateEmployeeRequestToCommand;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;

import java.util.UUID;


@RequiredArgsConstructor
@Path("/employees")
public class EmployeeController {

    private final CreateEmployeeUseCase createEmployeeUseCase;
    private final GetEmployeesUseCase getEmployeesUseCase;
    private final DeleteEmployeesUseCase deleteEmployeesUseCase;
    private final UpdateEmployeeUseCase updateEmployeeUseCase;
    private final CreateEmployeeRequestToCommand employeeRequestToCommand;
    private final UpdateEmployeeRequestToCommand updateEmployeeRequestToCommand;


    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(summary = "Registrar empleados", description = "Registra empleados en la base de datos")
    @APIResponse(responseCode = "201", description = "Empleado registrado con éxito")
    public Response saveEmployee(@Valid CreateEmployeeRequest employeeRequest) {
        var employeeCommand = employeeRequestToCommand.apply(employeeRequest);
        return Response.status(Response.Status.CREATED)
                .entity(createEmployeeUseCase.create(employeeCommand))
                .build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Obtener todos los empleados ", description = "Busca todos los empleados en el sistema ")
    @APIResponse(responseCode = "200", description = "Empleado encontrado con éxito")
    public Response getEmployees() {
        return Response.ok()
                .entity(getEmployeesUseCase.getAllEmployees())
                .build();


    }


    @GET
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Obtener empleado por ID", description = "Busca un empleado en el sistema usando su identificador único.")
    @APIResponse(responseCode = "200", description = "Empleado encontrado con éxito")
    @APIResponse(responseCode = "404", description = "El ID proporcionado no pertenece a ningún empleado")
    public Response getEmployeeById(
            @Parameter(
                    description = "El identificador único del empleado en la base de datos",
                    required = true,
                    example = "1045"
            )
            @PathParam("id") UUID id) {
        return Response.ok()
                .entity(getEmployeesUseCase.getEmployeeById(id))
                .build();

    }


    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/search")
    @Operation(summary = "Obtener empleado por nombre", description = "Busca un empleado en el sistema usando su nombre.")
    @APIResponse(responseCode = "200", description = "Empleado encontrado con éxito")
    public Response getEmployees(
            @Parameter(
                    description = "El nombre del empleado en la base de datos",
                    required = true,
                    example = "Juan"
            )
            @QueryParam("name") String name) {
        return Response.ok()
                .entity(getEmployeesUseCase.getEmployeesByName(name))
                .build();


    }


    @PUT
    @Produces(MediaType.APPLICATION_JSON)
    @Path("{id}")
    @Operation(summary = "Actualiza empleado por ID", description = "Actualiza datos de  un empleado en el sistema usando su identificador único.")
    @APIResponse(responseCode = "204", description = "Empleado actualizado con éxito")
    @APIResponse(responseCode = "404", description = "El ID proporcionado no pertenece a ningún empleado")
    public Response updateEmployee(@PathParam("id") UUID id, UpdateEmployeeRequest updateEmployeeRequest) {
        var updateEmployeeCommand = updateEmployeeRequestToCommand.apply(updateEmployeeRequest);
        updateEmployeeUseCase.updateById(id, updateEmployeeCommand);
        return Response.noContent()
                .build();
    }

    @PATCH
    @Produces(MediaType.APPLICATION_JSON)
    @Path("{id}")
    @Operation(summary = "Activa un empleado por ID", description = "Realiza la activacion de  un empleado en el sistema usando su identificador único.")
    @APIResponse(responseCode = "204", description = "Empleado actualizado con éxito")
    @APIResponse(responseCode = "404", description = "El ID proporcionado no pertenece a ningún empleado")
    public Response activeEmployee(@PathParam("id") UUID id) {
        updateEmployeeUseCase.activeEmployee(id);
        return Response.noContent()
                .build();
    }


    @DELETE
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Eliminar empleado por ID", description = "Elimina un empleado en el sistema usando su identificador único.")
    @APIResponse(responseCode = "204", description = "Empleado eliminado con éxito")
    @APIResponse(responseCode = "404", description = "El ID proporcionado no pertenece a ningún empleado")
    public Response deleteEmployee(
            @Parameter(
                    description = "El identificador único del empleado en la base de datos",
                    required = true,
                    example = "3fa85f64-5717-4562-b3fc-2c963f66afa6"
            )
            @PathParam("id") UUID id) {
        deleteEmployeesUseCase.deleteById(id);
        return Response.noContent()
                .build();
    }


}
