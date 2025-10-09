package com.saasapp.business_management.exception;

public class BusinessNotFoundException extends RuntimeException {
    public BusinessNotFoundException(Long id) {
        super("Business with ID " + id + " not found");
    }
}
