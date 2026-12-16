package org.example.domain.model;

public class OrderLine {
    private final Product product;
    private final int quantity;
    private final Money frozenUnitPrice;

    public OrderLine(Product product, int quantity) {
        if (product == null) throw new IllegalArgumentException("Produit obligatoire.");
        if (quantity <= 0) throw new IllegalArgumentException("La quantité doit être strictement positive.");

        this.product = product;
        this.quantity = quantity;
        this.frozenUnitPrice = product.getUnitPrice(); // Prix figé au moment de l'ajout
    }

    public Money getSubtotal() {
        return frozenUnitPrice.multiply(quantity);
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public Money getFrozenUnitPrice() { return frozenUnitPrice; }
}
