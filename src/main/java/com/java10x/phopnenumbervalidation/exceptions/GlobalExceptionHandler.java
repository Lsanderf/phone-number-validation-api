package com.java10x.phopnenumbervalidation.exceptions;

import com.java10x.phopnenumbervalidation.exceptions.NumeroInvalidoException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NumeroInvalidoException.class)
    public ResponseEntity<String> tratarNumeroInvalido(
            NumeroInvalidoException e) {

        return ResponseEntity.badRequest()
                .body(e.getMessage());
    }
}