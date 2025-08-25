package com.sofka.technical.test.service;

import com.sofka.technical.test.model.Account;
import com.sofka.technical.test.model.dto.AccountDTO;

import java.util.List;

public interface AccountService {
    List<Account> findAll();
    
    Account findById(String id);
    
    Account create(AccountDTO accountDTO);
    
    Account update(String id, Account account);
    
    void delete(String id);
    
    Account findByAccountNumber(String accountNumber);
}
