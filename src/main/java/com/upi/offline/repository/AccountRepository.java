package com.upi.offline.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.upi.offline.model.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
    // Define methods for database operations related to accounts
    Account findByVpa(String vpa);
}