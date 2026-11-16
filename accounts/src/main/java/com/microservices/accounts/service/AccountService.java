package com.microservices.accounts.service;


import com.microservices.accounts.dto.AccountsDto;
import com.microservices.accounts.dto.CustomerDto;
import com.microservices.accounts.dto.ResponseDto;
import com.microservices.accounts.entity.Customer;
import org.springframework.stereotype.Service;

@Service
public interface AccountService  {
     void createCustomerAndAccount(CustomerDto customerDto);

    CustomerDto fetchAccount(String phoneNo);
}
