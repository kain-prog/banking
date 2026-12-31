package com.banking.account.adapter.out.persistence;

import java.util.List;

import org.springframework.stereotype.Component;

import com.banking.account.adapter.out.persistence.entity.AccountEntity;
import com.banking.account.adapter.out.persistence.mapper.AccountMapper;
import com.banking.account.adapter.out.repository.SpringDataAccountRepository;
import com.banking.account.domain.model.Account;
import com.banking.account.domain.port.out.AccountRepositoryPort;

@Component
public class AccountPersistenceAdapter implements AccountRepositoryPort{
    private final SpringDataAccountRepository repository;
    private final AccountMapper mapper;

    public AccountPersistenceAdapter(SpringDataAccountRepository repository, AccountMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Account save(Account account) {
        AccountEntity entity = mapper.toEntity(account);
        AccountEntity savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Account findByAccountNumber(String accountNumber) {
        AccountEntity entity = repository.findByAccountNumber(accountNumber);
        return mapper.toDomain(entity);
    }

    @Override
    public List<Account> findAll() {
        List<AccountEntity> entities = repository.findAll();
        return entities.stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public void deleteByAccountNumber(String accountNumber) {
        var account = repository.findByAccountNumber(accountNumber);
        if (account != null) {
            repository.delete(account);
        }
    }
}
