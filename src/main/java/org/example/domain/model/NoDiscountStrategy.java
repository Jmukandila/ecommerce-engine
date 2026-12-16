package org.example.domain.model;

public class NoDiscountStrategy implements PricingStrategy {
    @Override
    public Money applyDiscount(Money subtotal, Customer customer) {
        return subtotal;
    }
}
