package com.example.LibrarySecurity.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<Map<String,String>> handleBookNotFoundException (BookNotFoundException ex){
        Map<String,String> hashMap = new HashMap<>();
        hashMap.put("error",ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(hashMap);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handledUnexceptionably(MethodArgumentNotValidException ex){
        Map<String,String> map = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(err -> map.put(err.getField(),err.getDefaultMessage()));
        return  ResponseEntity.badRequest().body(map);
    }

}
