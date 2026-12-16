package org.example.domain.model;

public class VipDiscountStrategy implements PricingStrategy {
    @Override
    public Money applyDiscount(Money subtotal, Customer customer) {
        if (customer.getSegment() == CustomerSegment.VIP) {
            return subtotal.applyPercentageDiscount(10.0);
        }
        return subtotal;
    }
}
