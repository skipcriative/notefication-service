package com.skip.email_service.services;

public class EmailServiceException extends RuntimeException {

    public EmailServiceException(String message){
        super(message);
    }

    public EmailServiceException (String message, Throwable cause){
        super(message, cause);
    }

}
