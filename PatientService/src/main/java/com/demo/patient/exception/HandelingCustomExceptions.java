package com.demo.patient.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class HandelingCustomExceptions {

    @ExceptionHandler(value = PatientNotExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handlesCustomException(PatientNotExistsException ex){
        return new ErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());

    }
}
