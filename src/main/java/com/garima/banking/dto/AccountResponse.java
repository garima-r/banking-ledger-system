package com.garima.banking.dto;

import com.garima.banking.entity.AccountType;
import com.garima.banking.entity.AccountStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AccountResponse {
    private String accountNumber;
    private String holderName;
    private BigDecimal balance;
    private AccountType accountType;
    private AccountStatus status;
    private LocalDateTime createdAt;

    //Getters
    public String getAccountNumber(){
        return accountNumber;
    }

    public String getHolderName(){
        return holderName;
    }

    public BigDecimal getBalance(){
        return balance;
    }

    public AccountType getAccountType(){
        return accountType;
    }

    public AccountStatus getStatus(){
        return status;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    //Setters
    public void setAccountNumber(String accountNumber){
        this.accountNumber = accountNumber;
    }

    public void setHolderName(String holderName){
        this.holderName = holderName;
    }

    public void setBalance(BigDecimal balance){
        this.balance = balance;
    }

    public void setAccountType(AccountType accountType){
        this.accountType = accountType;
    }

    public void setStatus(AccountStatus status){
        this.status = status;
    }

    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }
}
