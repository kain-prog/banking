package com.banking.adapter.out.persistence.mapper;

import org.springframework.stereotype.Component;

import com.banking.adapter.out.persistence.entity.account.AccountEntity;
import com.banking.domain.model.account.Account;

@Component
public class AccountMapper {

    public Account toDomain(AccountEntity entity) {

        if (entity == null) return null;

        return new Account(
            entity.getId(),
            entity.getAccountNumber(),
            entity.getAccountHolderName(),
            entity.getAccountType(),
            entity.getBalance(),
            entity.getVersion()
        );
    }

    public AccountEntity toEntity(Account domain) {

        if (domain == null) return null;

        AccountEntity entity = new AccountEntity();
        entity.setAccountNumber(domain.getAccountNumber());
        entity.setAccountHolderName(domain.getAccountHolderName());
        entity.setAccountType(domain.getAccountType());
        entity.setBalance(domain.getBalance());
        entity.setVersion(domain.getVersion());

        return entity;
    }

}
