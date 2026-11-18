package com.microservices.accounts.service;


import com.microservices.accounts.dto.CustomerDto;
import org.springframework.stereotype.Service;

@Service
public interface AccountService  {
     void createCustomerAndAccount(CustomerDto customerDto);

    CustomerDto fetchAccount(String phoneNo);

    boolean updateAccount(CustomerDto customerDto);

    void deleteAccount(String phoneNo);
}
