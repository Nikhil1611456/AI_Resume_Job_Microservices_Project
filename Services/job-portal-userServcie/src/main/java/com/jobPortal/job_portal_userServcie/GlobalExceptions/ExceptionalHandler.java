package com.jobPortal.job_portal_userServcie.GlobalExceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ExceptionalHandler {

    @ExceptionHandler({EmailFoundException.class, MethodArgumentNotValidException.class,RuntimeException.class})
    public ResponseEntity<Map<String, Object>> handleException(Exception exception) {
        Map<String, Object> map = new HashMap<>();
        map.put("message", exception.getMessage());
        map.put("status", 400);

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(map);
    }
}
