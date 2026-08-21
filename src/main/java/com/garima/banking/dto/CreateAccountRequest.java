package com.garima.banking.dto;

import java.math.BigDecimal;
import com.garima.banking.entity.AccountType;

public class CreateAccountRequest {
    private String holderName;
    private BigDecimal initialBalance;
    private AccountType accountType;

    public String getHolderName(){
        return holderName;
    }

    public void setHolderName(String holderName){
        this.holderName = holderName;
    }

    public BigDecimal getInitialBalance(){
        return initialBalance;
    }

    public void setInitialBalance(BigDecimal initialBalance){
        this.initialBalance = initialBalance;
    }

    public AccountType getAccountType(){
        return accountType;
    }

    public void setAccountType(AccountType accountType){
        this.accountType = accountType;
    }

}
