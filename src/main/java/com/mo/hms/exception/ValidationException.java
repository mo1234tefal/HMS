package com.mo.hms.exception;

import jakarta.validation.constraints.NotBlank;

public class ValidationException extends Throwable {
    public ValidationException(@NotBlank(message = "Test name is mandatory") String s) {
        super(s);
    }
}
