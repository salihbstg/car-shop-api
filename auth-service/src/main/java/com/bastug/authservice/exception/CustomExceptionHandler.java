package com.bastug.authservice.exception;

import feign.FeignException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDate;

@ControllerAdvice
public class CustomExceptionHandler {
    @ExceptionHandler(FeignException.class)
    ResponseEntity<ErrorResponse> feignExceptionHandler(
            FeignException exception
    ){
        return ResponseEntity.status(exception.status())
                .body(
                        new ErrorResponse(
                                exception.getMessage(),
                                LocalDate.now(),
                                exception.status()
                        )
                );
    }
}
