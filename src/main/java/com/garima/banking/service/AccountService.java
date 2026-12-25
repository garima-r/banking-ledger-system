package com.garima.banking.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.garima.banking.entity.Account;
import com.garima.banking.entity.AccountStatus;
import com.garima.banking.entity.AccountType;
import com.garima.banking.repository.AccountRepository;
import com.garima.banking.dto.AccountResponse;
import com.garima.banking.exception.AccountNotFoundException;

@Service
//This class contains service/business logic.
public class AccountService {
    //creates a reference to the repository.
    private final AccountRepository accountRepository;

    //constructor dependency injection
    //Spring will inject the repository object when it creates AccountService.
    public AccountService(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    public Account getAccountEntity(String accountNumber){
        return accountRepository
            .findByAccountNumber(accountNumber)
            .orElseThrow(() -> new AccountNotFoundException("Account not found" + accountNumber));
    }

    public AccountResponse getAccount(String accountNumber){
        Account account = accountRepository
                    .findByAccountNumber(accountNumber)
                    .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        return mapToResponse(account);
    }

    public List<AccountResponse> getAllAccounts(){
        List<Account> accounts = accountRepository.findAll();

        return accounts.stream().map(this::mapToResponse).toList();
    }

    public AccountResponse createAccount(String holderName, BigDecimal initialBalance, AccountType accountType){
        Account account = new Account();

        account.setHolderName(holderName);
        account.setBalance(initialBalance);
        account.setAccountType(accountType);

        //Business decisions
        account.setStatus(AccountStatus.ACTIVE);
        account.setCreatedAt(LocalDateTime.now()); //TODO : Later, analyse if it's the right choice when multiple time zones are involved?
        account.setAccountNumber(generateAccountNumber()); 

        //Save to database
        Account savedAccount = accountRepository.save(account);
        return mapToResponse(savedAccount);

    }

    public Account saveAccount(Account account){
        return accountRepository.save(account);
    }

    //Using format : "ACC" + current timestamp
    //TODO : Later Change the account number generation mechanism
    private String generateAccountNumber(){
        return "ACC" + System.currentTimeMillis();
    }

    //TODO : Later use libraries such as MapStruct that can automate this kind of mapping.
    private AccountResponse mapToResponse(Account account){
        AccountResponse response = new AccountResponse();

        response.setAccountNumber(account.getAccountNumber());
        response.setHolderName(account.getHolderName());
        response.setBalance(account.getBalance());
        response.setAccountType(account.getAccountType());
        response.setStatus(account.getStatus());
        response.setCreatedAt(account.getCreatedAt());

        return response;
    }

}
