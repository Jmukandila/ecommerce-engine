package org.example;

import org.example.domain.exception.DomainException;
import org.example.domain.model.*;
import org.example.repository.*;
import org.example.service.*;

public class Main {
    public static void main(String[] args) {
        // 1. Initialisation des repositories (persistance découplée)
        CustomerRepository customerRepo = new InMemoryCustomerRepository();
        ProductRepository productRepo = new InMemoryProductRepository();
        OrderRepository orderRepo = new JsonOrderRepository("orders.json"); // Sauvegarde fichier JSON

        // 2. Injection des dépendances dans les services
        CustomerService customerService = new CustomerService(customerRepo);
        CatalogService catalogService = new CatalogService(productRepo);
        OrderService orderService = new OrderService(orderRepo, customerRepo, productRepo);

        // 3. Création des données de démonstration
        Customer alice = customerService.registerCustomer("C1", "Alice", "alice@mail.com", "10 rue de Paris", CustomerSegment.VIP);
        Product laptop = catalogService.addProduct("SKU-01", "Laptop Pro", Money.of(1000.00, "EUR"), 5);
        Product mouse = catalogService.addProduct("SKU-02", "Souris Sans Fil", Money.of(50.00, "EUR"), 10);

        // 4. Parcours complet d'une commande
        System.out.println("=== CRÉATION ET REMPLISSAGE DE LA COMMANDE ===");
        Order order = orderService.createOrder("ORD-100", alice.getId(), "EUR");
        orderService.addItemToOrder(order.getId(), laptop.getSku(), 1);
        orderService.addItemToOrder(order.getId(), mouse.getSku(), 2);

        PricingStrategy vipPricing = new VipDiscountStrategy();
        ShippingStrategy shipping = new StandardShippingStrategy();

        Money total = orderService.calculateOrderTotal(order.getId(), vipPricing, shipping);
        System.out.println("Sous-total brut : " + order.calculateSubtotal());
        System.out.println("Total final (Remise VIP 10% + Livraison) : " + total);

        // 5. Validation financière et logistique
        orderService.confirmOrder(order.getId());
        System.out.println("Statut après confirmation : " + order.getStatus() + " | Stock Laptop restant : " + laptop.getStock());

        orderService.payOrder(order.getId());
        System.out.println("Statut final : " + order.getStatus());

        // 6. Démonstration de la robustesse (Règle 3 : verrouillage après paiement)
        System.out.println("\n=== TEST DE ROBUSTESSE (MODIFICATION INTERDITE) ===");
        try {
            orderService.addItemToOrder(order.getId(), mouse.getSku(), 1);
        } catch (DomainException e) {
            System.out.println("Exception métier capturée avec succès : " + e.getMessage());
        }
    }
}
