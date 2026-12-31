package com.banking.account.application.service;

import org.springframework.stereotype.Service;

import com.banking.account.domain.port.in.DeleteAccountUseCase;
import com.banking.account.domain.port.out.AccountRepositoryPort;

@Service
public class DeleteAccountService implements DeleteAccountUseCase {
    
    private final AccountRepositoryPort accountRepositoryPort;

    public DeleteAccountService(AccountRepositoryPort accountRepositoryPort) {
        this.accountRepositoryPort = accountRepositoryPort;
    }

    @Override
    public void execute(String accountNumber) {
        this.accountRepositoryPort.deleteByAccountNumber(accountNumber);
    }

}
