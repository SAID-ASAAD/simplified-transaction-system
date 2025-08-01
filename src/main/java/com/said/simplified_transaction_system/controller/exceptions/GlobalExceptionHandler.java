package com.said.simplified_transaction_system.controller.exceptions;

import com.said.simplified_transaction_system.business.exceptions.ConflictWithDataAlreadyRegisteredException;
import com.said.simplified_transaction_system.business.exceptions.MissingDataException;
import com.said.simplified_transaction_system.business.exceptions.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MissingDataException.class)
    public ResponseEntity<StandardError> missingData(MissingDataException e, HttpServletRequest request) {
        String error =  "Missing mandatory data";
        HttpStatus status = HttpStatus.BAD_REQUEST;
        StandardError err = new StandardError(Instant.now(), status.value(), error, e.getMessage(), request.getRequestURI());
        return ResponseEntity.status(status).body(err);
    }

    @ExceptionHandler(ConflictWithDataAlreadyRegisteredException.class)
    public ResponseEntity<StandardError> dataConflict(ConflictWithDataAlreadyRegisteredException e, HttpServletRequest request) {
        String error =  "The email or the cpf-cnpj entered is already registered in the system";
        HttpStatus status = HttpStatus.CONFLICT;
        StandardError err = new StandardError(Instant.now(), status.value(), error, e.getMessage(), request.getRequestURI());
        return ResponseEntity.status(status).body(err);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<StandardError> resourceNotFound(ResourceNotFoundException e, HttpServletRequest request) {
        String error = "Resource not found";
        HttpStatus status = HttpStatus.NOT_FOUND;
        StandardError err = new StandardError(Instant.now(), status.value(), error, e.getMessage(), request.getRequestURI());
        return ResponseEntity.status(status).body(err);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<StandardError> resourceNotFound(HttpServletRequest request) {
        String error = "Invalid user type";
        HttpStatus status = HttpStatus.BAD_REQUEST;
        StandardError err = new StandardError(Instant.now(), status.value(), error, "Ensure that you typed correctly (in uppercase) the user type. [COMMON, SELLER]", request.getRequestURI());
        return ResponseEntity.status(status).body(err);
    }

}
