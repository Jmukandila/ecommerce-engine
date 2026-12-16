package org.example.domain.model;

public interface PricingStrategy {
    Money applyDiscount(Money subtotal, Customer customer);
}
