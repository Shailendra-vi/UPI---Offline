package com.upi.offline.controller;

import java.math.BigDecimal;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.upi.offline.model.Account;
import com.upi.offline.services.AccountService;

import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class AccountController {

    private final AccountService accountService;


    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    
    @GetMapping("/")
    public String getApiStatus() {
        return "API is running";
    }

    @GetMapping("/packet/{id}")
    public String getPacketWithId(@PathVariable String id) {
        return id;
    }

    @PostMapping("/signup")
    public Account createAccount(@RequestParam String vpa, @RequestParam String accountHolderName, @RequestParam BigDecimal balance) {
        if (!accountService.isValidVpa(vpa)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid VPA format");
        }

        return accountService.createAccount(vpa, accountHolderName, balance);
    }

    @GetMapping("/account/{vpa}")
    public Account getAccountDetails(@PathVariable String vpa) {
        if (!accountService.isValidVpa(vpa)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid VPA format");
        }

        return accountService.getAccountDetails(vpa);
    }

    @PutMapping("/account/{vpa}/update")
    public Account updateAccount(@PathVariable String vpa, @RequestParam String accountHolderName, @RequestParam BigDecimal balance) {
        if (!accountService.isValidVpa(vpa)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid VPA format");
        }

        return accountService.updateAccount(vpa, accountHolderName, balance);
    }

    @DeleteMapping("/account/{vpa}/delete")
    public Account deleteAccount(@PathVariable String vpa) {
        if (!accountService.isValidVpa(vpa)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid VPA format");
        }

        return accountService.deleteAccount(vpa);
    }

}