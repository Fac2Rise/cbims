package com.zaewe.cbims.exception;

public class InvoiceNotFoundException extends RuntimeException {

    public InvoiceNotFoundException(Long id) {
        super("Could not find the invoice with this id: " + id);
    }}
