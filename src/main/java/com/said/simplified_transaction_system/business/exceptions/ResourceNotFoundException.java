package com.said.simplified_transaction_system.business.exceptions;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(Object id){
        super("Resource not found with Id " + id );
    }

}
