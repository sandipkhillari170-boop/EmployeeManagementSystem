package com.example.employeeManagementSystemAdvance.Exception;

import ch.qos.logback.core.net.SocketConnector;
import com.example.employeeManagementSystemAdvance.Entity.Employee;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.lang.annotation.Annotation;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(DuplicateExceptionHandler.class)
    public ResponseEntity<String> handleDuplicateException(DuplicateExceptionHandler ex){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ex.getMessage());

    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFound(ResourceNotFoundException ex){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ex.getMessage());
    }
}
