package com.manager.api.rechargetestwhatsapp.task.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class RechargeApiException extends RuntimeException {

    private final HttpStatus statusCode;

    public RechargeApiException(HttpStatus statusCode, String message) {
        super(message);
        this.statusCode = statusCode;
    }
}
