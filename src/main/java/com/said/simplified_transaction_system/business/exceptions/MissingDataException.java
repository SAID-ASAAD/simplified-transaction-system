package com.said.simplified_transaction_system.business.exceptions;

public class MissingDataException extends RuntimeException {
    public MissingDataException(String msg) {
        super(msg);
    }
}
