package org.example.repository;

import org.example.domain.model.Product;
import java.util.*;

public class InMemoryProductRepository implements ProductRepository {
    private final Map<String, Product> storage = new HashMap<>();

    @Override
    public void save(Product product) {
        storage.put(product.getSku(), product);
    }

    @Override
    public Optional<Product> findById(String sku) {
        return Optional.ofNullable(storage.get(sku));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(storage.values());
    }
}
