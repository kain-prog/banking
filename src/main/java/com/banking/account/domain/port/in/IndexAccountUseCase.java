package com.banking.account.domain.port.in;

import java.util.List;
import com.banking.account.domain.model.Account;

public interface IndexAccountUseCase {
    List<Account> execute();
}
