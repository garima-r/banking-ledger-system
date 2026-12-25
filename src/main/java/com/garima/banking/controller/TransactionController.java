package com.garima.banking.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.garima.banking.service.TransactionService;

import jakarta.validation.Valid;

import com.garima.banking.dto.TransactionRequest;
import com.garima.banking.dto.TransactionResponse;

@RestController 
@RequestMapping("/api/v1/transactions")
public class TransactionController {
    private final TransactionService  transactionService;

    public TransactionController(TransactionService transactionService){
        this.transactionService = transactionService;
    }

    @PostMapping 
    public ResponseEntity<TransactionResponse> createTransaction(@Valid @RequestBody TransactionRequest request){
        TransactionResponse response = transactionService.createTransaction(request);
        // Note :
        // When using ResponseEntity, we explicitly control the HTTP response.accountController.accountRepository
        // We will be using 201 Created insated of 200 for account or transaction created.
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
