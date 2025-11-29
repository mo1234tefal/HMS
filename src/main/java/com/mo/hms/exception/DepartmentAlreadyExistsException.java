package com.mo.hms.exception;

import jakarta.validation.constraints.NotBlank;

public class DepartmentAlreadyExistsException extends RuntimeException {
    public DepartmentAlreadyExistsException(@NotBlank(message = "This is field is mandatory") String s) {
        super(s);
    }
}
