package com.darwisoftware.crud.springboot_angular.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


public class ResourceNotFoundException extends RuntimeException {

    private String message;

    public ResourceNotFoundException(String message) { // constructor

        super(message); // save message in RuntimeExcepction.detailMessage and RuntimeExcepction.getMessage
        this.message=message; // save message in ResourceNotFoundException.message
    }
}
