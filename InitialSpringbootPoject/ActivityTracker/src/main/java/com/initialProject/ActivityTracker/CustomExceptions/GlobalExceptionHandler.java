package com.initialProject.ActivityTracker.CustomExceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest request)
    {
          List<String> errorMessage = ex.getBindingResult().getFieldErrors().stream().map(FieldError::getDefaultMessage).toList();

          Map<String,Object> responseMap = new HashMap<>();
          responseMap.put("status", HttpStatus.BAD_REQUEST);
          responseMap.put("errors", errorMessage.get(0));

          return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseMap);
    }

    @ExceptionHandler(IncorretAgeParameterException.class)
    public ResponseEntity<String> IncorentAgeExp(Exception ex, HttpServletRequest request) {

        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
}
