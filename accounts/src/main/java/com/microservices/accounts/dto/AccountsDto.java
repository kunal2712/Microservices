package com.microservices.accounts.dto;

import lombok.Data;

@Data
public class AccountsDto {
    
    private Long accountNo;

    private String accountType;

    private String branchAddress;

}
