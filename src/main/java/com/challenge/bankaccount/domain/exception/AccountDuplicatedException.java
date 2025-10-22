package com.challenge.bankaccount.domain.exception;

public class AccountDuplicatedException extends RuntimeException {
    public AccountDuplicatedException(String message) {
        super(message);
    }
}
