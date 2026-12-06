package com.microservices.loans.impl;

import com.microservices.loans.constants.LoanConstants;

import com.microservices.loans.entity.Loan;
import com.microservices.loans.exception.LoanAlreadyExistsException;
import com.microservices.loans.repository.LoanRepository;
import com.microservices.loans.service.LoanService;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
public class LoanServiceImpl implements LoanService {

    private LoanRepository loanRepository;
    @Override
    public void createLoan(String phoneNo) {
        Optional<Loan> loan = loanRepository.findByPhoneNumber(phoneNo);
        if(loan.isPresent()){
            throw new LoanAlreadyExistsException("Phone Number" , phoneNo);
        }
    }

    private Loan createNewLoan(String mobileNumber) {
        Loan newLoan = new Loan();
        long randomLoanNumber = 100000000000L + new Random().nextInt(900000000);
        newLoan.setLoanNo(Long.toString(randomLoanNumber));
        newLoan.setPhoneNo(mobileNumber);
        newLoan.setLoanType(LoanConstants.HOME_LOAN);
        newLoan.setLoanAmount(LoanConstants.NEW_LOAN_LIMIT);
        newLoan.setAmountPaid(0);
        newLoan.setOutstandingAmount(LoanConstants.NEW_LOAN_LIMIT);
        return newLoan;
    }
}
