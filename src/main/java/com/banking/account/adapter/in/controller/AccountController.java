package com.banking.account.adapter.in.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.account.adapter.in.dto.AccountResponseDto;
import com.banking.account.adapter.in.dto.CreateAccountRequestDto;
import com.banking.account.adapter.in.dto.PutAccountRequestDto;
import com.banking.account.domain.model.Account;
import com.banking.account.domain.port.in.CreateAccountUseCase;
import com.banking.account.domain.port.in.DeleteAccountUseCase;
import com.banking.account.domain.port.in.IndexAccountUseCase;
import com.banking.account.domain.port.in.PutAccountUseCase;
import com.banking.account.domain.port.in.ShowAccountUseCase;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {
    
    private final CreateAccountUseCase createAccountUseCase;
    private final IndexAccountUseCase indexAccountUseCase;
    private final ShowAccountUseCase showAccountUseCase;
    private final PutAccountUseCase putAccountUseCase;
    private final DeleteAccountUseCase deleteAccountUseCase;

    public AccountController(
        CreateAccountUseCase createAccountUseCase,
        IndexAccountUseCase indexAccountUseCase,
        ShowAccountUseCase showAccountUseCase,
        PutAccountUseCase putAccountUseCase,
        DeleteAccountUseCase deleteAccountUseCase
    ) {
        this.createAccountUseCase = createAccountUseCase;
        this.indexAccountUseCase = indexAccountUseCase;
        this.showAccountUseCase = showAccountUseCase;
        this.putAccountUseCase = putAccountUseCase;
        this.deleteAccountUseCase = deleteAccountUseCase;
    }

    @GetMapping()
    public ResponseEntity<List<AccountResponseDto>> index() {
        List<Account> accounts = this.indexAccountUseCase.execute();
        return ResponseEntity.ok(accounts.stream().map(AccountResponseDto::fromDomain).collect(java.util.stream.Collectors.toList()));
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountResponseDto> show(@PathVariable String accountNumber) {
        Account account = this.showAccountUseCase.execute(accountNumber);
        return ResponseEntity.ok(AccountResponseDto.fromDomain(account));
    }

    @PostMapping()
    public ResponseEntity<AccountResponseDto> create(@RequestBody @Validated CreateAccountRequestDto request) {

        Account accountToCreate = new Account(
            null,
            "",
            request.accountHolderName(),
            request.accountType(),
            new BigDecimal(request.initialBalance()),
            null
        );

        var createdAccount = this.createAccountUseCase.execute(accountToCreate);
        return ResponseEntity.ok(AccountResponseDto.fromDomain(createdAccount));
    }


    @PutMapping("/{accountNumber}")
    public ResponseEntity<AccountResponseDto> update(@PathVariable String accountNumber, @RequestBody @Validated PutAccountRequestDto request) {
        var updatedAccount = this.putAccountUseCase.execute(accountNumber, request.accountHolderName());
        return ResponseEntity.ok(AccountResponseDto.fromDomain(updatedAccount));
    }

    @DeleteMapping("/{accountNumber}")
    public ResponseEntity<Void> delete(@PathVariable String accountNumber) {
        this.deleteAccountUseCase.execute(accountNumber);
        return ResponseEntity.noContent().build();
    }

}
