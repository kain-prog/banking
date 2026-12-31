package com.banking.account.domain.exception;

public class AccountException extends RuntimeException {

    public AccountException(String message) {
        super(message);
    }

    public static void when(boolean condition, String message) {
        
        if(condition) {
            throw new AccountException(message);
        }
    }
}
