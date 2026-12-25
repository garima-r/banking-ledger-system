package com.garima.banking.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.garima.banking.entity.TransactionStatus;
import com.garima.banking.entity.TransactionType;


public class TransactionResponse {
    private String transactionReference;
    private String sourceAccountNumber;
    private String destinationAccountNumber;
    private BigDecimal amount;
    private TransactionType type;
    private TransactionStatus status;
    private String description;
    private String failureReason;
    private LocalDateTime createdAt;

    public TransactionResponse(){}

    //Getters
    public String getTransactionReference(){
        return transactionReference;
    }

    public String getSourceAccountNumber(){
        return sourceAccountNumber;
    }

    public String getDestinationAccountNumber(){
        return destinationAccountNumber;
    }

    public BigDecimal getAmount(){
        return amount;
    }

    public TransactionType getType(){
        return type;
    }

    public TransactionStatus getStatus(){
        return status;
    }

    public String getDescription(){
        return description;
    }

    public String getFailureReason(){
        return failureReason;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    //Setters
    public void setTransactionReference(String transactionReference){
        this.transactionReference = transactionReference;
    }

    public void setSourceAccountNumber(String sourceAccountNumber){
        this.sourceAccountNumber = sourceAccountNumber;
    }

    public void setDestinationAccountNumber(String destinationAccountNumber){
        this.destinationAccountNumber = destinationAccountNumber;
    }

    public void setAmount(BigDecimal amount){
        this.amount = amount;
    }

    public void setType(TransactionType type){
        this.type = type;
    }

    public void setStatus(TransactionStatus status){
        this.status = status;
    }

    public void setDescription(String description){
        this.description = description;
    }
    
    public void setFailureReason(String failureReason){
        this.failureReason = failureReason;
    }

    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }
}
