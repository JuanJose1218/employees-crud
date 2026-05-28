package com.mx.seeks.infrastructure.adapters.in.rest.exception;

public class EmployeeNotSaveException extends RuntimeException{
    public EmployeeNotSaveException(String message) {
        super(message);
    }
}
