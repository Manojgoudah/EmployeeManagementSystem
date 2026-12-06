package com.example.employee.controller;
import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import org.springframework.validation.FieldError;import org.springframework.web.bind.MethodArgumentNotValidException;import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler{
 @ExceptionHandler(RuntimeException.class) public ResponseEntity<Map<String,String>> handleRuntime(RuntimeException ex){return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error",ex.getMessage()==null?"Error":ex.getMessage()));}
 @ExceptionHandler(IllegalArgumentException.class) public ResponseEntity<Map<String,String>> handleIllegal(IllegalArgumentException ex){return ResponseEntity.badRequest().body(Map.of("error",ex.getMessage()));}
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<Map<String,String>> handleValidation(MethodArgumentNotValidException ex){Map<String,String> errors=new LinkedHashMap<>();for(FieldError e:ex.getBindingResult().getFieldErrors())errors.put(e.getField(),e.getDefaultMessage());return ResponseEntity.badRequest().body(errors);}
}