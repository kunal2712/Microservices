package com.microservices.loans.repository;

import com.microservices.loans.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    Optional<Loan> findByPhoneNo (String phoneNo);
    Boolean existsByLoanNo(long loanNo);
}
