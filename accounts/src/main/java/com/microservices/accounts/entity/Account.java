package com.microservices.accounts.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class Account extends BaseEntity{


    @Id
    @Column(name = "ACCOUNT_NUMBER" , unique = true , nullable = false)
    private Long accountNo;

    @Column(name = "CUSTOMER_ID")
    private Long customerId;

    @Column(name = "ACCOUNT_TYPE")
    private String accountType;


    @Column(name = "BRANCH_ADDRESS")
    private String branchAddress;
}
