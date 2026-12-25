package com.garima.banking.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "transaction_reference", nullable = false, unique = true)
    private String transactionReference;

    @Column(name = "source_account_id", nullable = false)
    private Long sourceAccountId;

    @Column(name = "destination_account_id", nullable = false)
    private Long destinationAccountId;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionStatus status;

    @Column(length = 500)
    private String description;

    @Column(name = "failure_reason", length=500)
    private String failureReason;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    //Constructor
    public Transaction(){}

    //Getters
    public Long getId(){
        return id;
    }

    public String getTransactionReference(){
        return transactionReference;
    }

    public Long getSourceAccountId(){
        return sourceAccountId;
    }

    public Long getDestinationAccountId(){
        return destinationAccountId;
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

    public void setSourceAccountId(Long sourceAccountId){
        this.sourceAccountId = sourceAccountId;
    }

    public void setDestinationAccountId(Long destinationAccountId){
        this.destinationAccountId = destinationAccountId;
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
