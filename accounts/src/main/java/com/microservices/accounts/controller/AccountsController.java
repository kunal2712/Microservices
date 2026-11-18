package com.microservices.accounts.controller;

import com.microservices.accounts.constants.Constants;
import com.microservices.accounts.dto.CustomerDto;
import com.microservices.accounts.dto.ResponseDto;
import com.microservices.accounts.service.AccountService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api" , produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
@Validated
public class AccountsController {

    private AccountService accountService;

    @PostMapping("/createAccount")
    public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto){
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
    public ResponseEntity<CustomerDto> fetchAccount(@Pattern(regexp="(^$|[0-9]{10})" , message = "Mobile number must be 10 digits" ) @RequestParam String phoneNo){
        return new ResponseEntity<>(accountService.fetchAccount(phoneNo) , HttpStatus.OK);
    }


    @PutMapping("/updateAccount")
    public ResponseEntity<ResponseDto> updateAccount( @Valid @RequestBody CustomerDto customerDto){
        boolean isUpdated = accountService.updateAccount(customerDto);
        if(isUpdated){
            return  ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(HttpStatus.OK.toString() , Constants.ACCOUNT_UPDATION_SUCCESSFULL));
        }else{
            return  ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDto(HttpStatus.INTERNAL_SERVER_ERROR.toString() , Constants.INTERNAL_SERVER_ERROR));

        }
    }

    @DeleteMapping("/deleteAccount")
    public ResponseEntity<ResponseDto> deleteAccount(@Pattern(regexp="(^$|[0-9]{10})" , message = "Mobile number must be 10 digits" ) @RequestParam String phoneNo){
        accountService.deleteAccount(phoneNo);
        return  ResponseEntity
                .status(HttpStatus.OK)
                .body(new ResponseDto(HttpStatus.OK.toString() , Constants.ACCOUNT_DELETION_SUCCESSFULL));
    }

}
