package org.example.repository;

import org.example.domain.model.Order;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class JsonOrderRepository implements OrderRepository {
    private final Map<String, Order> cache = new HashMap<>();
    private final Path filePath;

    public JsonOrderRepository(String fileName) {
        this.filePath = Paths.get(fileName);
    }

    @Override
    public void save(Order order) {
        cache.put(order.getId(), order);
        writeToFile();
    }

    @Override
    public Optional<Order> findById(String id) {
        return Optional.ofNullable(cache.get(id));
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>(cache.values());
    }

    private void writeToFile() {
        StringBuilder json = new StringBuilder("[\n");
        List<Order> orders = findAll();
        for (int i = 0; i < orders.size(); i++) {
            Order o = orders.get(i);
            json.append(String.format(
                    "  {\"id\": \"%s\", \"customer\": \"%s\", \"status\": \"%s\", \"subtotal\": \"%s\"}",
                    o.getId(), o.getCustomer().getName(), o.getStatus(), o.calculateSubtotal()
            ));
            if (i < orders.size() - 1) json.append(",");
            json.append("\n");
        }
        json.append("]");
        try {
            Files.writeString(filePath, json.toString());
        } catch (IOException e) {
            throw new RuntimeException("Erreur d'écriture dans le fichier JSON", e);
        }
    }
}
