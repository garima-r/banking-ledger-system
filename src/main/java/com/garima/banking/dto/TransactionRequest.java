package com.garima.banking.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TransactionRequest {
    @NotBlank 
    private String sourceAccountNumber;

    @NotBlank
    private String destinationAccountNumber;

    @NotNull 
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal amount;

    private String description;

    public TransactionRequest(){}

    //Getters
    public String getSourceAccountNumber(){
        return sourceAccountNumber;
    }

    public String getDestinationAccountNumber(){
        return destinationAccountNumber;
    }

    public BigDecimal getAmount(){
        return amount;
    }

    public String getDescription(){
        return description;
    }

    //Setters
    public void setSourceAccountNumber(String sourceAccountNumber){
        this.sourceAccountNumber = sourceAccountNumber;
    }

    public void setDestinationAccountNumber(String destinationAccountNumber){
        this.destinationAccountNumber = destinationAccountNumber;
    }

    public void setAmount(BigDecimal amount){
        this.amount = amount;
    }

    public void setDescription(String description){
        this.description = description;
    }
}
