package com.banking.account.application.service;

import org.springframework.stereotype.Service;

import com.banking.account.domain.model.Account;
import com.banking.account.domain.port.out.AccountRepositoryPort;
import com.banking.account.domain.port.in.CreateAccountUseCase;

@Service
public class CreateAccountService implements CreateAccountUseCase {
    
    private final AccountRepositoryPort accountRepositoryPort;

    public CreateAccountService(AccountRepositoryPort accountRepositoryPort) {
        this.accountRepositoryPort = accountRepositoryPort;
    }

    @Override
    public Account execute(Account account){
        account.generateAccountNumber();

        var response = this.accountRepositoryPort.save(account);
        return response;
    }

}
