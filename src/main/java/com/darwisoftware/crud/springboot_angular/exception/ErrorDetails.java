package com.darwisoftware.crud.springboot_angular.exception;

import java.time.LocalDateTime;

public class ErrorDetails { // customized class to show errors

    private LocalDateTime timeStamp;
    private String message;
    private String path;
    private String ErrorCode;

    public ErrorDetails() {

    }

    public ErrorDetails(LocalDateTime timeStamp, String message, String path, String errorCode) {
        this.timeStamp = timeStamp;
        this.message = message;
        this.path = path;
        this.ErrorCode = errorCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timeStamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timeStamp = timestamp;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getErrorCode() {
        return ErrorCode;
    }

    public void setErrorCode(String errorCode) {
        ErrorCode = errorCode;
    }
}
