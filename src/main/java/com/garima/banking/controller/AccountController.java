package com.garima.banking.controller;
import com.garima.banking.service.AccountService;

import com.garima.banking.dto.CreateAccountRequest;
import com.garima.banking.dto.AccountResponse;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/v1/accounts")
//This class will handle HTTP/REST requests.
public class AccountController {
    private final AccountService accountService;

    AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    @PostMapping
    public AccountResponse createAccount(@Valid @RequestBody CreateAccountRequest request) {
        return accountService.createAccount(
            request.getHolderName(),
            request.getInitialBalance(),
            request.getAccountType()
        );
    }

    
}
