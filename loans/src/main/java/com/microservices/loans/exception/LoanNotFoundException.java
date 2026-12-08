package com.microservices.loans.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class LoanNotFoundException extends RuntimeException {


    private String fieldName;
    private String fieldValue;

    public LoanNotFoundException(String fieldName , String fieldValue){
        super(String.format("Loan not found for  %s field with value  : %s" , fieldName,fieldValue));
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }
}
