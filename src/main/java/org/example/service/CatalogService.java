package org.example.service;

import org.example.domain.exception.DomainException;
import org.example.domain.model.Money;
import org.example.domain.model.Product;
import org.example.repository.ProductRepository;

public class CatalogService {
    private final ProductRepository productRepository;

    public CatalogService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product addProduct(String sku, String label, Money price, int stock) {
        Product product = new Product(sku, label, price, stock);
        productRepository.save(product);
        return product;
    }

    public Product getProduct(String sku) {
        return productRepository.findById(sku)
                .orElseThrow(() -> new DomainException("Produit introuvable : " + sku));
    }
}
