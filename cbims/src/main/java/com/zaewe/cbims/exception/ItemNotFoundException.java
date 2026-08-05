package com.zaewe.cbims.exception;

public class ItemNotFoundException extends RuntimeException{

    public ItemNotFoundException(Long id) {
        super("Could not find the item with this id: " + id);
    }
}
