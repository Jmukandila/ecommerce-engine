package org.example.domain.exception;

public class CurrencyMismatchException extends DomainException {
    public CurrencyMismatchException(String expectedCurrency, String actualCurrency) {
        super("Incompatibilité de devises : impossible d'opérer entre " + expectedCurrency + " et " + actualCurrency);
    }
}
