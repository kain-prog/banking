package com.banking.account.domain.port.in;

import com.banking.account.domain.model.Account;

public interface PutAccountUseCase {
    public Account execute(String accountId, String accountHolderName);
}
