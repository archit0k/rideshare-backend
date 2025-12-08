package com.archit.rideshare.exception;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private Map<String, Object> body(String err, String msg, HttpStatus st) {
        Map<String, Object> m = new HashMap<>();
        m.put("error", err);
        m.put("message", msg);
        m.put("status", st.value());
        m.put("timestamp", Instant.now().toString());
        return m;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValid(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(f -> f.getField() + " " + f.getDefaultMessage())
                .orElse("validation error");

        HttpStatus st = HttpStatus.BAD_REQUEST;
        return new ResponseEntity<>(body("VALIDATION_ERROR", msg, st), st);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Map<String, Object>> handleBad(BadRequestException ex) {
        HttpStatus st = HttpStatus.BAD_REQUEST;
        return new ResponseEntity<>(body("BAD_REQUEST", ex.getMessage(), st), st);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(NotFoundException ex) {
        HttpStatus st = HttpStatus.NOT_FOUND;
        return new ResponseEntity<>(body("NOT_FOUND", ex.getMessage(), st), st);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleOther(Exception ex) {
        HttpStatus st = HttpStatus.INTERNAL_SERVER_ERROR;
        return new ResponseEntity<>(body("SERVER_ERROR", ex.getMessage(), st), st);
    }
}
