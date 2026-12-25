package com.garima.banking.dto;

import java.math.BigDecimal;
import com.garima.banking.entity.AccountType;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;;

public class CreateAccountRequest {
    @NotBlank
    private String holderName;

    @DecimalMin(value = "0.0" , inclusive = true)
    private BigDecimal initialBalance;

    @NotNull
    private AccountType accountType;

    public CreateAccountRequest() {}

    //Getters
    public String getHolderName(){
        return holderName;
    }

     public BigDecimal getInitialBalance(){
        return initialBalance;
    }

    public AccountType getAccountType(){
        return accountType;
    }

    //Setters
    public void setHolderName(String holderName){
        this.holderName = holderName;
    }

    public void setInitialBalance(BigDecimal initialBalance){
        this.initialBalance = initialBalance;
    }

    public void setAccountType(AccountType accountType){
        this.accountType = accountType;
    }
}
