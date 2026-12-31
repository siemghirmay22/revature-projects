package com.example.product.exception;

public class DuplicateProductException extends RuntimeException {
    public DuplicateProductException() {
        super("A product with this name and category already exists");
    }
}
