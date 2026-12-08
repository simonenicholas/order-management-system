package com.company.ordermanagementsystem.exception;

public class  ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
