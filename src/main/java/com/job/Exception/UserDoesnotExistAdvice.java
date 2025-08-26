package com.job.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class UserDoesnotExistAdvice {

    @ExceptionHandler(UserDoesnotExist.class)
    public ResponseEntity<String> userDoesnotExistHandler(UserDoesnotExist ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
}
