package com.microservices.accounts.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class CustomerAlreadyExistsException extends RuntimeException {

    private String fieldName;
    private String fieldValue;

    public CustomerAlreadyExistsException(String fieldName , String fieldValue){
        super(String.format("Customer already exists for  %s field with value  : %s" , fieldName,fieldValue));
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }
}