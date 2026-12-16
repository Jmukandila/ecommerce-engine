package org.example.domain.model;

import org.example.domain.exception.OutOfStockException;

public class Product {
    private final String sku;
    private String label;
    private Money unitPrice;
    private boolean active;
    private int stock;

    public Product(String sku, String label, Money unitPrice, int stock) {
        if (sku == null || sku.isBlank()) throw new IllegalArgumentException("SKU obligatoire.");
        if (label == null || label.isBlank()) throw new IllegalArgumentException("Libellé obligatoire.");
        if (unitPrice == null || unitPrice.isNegative()) throw new IllegalArgumentException("Prix invalide.");
        if (stock < 0) throw new IllegalArgumentException("Le stock ne peut pas être négatif.");

        this.sku = sku;
        this.label = label;
        this.unitPrice = unitPrice;
        this.stock = stock;
        this.active = true;
    }

    public void decreaseStock(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantité doit être > 0.");
        if (quantity > this.stock) {
            throw new OutOfStockException(this.label, quantity, this.stock);
        }
        this.stock -= quantity;
    }

    public void increaseStock(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantité doit être > 0.");
        this.stock += quantity;
    }

    public String getSku() { return sku; }
    public String getLabel() { return label; }
    public Money getUnitPrice() { return unitPrice; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public int getStock() { return stock; }
}
