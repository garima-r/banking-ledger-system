package com.garima.banking.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.garima.banking.dto.TransactionRequest;
import com.garima.banking.dto.TransactionResponse;
import com.garima.banking.repository.TransactionRepository;

import jakarta.transaction.Transactional;

import com.garima.banking.entity.Account;
import com.garima.banking.entity.AccountStatus;
import com.garima.banking.entity.Transaction;
import com.garima.banking.entity.TransactionStatus;
import com.garima.banking.entity.TransactionType;

import java.util.UUID;

@Service
public class TransactionService {
    private final AccountService accountService;
    private final TransactionRepository transactionRepository;

    public TransactionService(AccountService accountService, TransactionRepository transactionRepository){
        this.accountService = accountService;
        this.transactionRepository = transactionRepository;
    }

    @Transactional 
    public TransactionResponse createTransaction(TransactionRequest request){
        Account sourceAccount = accountService.getAccountEntity(request.getSourceAccountNumber());
        Account destinationAccount = accountService.getAccountEntity(request.getDestinationAccountNumber());

        if(request.getSourceAccountNumber().equals(request.getDestinationAccountNumber())){
            throw new IllegalArgumentException("Source and destination accounts cannot be the same");
        }

        // If either account is inactive, the transfer is rejected.
        // TODO : Replace with custom exception for inactive accounts
        if(sourceAccount.getStatus() != AccountStatus.ACTIVE || destinationAccount.getStatus() != AccountStatus.ACTIVE){
            throw new IllegalStateException("Both accounts must be active");
        }

        if(sourceAccount.getBalance().compareTo(request.getAmount()) < 0 ){
            Transaction transaction = constructTransaction(sourceAccount, destinationAccount, request);

            transaction.setStatus(TransactionStatus.FAILED);
            transaction.setFailureReason("Insufficient Balance");
            Transaction savedTransaction = transactionRepository.save(transaction);

            return mapToResponse(sourceAccount, destinationAccount, savedTransaction);
        }

        Transaction transaction = constructTransaction(sourceAccount, destinationAccount, request);
        // NOTE : 
        // Since our current transaction processing approach is Synchronous, so PENDING isn't visible in the database.
        // TODO : Later revisit transaction lifecycle for realistic transaction processing.
        transaction.setStatus(TransactionStatus.PENDING);

        sourceAccount.setBalance(sourceAccount.getBalance().subtract(request.getAmount()));
        destinationAccount.setBalance(destinationAccount.getBalance().add(request.getAmount()));

        accountService.saveAccount(sourceAccount);
        accountService.saveAccount(destinationAccount);

        transaction.setStatus(TransactionStatus.SUCCESS);

        Transaction savedTransaction = transactionRepository.save(transaction);
        return mapToResponse(sourceAccount, destinationAccount, savedTransaction);
    }

    private Transaction constructTransaction(Account sourceAccount, Account destinationAccount, TransactionRequest request){
        Transaction transaction = new Transaction();

        transaction.setTransactionReference("TXN-" + UUID.randomUUID());
        transaction.setSourceAccountId(sourceAccount.getId());
        transaction.setDestinationAccountId(destinationAccount.getId());
        transaction.setAmount(request.getAmount());
        transaction.setType(TransactionType.TRANSFER);
        transaction.setDescription(request.getDescription());
        transaction.setCreatedAt(LocalDateTime.now());

        return transaction;
    }

    private TransactionResponse mapToResponse(Account sourceAccount, Account destinationAccount, Transaction savedTransaction){
        TransactionResponse response = new TransactionResponse();

        response.setSourceAccountNumber(sourceAccount.getAccountNumber());
        response.setDestinationAccountNumber(destinationAccount.getAccountNumber());
        response.setAmount(savedTransaction.getAmount());
        response.setTransactionReference(savedTransaction.getTransactionReference());
        response.setType(savedTransaction.getType());
        response.setStatus(savedTransaction.getStatus());
        response.setDescription(savedTransaction.getDescription());
        response.setFailureReason(savedTransaction.getFailureReason());
        response.setCreatedAt(savedTransaction.getCreatedAt());

        return response;
    }
}
