package com.microservices.accounts.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class ResourceNotFoundException extends RuntimeException {
    private String resource;
    private String fieldName;
    private String fieldValue;

    public ResourceNotFoundException(String resource , String fieldName , String fieldValue){
        super(String.format("%s not found for %s : %s" ,resource ,  fieldName , fieldValue));
        this.resource = resource;
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }
}
