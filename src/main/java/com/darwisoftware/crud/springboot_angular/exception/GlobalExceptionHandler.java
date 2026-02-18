package com.darwisoftware.crud.springboot_angular.exception;

import org.springframework.http.HttpStatus; // include http error codes
import org.springframework.http.ResponseEntity; // build full http response (body + status code)
import org.springframework.web.bind.annotation.ControllerAdvice; // catchs all controllers errors (customer controller)
import org.springframework.web.bind.annotation.ExceptionHandler; // specifies the excpection method
import org.springframework.web.context.request.WebRequest; // specifies wich web request failed (url,details...)

import java.time.LocalDateTime;

@ControllerAdvice // allow manage all controllers exceptions
public class GlobalExceptionHandler { // class to manage this global errors

    @ExceptionHandler(ResourceNotFoundException.class) // method executed while ResourceNotFoundExceptions
    public ResponseEntity<ErrorDetails> handleResourceNotFoundException(ResourceNotFoundException ex,
                                                                        WebRequest webRequest
    ) {
        ErrorDetails error = new ErrorDetails( // obj to recopile all error details
                LocalDateTime.now(), // catch date error
                ex.getMessage(), // catch message error
                webRequest.getDescription(false), // catch description within sensible data
                "NOT FOUND" // text asociated to type error
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND); // return a ResponseEntity<ErrorDetails>
        // ResponseEntity.Body = error;
    }
}
