package com.exception;

public class BadRequestException extends RuntimeException {
    private String message;
    private HttpStatus status;

    public BadRequestException(String message, HttpStatus status){
        super(message);
        this.message = message;
        this.status = status;
    }
    @override
    public string getMessage(){
        retrun message;
    }
    public HttpStatus getStatus(){
        return status;
    }
}
