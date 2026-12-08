package com.microservices.loans.impl;

import com.microservices.loans.config.ModelMapperConfig;
import com.microservices.loans.constants.LoanConstants;

import com.microservices.loans.dto.LoanDto;
import com.microservices.loans.entity.Loan;
import com.microservices.loans.exception.LoanAlreadyExistsException;
import com.microservices.loans.exception.LoanNotFoundException;
import com.microservices.loans.repository.LoanRepository;
import com.microservices.loans.service.LoanService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class LoanServiceImpl implements LoanService {

    private LoanRepository loanRepository;
    private ModelMapper modelMapper;
    @Override
    public void createLoan(String phoneNo) {
        Optional<Loan> loan = loanRepository.findByPhoneNo(phoneNo);
        if(loan.isPresent()){
            throw new LoanAlreadyExistsException("Phone Number" , phoneNo);
        }

        Loan savedLoan = createNewLoan(phoneNo);
        loanRepository.save(savedLoan);
    }

    @Override
    public boolean updateLoan(LoanDto loanDto) {
        boolean isUpdated = false;
        Optional<Loan> loan = loanRepository.findByPhoneNo(loanDto.getPhoneNo());
        if(!loan.isPresent()){
            throw new LoanNotFoundException("Phone Number" , loanDto.getPhoneNo());
        }
        Loan dbLoan = loan.get();
        modelMapper.map(loanDto , dbLoan);
        loanRepository.save(dbLoan);
        isUpdated = true;
        return isUpdated;
    }

    private Loan createNewLoan(String mobileNumber) {
        Loan newLoan = new Loan();
        long randomLoanNumber = 100000000000L + new Random().nextInt(900000000);
        while (loanRepository.existsByLoanNo(randomLoanNumber)) {
            randomLoanNumber = 1000000000L + new Random().nextLong(9000000000L);
        }
        newLoan.setLoanNo(Long.toString(randomLoanNumber));
        newLoan.setPhoneNo(mobileNumber);
        newLoan.setLoanType(LoanConstants.HOME_LOAN);
        newLoan.setLoanAmount(LoanConstants.NEW_LOAN_LIMIT);
        newLoan.setAmountPaid(0);
        newLoan.setOutstandingAmount(LoanConstants.NEW_LOAN_LIMIT);
        return newLoan;
    }
}
