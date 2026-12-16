package org.example.service;

import org.example.domain.exception.DomainException;
import org.example.domain.model.*;
import org.example.repository.CustomerRepository;
import org.example.repository.OrderRepository;
import org.example.repository.ProductRepository;

public class OrderService {
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, CustomerRepository customerRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    public Order createOrder(String orderId, String customerId, String currency) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new DomainException("Client introuvable : " + customerId));
        Order order = new Order(orderId, customer, currency);
        orderRepository.save(order);
        return order;
    }

    public void addItemToOrder(String orderId, String productSku, int quantity) {
        Order order = getOrder(orderId);
        Product product = productRepository.findById(productSku)
                .orElseThrow(() -> new DomainException("Produit introuvable : " + productSku));
        order.addLine(product, quantity);
        orderRepository.save(order);
    }

    public Money calculateOrderTotal(String orderId, PricingStrategy pricing, ShippingStrategy shipping) {
        Order order = getOrder(orderId);
        return order.calculateTotal(pricing, shipping);
    }

    public void confirmOrder(String orderId) {
        Order order = getOrder(orderId);
        order.confirm();
        for (OrderLine line : order.getLines()) {
            productRepository.save(line.getProduct());
        }
        orderRepository.save(order);
    }

    public void payOrder(String orderId) {
        Order order = getOrder(orderId);
        order.pay();
        orderRepository.save(order);
    }

    public Order getOrder(String orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new DomainException("Commande introuvable : " + orderId));
    }
}
