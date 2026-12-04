package com.java10x.phopnenumbervalidation.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class NumeroInvalidoException extends RuntimeException {
    public NumeroInvalidoException(String message) {
        super(message);
    }
}
