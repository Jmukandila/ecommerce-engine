package org.example.service;

import org.example.domain.exception.DomainException;
import org.example.domain.model.Customer;
import org.example.domain.model.CustomerSegment;
import org.example.repository.CustomerRepository;

public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer registerCustomer(String id, String name, String email, String address, CustomerSegment segment) {
        Customer customer = new Customer(id, name, email, address, segment);
        customerRepository.save(customer);
        return customer;
    }

    public Customer getCustomer(String id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new DomainException("Client introuvable : " + id));
    }
}
