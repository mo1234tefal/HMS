package com.mo.hms.exception;

import jakarta.validation.constraints.NotBlank;

public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(@NotBlank(message = "Contact number is mandatory") String s) {
        super(s);
    }
}
