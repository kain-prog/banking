package com.banking.account.domain.port.out;

import java.util.List;

import com.banking.account.domain.model.Account;

public interface AccountRepositoryPort {
    public Account save(Account account);
    public List<Account> findAll();
    public Account findByAccountNumber(String accountNumber);
    public void deleteByAccountNumber(String accountNumber);
}
