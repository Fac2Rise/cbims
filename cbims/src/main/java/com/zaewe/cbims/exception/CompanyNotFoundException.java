package com.zaewe.cbims.exception;

public class CompanyNotFoundException extends RuntimeException {
    public CompanyNotFoundException(Long id) {
        super("Could not find the item with this id: " + id);
    }
}
