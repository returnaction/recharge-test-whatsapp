package com.manager.api.rechargetestwhatsapp.task.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RechargeApiExceptionHandler {
    @ExceptionHandler(RechargeApiException.class)
    public ResponseEntity<?> handle(RechargeApiException e) {
        return ResponseEntity.status(e.getStatusCode()).body(e.getMessage());
    }
}
