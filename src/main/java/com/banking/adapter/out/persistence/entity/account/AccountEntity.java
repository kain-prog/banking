package com.banking.adapter.out.persistence.entity.account;

import java.math.BigDecimal;
import java.util.UUID;

import com.banking.domain.model.account.AccountType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "accounts")
@NoArgsConstructor
public class AccountEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Getter
    private UUID id;

    @Column(name = "account_number", unique = true, nullable = false, length = 20)
    @Getter
    @Setter
    private String accountNumber;

    @Column(name = "account_holder_name", nullable = false, length = 100)
    @Getter
    @Setter
    private String accountHolderName;

    @Column(name = "account_type", nullable = false, length = 30)
    @Enumerated(EnumType.STRING)
    @Getter
    @Setter
    private AccountType accountType;

    @Column(nullable = false, precision = 19, scale = 4)
    @Getter
    @Setter
    private BigDecimal balance;

    @Version
    @Getter
    @Setter
    private Long version;

}
