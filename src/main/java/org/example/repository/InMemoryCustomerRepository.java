package org.example.repository;

import org.example.domain.model.Customer;
import java.util.*;

public class InMemoryCustomerRepository implements CustomerRepository {
    private final Map<String, Customer> storage = new HashMap<>();

    @Override
    public void save(Customer customer) {
        storage.put(customer.getId(), customer);
    }

    @Override
    public Optional<Customer> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Customer> findAll() {
        return new ArrayList<>(storage.values());
    }
}
