package com.garima.banking.controller;
import com.garima.banking.service.AccountService;

import com.garima.banking.dto.CreateAccountRequest;
import com.garima.banking.dto.AccountResponse;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;



@RestController
@RequestMapping("/api/v1/accounts")
//This class will handle HTTP/REST requests.
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    @GetMapping("/{accountNumber}")
    public AccountResponse getAccount(@PathVariable("accountNumber") String accountNumber){
        return accountService.getAccount(accountNumber);
    }

    @GetMapping
    public List<AccountResponse> getAllAccounts(){
        return accountService.getAllAccounts();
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
