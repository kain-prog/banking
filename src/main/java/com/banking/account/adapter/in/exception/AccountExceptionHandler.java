package com.banking.account.adapter.in.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.banking.account.domain.exception.AccountException;

@RestControllerAdvice
public class AccountExceptionHandler {
    
    @ExceptionHandler(AccountException.class)
    public ResponseEntity<Map<String, String>> handleAccountException(AccountException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("message", ex.getMessage()));
    }

}
