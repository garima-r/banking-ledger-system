package com.garima.banking.repository;

import com.garima.banking.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface AccountRepository extends JpaRepository<Account, Long> {
    //This is a derived query method.
    Optional<Account> findByAccountNumber(String AccountNumber);
}
