package com.upi.offline.model;

import java.math.BigDecimal;

import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;


@Table(name = "accounts")
public class Account {
    
    @NotEmpty
    private String vpa;

    @NotEmpty
    private String accountHolderName;

    private BigDecimal balance;

    private Long version;

    public Account() {
    }

    public Account(String vpa, String accountHolderName, BigDecimal balance) {
        this.vpa = vpa;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public String getVpa() { return vpa; }
    public void setVpa(String vpa) { this.vpa = vpa; }

    public String getAccountHolderName() { return accountHolderName; }
    public void setAccountHolderName(String accountHolderName) { this.accountHolderName = accountHolderName; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }

}
