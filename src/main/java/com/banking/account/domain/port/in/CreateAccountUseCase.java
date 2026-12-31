package com.banking.account.domain.port.in;

import com.banking.account.domain.model.Account;

public interface CreateAccountUseCase {
    Account execute(Account account);
}
