package com.banking.domain.model.account;

import java.math.BigDecimal;
import java.util.UUID;

import com.banking.adapter.out.persistence.entity.account.AccountType;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class Account {

    private UUID id;
    private String accountNumber;
    private String accountHolderName;
    private AccountType accountType;
    private BigDecimal balance;
    private Long version;

    public Account(UUID id, String accountNumber, String accountHolderName, AccountType accountType, BigDecimal balance, Long version) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.accountType = accountType;
        this.balance = balance;
        this.version = version;
    }

    public void debit() {

    }

    public void credit() {

    }
    

}
