package com.banking.account.domain.port.in;

public interface DeleteAccountUseCase {
    public void execute(String accountNumber);
}
