package com.banking.account.domain.port.in;

import com.banking.account.domain.model.Account;

public interface ShowAccountUseCase {
    Account execute(String accountNumber);
}
