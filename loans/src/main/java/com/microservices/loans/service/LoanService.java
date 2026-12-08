package com.microservices.loans.service;

import com.microservices.loans.dto.LoanDto;
import com.microservices.loans.dto.ResponseDto;
import com.microservices.loans.entity.Loan;
import org.springframework.stereotype.Service;

@Service
public interface LoanService {

    void createLoan(String phoneNo);

    boolean updateLoan(LoanDto loanDto);

}
