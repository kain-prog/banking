package com.banking.account.adapter.in.dto;
import com.banking.account.domain.model.AccountType;

public record CreateAccountRequestDto(
    String accountHolderName,
    AccountType accountType,
    String initialBalance
) {}