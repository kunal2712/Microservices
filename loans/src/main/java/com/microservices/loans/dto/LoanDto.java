package com.microservices.loans.dto;


import lombok.Data;

@Data
public class LoanDto {

    private Long loanId;

    private String phoneNo;

    private String loanNo;

    private String loanType;

    private int loanAmount;

    private int amountPaid;

    private int outstandingAmount;
}
