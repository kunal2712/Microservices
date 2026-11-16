package com.microservices.accounts.repository;

import com.microservices.accounts.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    boolean existsByAccountNo(long accountNo);
    Optional<Account> findByCustomerId(long customerId);
}
