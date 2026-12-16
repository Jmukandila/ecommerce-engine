package org.example.domain.model;

public interface ShippingStrategy {
    Money calculateShipping(Order order);
}
