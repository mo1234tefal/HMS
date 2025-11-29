package com.mo.hms.exception;

public class PatientAlreadyExistsException extends RuntimeException{
    public PatientAlreadyExistsException(String message){
        super(message);
    }
}
