package com.microservices.loans.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class LoanAlreadyExistsException extends RuntimeException {

    private String fieldName;
    private String fieldValue;

    public LoanAlreadyExistsException(String fieldName , String fieldValue){
        super(String.format("Loan already exists for  %s field with value  : %s" , fieldName,fieldValue));
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }
}