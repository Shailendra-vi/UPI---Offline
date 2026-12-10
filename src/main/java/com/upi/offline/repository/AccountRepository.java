package com.upi.offline.repository;

import org.springframework.data.repository.CrudRepository;

import com.upi.offline.model.Account;

public interface AccountRepository extends CrudRepository<Account, Long> {
    // Define methods for database operations related to accounts
    Account findByVpa(String vpa);
}