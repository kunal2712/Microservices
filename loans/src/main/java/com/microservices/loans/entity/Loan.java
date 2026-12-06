package com.microservices.loans.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor @Getter @Setter @NoArgsConstructor
public class Loan extends BaseEntity {

    @Id
    @Column(name = "LOAN_ID" , unique = true , nullable = false)
    private Long loanId;

    @Column(name = "PHONE_NUMBER")
    private String phoneNo;

    @Column(name = "LOAN_NUMBER")
    private String loanNo;

    @Column(name = "LOAN_TYPE")
    private String loanType;

    @Column(name = "LOAN_AMOUNT")
    private int loanAmount;

    @Column(name = "AMOUNT_PAID")
    private int amountPaid;


    @Column(name = "OUTSTANDING_AMOUNT")
    private int outstandingAmount;

}
