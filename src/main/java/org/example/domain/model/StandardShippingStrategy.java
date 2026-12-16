package org.example.domain.model;

import java.math.BigDecimal;

public class StandardShippingStrategy implements ShippingStrategy {
    @Override
    public Money calculateShipping(Order order) {
        Money subtotal = order.calculateSubtotal();
        if (subtotal.getAmount().compareTo(BigDecimal.valueOf(100)) >= 0) {
            return Money.zero(subtotal.getCurrency());
        }
        return Money.of(5.00, subtotal.getCurrency());
    }
}
