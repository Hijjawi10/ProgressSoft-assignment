package com.bloomberg;

public class InvalidDealException extends RuntimeException {
    public InvalidDealException(String message) {
        super(message);
    }
}