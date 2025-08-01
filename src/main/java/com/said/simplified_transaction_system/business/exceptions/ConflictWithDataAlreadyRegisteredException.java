package com.said.simplified_transaction_system.business.exceptions;

public class ConflictWithDataAlreadyRegisteredException extends RuntimeException {
    public ConflictWithDataAlreadyRegisteredException(String message) {
        super(message);
    }
}
