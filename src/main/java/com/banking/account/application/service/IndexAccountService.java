package com.banking.account.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.banking.account.domain.model.Account;
import com.banking.account.domain.port.in.IndexAccountUseCase;
import com.banking.account.domain.port.out.AccountRepositoryPort;

@Service
public class IndexAccountService implements IndexAccountUseCase {
    private final AccountRepositoryPort accountRepositoryPort;

    public IndexAccountService(AccountRepositoryPort accountRepositoryPort) {
        this.accountRepositoryPort = accountRepositoryPort;
    }

    @Override
    public List<Account> execute() {
        var response = this.accountRepositoryPort.findAll();
        return response;
    }
    
}
