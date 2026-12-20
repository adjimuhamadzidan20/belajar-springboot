package com.bookstore.belajar_springboot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.List;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalErrorHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ErrorResponse handleValidationError(MethodArgumentNotValidException ex) {
        List<FieldError> errors = ex.getFieldErrors();
        Map<String, List<String>> errorMap = new HashMap<>();

        for (FieldError err: errors) {
            String field = err.getField();
            String message = Optional.ofNullable(err.getDefaultMessage()).orElse("invalid");

            errorMap.putIfAbsent(field, new ArrayList<>());
            errorMap.get(field).add(message);
        }

        return new ErrorResponse("validasi tidak sesuai..", errorMap);
    }
}


