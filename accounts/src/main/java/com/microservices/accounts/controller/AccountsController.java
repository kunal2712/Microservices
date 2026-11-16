package com.microservices.accounts.controller;

import com.microservices.accounts.constants.Constants;
import com.microservices.accounts.dto.CustomerDto;
import com.microservices.accounts.dto.ResponseDto;
import com.microservices.accounts.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api" , produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
public class AccountsController {

    private AccountService accountService;

    @PostMapping("/createAccount")
    public ResponseEntity<ResponseDto> createAccount(@RequestBody CustomerDto customerDto){
        accountService.createCustomerAndAccount(customerDto);
        return new ResponseEntity<>(new ResponseDto(HttpStatus.CREATED.toString(), Constants.ACCOUNT_CREATION_SUCCESSFULL) , HttpStatus.CREATED);
    }

    /*
        {
          "name": "kunal",
          "email": "kunal@mail.com",
          "phoneNo": "9876543210"
        }
     */

    @GetMapping("/fetchAccount")
    public ResponseEntity<CustomerDto> fetchAccount(@RequestParam String phoneNo){
        return new ResponseEntity<>(accountService.fetchAccount(phoneNo) , HttpStatus.OK);
    }
}
