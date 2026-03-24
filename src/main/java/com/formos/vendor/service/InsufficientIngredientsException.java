package com.formos.vendor.service;

public class InsufficientIngredientsException extends Exception {
    public InsufficientIngredientsException(String message) {
        super(message);
    }
}
