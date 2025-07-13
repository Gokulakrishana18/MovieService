package com.example.bookMyMovie.Book_My_Movie.ExceptionHandler;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> methodArgumentNotValidException(MethodArgumentNotValidException ex) {
        Map<String, String> error = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(err -> error.put(err.getField(), err.getDefaultMessage()));
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public ResponseEntity<Map<String, String>> methodDuplicateValuesEntry(SQLIntegrityConstraintViolationException exception) {
        Map<String, String> error = new HashMap<>();
        int size = 0;
        for (Throwable throwable : exception) {
            if (throwable.getLocalizedMessage().contains("Duplicate entry"))
                size = throwable.getMessage().lastIndexOf("for");
            String errorMessage = throwable.getMessage().substring(0, size);
            error.put("Message :", errorMessage);

        }
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(RuntimeException.class)
    public Map<String, String> handleTheRunTimeException(Exception ex) {
        Map<String, String> error = new HashMap<>();
        error.put("Message", ex.getMessage());
        return ResponseEntity.badRequest().body(error).getBody();
    }
}

