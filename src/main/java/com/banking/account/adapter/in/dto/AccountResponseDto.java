package com.banking.account.adapter.in.dto;

import com.banking.account.domain.model.Account;

public record AccountResponseDto (
    String accountNumber,
    String accountHolderName,
    String accountType,
    String balance
) {
    public static AccountResponseDto fromDomain(Account account) {
        return new AccountResponseDto(
            account.getAccountNumber(),
            account.getAccountHolderName(),
            account.getAccountType().name(),
            account.getBalance().toString()
        );
    }
}
