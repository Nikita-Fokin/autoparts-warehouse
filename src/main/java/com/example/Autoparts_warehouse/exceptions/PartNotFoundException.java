package com.example.Autoparts_warehouse.exceptions;

public class PartNotFoundException extends RuntimeException {
    public PartNotFoundException(String message) {
        super(message);
    }
}
