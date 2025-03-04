package com.itm.space.reviewservice.exception;

public class SlotsNotFoundException extends RuntimeException {
    public SlotsNotFoundException(String message) {
        super("Slot not found: " + message);
    }
}