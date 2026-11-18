package com.microservices.accounts.impl;

import com.microservices.accounts.constants.Constants;
import com.microservices.accounts.dto.AccountsDto;
import com.microservices.accounts.dto.CustomerDto;
import com.microservices.accounts.entity.Account;
import com.microservices.accounts.entity.Customer;
import com.microservices.accounts.exception.ResourceNotFoundException;
import com.microservices.accounts.exception.CustomerAlreadyExistsException;
import com.microservices.accounts.repository.AccountRepository;
import com.microservices.accounts.repository.CustomerRepository;
import com.microservices.accounts.service.AccountService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements AccountService{

    private AccountRepository accountRepository;
    private CustomerRepository customerRepository;
    private ModelMapper modelMapper;

    @Override
    public void createCustomerAndAccount(CustomerDto customerDto) {



        Customer customer = modelMapper.map(customerDto , Customer.class);

        Optional<Customer> optionalCustomer = customerRepository.findByPhoneNo(customerDto.getPhoneNo());
        if(optionalCustomer.isPresent()){
            throw new CustomerAlreadyExistsException("Mobile Number" , customerDto.getPhoneNo());
        }
        customer.setCreatedAt(LocalDateTime.now());
        customer.setAddress(Constants.ADDRESS);

        Customer savedCustomer = customerRepository.save(customer);
        accountRepository.save(createNewAccount(savedCustomer));

    }



    private Account createNewAccount(Customer customer){

        Account account = new Account();
        account.setCustomerId(customer.getCustomerId());
        account.setAccountType(Constants.SAVINGS);
        account.setBranchAddress(Constants.ADDRESS);
        long accountNumber = 1000000000L + new Random().nextLong(9000000000L);

        while (accountRepository.existsByAccountNo(accountNumber)) {
            accountNumber = 1000000000L + new Random().nextLong(9000000000L);
        }
        account.setAccountNo(accountNumber);
        account.setCreatedAt(LocalDateTime.now());
        return account;

    }

    @Override
    public CustomerDto fetchAccount(String phoneNo) {
        Customer customer = customerRepository.findByPhoneNo(phoneNo).orElseThrow(
                () -> new ResourceNotFoundException("Customer" , "Phone Number" , phoneNo)
        );

        Account account = accountRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                () -> new ResourceNotFoundException("Account" , "Customer Id" , customer.getCustomerId().toString())
        );

        CustomerDto customerDto = modelMapper.map(customer , CustomerDto.class);
        customerDto.setAccountsDto(modelMapper.map(account , AccountsDto.class));
        return customerDto;
    }

    @Override
    public boolean updateAccount(CustomerDto customerDto) {
        boolean isUpdated = false;

        AccountsDto accountsDto = customerDto.getAccountsDto();
        if(accountsDto != null){
            Account account = accountRepository.findById(accountsDto.getAccountNo()).orElseThrow(
                    () ->  new ResourceNotFoundException("Account" , "Account Number" , accountsDto.getAccountNo().toString())
            );
            modelMapper.map(accountsDto , account);
            accountRepository.save(account);

            Long customerId = account.getCustomerId();

            Customer customer  = customerRepository.findById(customerId).orElseThrow(
                    () -> new ResourceNotFoundException("Customer" , "Customer Id" , customerId.toString())
            );
            modelMapper.map(customerDto, customer);
            customerRepository.save(customer);
            isUpdated = true;
        }

        return isUpdated;
    }

    @Override
    public void deleteAccount(String phoneNo) {
        Customer customer = customerRepository.findByPhoneNo(phoneNo).orElseThrow(
                () -> new ResourceNotFoundException("Customer" , "Phone Number" ,phoneNo)
        );
        Long customerId = customer.getCustomerId();
        customerRepository.deleteById(customerId);
        Account account = accountRepository.findByCustomerId(customerId).orElseThrow(
                () -> new ResourceNotFoundException("Account" , "Customer ID" , customerId.toString())
        );
        accountRepository.delete(account);
    }

}
