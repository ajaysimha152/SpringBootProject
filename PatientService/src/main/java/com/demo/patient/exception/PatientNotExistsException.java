package com.demo.patient.exception;

public class PatientNotExistsException extends RuntimeException {
    private String message;

    public PatientNotExistsException(String msg){
        this.message=msg;
    }
    public PatientNotExistsException(){

    }
}
