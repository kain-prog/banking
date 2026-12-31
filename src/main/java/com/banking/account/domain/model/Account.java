package com.banking.account.domain.model;

import java.math.BigDecimal;
import java.util.UUID;

import lombok.Getter;


@Getter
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

    public void generateAccountNumber() {
        UUID id = UUID.randomUUID();
        this.accountNumber = id.toString().substring(0, 20);
    }

    public void updateHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public void debit() {

    }

    public void credit() {

    }
}
