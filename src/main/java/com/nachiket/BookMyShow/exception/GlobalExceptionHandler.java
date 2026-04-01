package com.nachiket.BookMyShow.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    private ResponseEntity<Map<String, Object>> handelRunTimeException(RuntimeException e){
        Map<String,Object> error = new HashMap<>();
        error.put("timeStamp", LocalDateTime.now());
        error.put("message", e.getMessage());
        error.put("status", HttpStatus.BAD_REQUEST.value());
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler
    private ResponseEntity<Map<String, Object>> handeException(Exception e){
        Map<String,Object> error = new HashMap<>();
        error.put("timeStamp", LocalDateTime.now());
        error.put("message","Some thing went wrong"+ e.getMessage());
        error.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        return ResponseEntity.badRequest().body(error);
    }


}
