package com.banking.account.application.service;

import org.springframework.stereotype.Service;

import com.banking.account.domain.exception.AccountException;
import com.banking.account.domain.model.Account;
import com.banking.account.domain.port.in.PutAccountUseCase;
import com.banking.account.domain.port.out.AccountRepositoryPort;

@Service
public class PutAccountService implements PutAccountUseCase {

    private final AccountRepositoryPort accountRepositoryPort;

    public PutAccountService(AccountRepositoryPort accountRepositoryPort) {
        this.accountRepositoryPort = accountRepositoryPort;
    }
    
    @Override
    public Account execute(String accountNumber, String accountHolderName) {

        var account = this.accountRepositoryPort.findByAccountNumber(accountNumber);
        
        if(account == null){
            AccountException.when(account == null, "Account not found");
            return null;
        }
        
        account.updateHolderName(accountHolderName);
        
        return this.accountRepositoryPort.save(account);
    }
}
