package com.sofka.technical.test.exception;

public class AccountException extends RuntimeException{
    public AccountException(String message) {
        super(message);
    }
}