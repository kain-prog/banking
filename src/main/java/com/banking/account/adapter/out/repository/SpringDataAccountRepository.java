package com.banking.account.adapter.out.repository;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.banking.account.adapter.out.persistence.entity.AccountEntity;

public interface SpringDataAccountRepository extends JpaRepository<AccountEntity, UUID> {
    AccountEntity findByAccountNumber(String accountNumber);
}
