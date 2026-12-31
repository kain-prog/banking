package com.banking.account.application.service;

import org.springframework.stereotype.Service;

import com.banking.account.domain.exception.AccountException;
import com.banking.account.domain.model.Account;
import com.banking.account.domain.port.in.ShowAccountUseCase;
import com.banking.account.domain.port.out.AccountRepositoryPort;

@Service
public class ShowAccountService implements ShowAccountUseCase {
    
    private final AccountRepositoryPort accountRepositoryPort;

    public ShowAccountService(AccountRepositoryPort accountRepositoryPort) {
        this.accountRepositoryPort = accountRepositoryPort;
    }

    @Override
    public Account execute(String accountNumber){
     
        var response = this.accountRepositoryPort.findByAccountNumber(accountNumber);

        if(response == null){
            throw new AccountException("Account not found");
        }

        return response;
    
    }
    
}
