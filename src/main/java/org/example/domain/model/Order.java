package org.example.domain.model;

import org.example.domain.exception.DomainException;
import org.example.domain.exception.InvalidOrderStateException;
import org.example.domain.exception.OutOfStockException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private final String id;
    private final Customer customer;
    private final List<OrderLine> lines = new ArrayList<>();
    private final LocalDateTime createdAt;
    private OrderStatus status;
    private final String currency;

    public Order(String id, Customer customer, String currency) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID commande obligatoire.");
        if (customer == null) throw new IllegalArgumentException("Client obligatoire.");
        if (currency == null || currency.isBlank()) throw new IllegalArgumentException("Devise obligatoire.");

        this.id = id;
        this.customer = customer;
        this.currency = currency;
        this.createdAt = LocalDateTime.now();
        this.status = OrderStatus.DRAFT;
    }

    public void addLine(Product product, int quantity) {
        if (this.status != OrderStatus.DRAFT) {
            throw new InvalidOrderStateException("Impossible de modifier une commande qui n'est plus en brouillon (DRAFT).");
        }
        if (!product.isActive()) {
            throw new DomainException("Le produit '" + product.getLabel() + "' n'est plus actif au catalogue.");
        }
        if (quantity > product.getStock()) {
            throw new OutOfStockException(product.getLabel(), quantity, product.getStock());
        }
        this.lines.add(new OrderLine(product, quantity));
    }

    public Money calculateSubtotal() {
        Money total = Money.zero(this.currency);
        for (OrderLine line : lines) {
            total = total.add(line.getSubtotal());
        }
        return total;
    }

    public Money calculateTotal(PricingStrategy pricingStrategy, ShippingStrategy shippingStrategy) {
        Money subtotal = calculateSubtotal();
        Money discounted = pricingStrategy.applyDiscount(subtotal, this.customer);
        Money shipping = shippingStrategy.calculateShipping(this);
        return discounted.add(shipping);
    }

    public void confirm() {
        if (this.status != OrderStatus.DRAFT) {
            throw new InvalidOrderStateException("Seule une commande DRAFT peut être confirmée.");
        }
        if (this.lines.isEmpty()) {
            throw new DomainException("Impossible de confirmer une commande vide.");
        }
        // Décrémentation des stocks lors de la confirmation
        for (OrderLine line : lines) {
            line.getProduct().decreaseStock(line.getQuantity());
        }
        this.status = OrderStatus.CONFIRMED;
    }

    public void pay() {
        if (this.status != OrderStatus.CONFIRMED) {
            throw new InvalidOrderStateException("La commande doit être CONFIRMED avant d'être payée.");
        }
        this.status = OrderStatus.PAID;
    }

    public void cancel() {
        if (this.status == OrderStatus.PAID) {
            throw new InvalidOrderStateException("Impossible d'annuler une commande déjà payée.");
        }
        if (this.status == OrderStatus.CONFIRMED) {
            // Restitution du stock si la commande avait été confirmée
            for (OrderLine line : lines) {
                line.getProduct().increaseStock(line.getQuantity());
            }
        }
        this.status = OrderStatus.CANCELLED;
    }

    public String getId() { return id; }
    public Customer getCustomer() { return customer; }
    public List<OrderLine> getLines() { return Collections.unmodifiableList(lines); }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public OrderStatus getStatus() { return status; }
}
