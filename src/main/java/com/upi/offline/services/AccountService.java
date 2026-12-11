package com.upi.offline.services;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.upi.offline.model.Account;
import com.upi.offline.repository.AccountRepository;


@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
    
    public List<Account> getAllAccounts() {
        List<Account> accounts = new ArrayList<>();
        accountRepository.findAll().forEach(accounts::add);
        return accounts;
    }

    public Account getAccountDetails(String vpa) {
        // Implement logic to retrieve account details based on VPA
        if (!isValidVpa(vpa)) {
            throw new IllegalArgumentException("Invalid VPA format");
        }
        Account account = accountRepository.findByVpa(vpa);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        return account;
    }

    public Account createAccount(String vpa, String accountHolderName, BigDecimal balance) {
        // Implement logic to create a new account
        if (!isValidVpa(vpa)) {
            throw new IllegalArgumentException("Invalid VPA format");
        }

        if (balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        Account account = new Account(vpa, accountHolderName, balance);
        accountRepository.save(account);
        
        return account;
    }

    public Account updateAccount(String vpa, String accountHolderName, BigDecimal balance) {
        // Implement logic to update an existing account
        if (!isValidVpa(vpa)) {
            throw new IllegalArgumentException("Invalid VPA format");
        }

        if (balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        Account account = accountRepository.findByVpa(vpa);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        account.setAccountHolderName(accountHolderName);
        account.setBalance(balance);
        accountRepository.save(account);
        return account;
    }

    public Account deleteAccount(String vpa) {
        // Implement logic to delete an account based on VPA
        if (!isValidVpa(vpa)) {
            throw new IllegalArgumentException("Invalid VPA format");
        }
        Account account = accountRepository.findByVpa(vpa);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        accountRepository.delete(account);
        return account;
    }

    public boolean isValidVpa(String vpa) {
        // Implement logic to validate the VPA format
        return vpa != null && vpa.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+$");
    }
    
}
