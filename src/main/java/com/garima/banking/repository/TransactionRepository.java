package com.garima.banking.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.garima.banking.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {}
