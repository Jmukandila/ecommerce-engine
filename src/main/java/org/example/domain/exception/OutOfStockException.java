package org.example.domain.exception;

public class OutOfStockException extends DomainException {
    public OutOfStockException(String productName, int requested, int available) {
        super("Stock insuffisant pour '" + productName + "' : demandé " + requested + ", disponible " + available);
    }
}
