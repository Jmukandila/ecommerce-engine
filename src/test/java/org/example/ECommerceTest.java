package org.example;

import org.example.domain.exception.*;
import org.example.domain.model.*;
import org.example.repository.*;
import org.example.service.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ECommerceTest {

    private OrderService orderService;
    private CatalogService catalogService;
    private CustomerService customerService;

    @BeforeEach
    void setUp() {
        CustomerRepository customerRepo = new InMemoryCustomerRepository();
        ProductRepository productRepo = new InMemoryProductRepository();
        OrderRepository orderRepo = new InMemoryOrderRepository();

        customerService = new CustomerService(customerRepo);
        catalogService = new CatalogService(productRepo);
        orderService = new OrderService(orderRepo, customerRepo, productRepo);
    }

    @Test
    void testMoneyImmutabilityAndCurrencyCheck() {
        Money m1 = Money.of(50.0, "EUR");
        Money m2 = Money.of(25.0, "EUR");
        Money usd = Money.of(10.0, "USD");

        assertEquals(Money.of(75.0, "EUR"), m1.add(m2));
        assertEquals(Money.of(50.0, "EUR"), m1); // Immuable
        assertThrows(CurrencyMismatchException.class, () -> m1.add(usd));
    }

    @Test
    void testEmptyOrderCannotBeConfirmed() {
        customerService.registerCustomer("C1", "Bob", "bob@mail.com", "Lyon", CustomerSegment.STANDARD);
        Order order = orderService.createOrder("O1", "C1", "EUR");

        assertThrows(DomainException.class, () -> orderService.confirmOrder("O1"));
    }

    @Test
    void testOutOfStockPreventsAddingLine() {
        customerService.registerCustomer("C1", "Bob", "bob@mail.com", "Lyon", CustomerSegment.STANDARD);
        catalogService.addProduct("P1", "Clavier", Money.of(80.0, "EUR"), 2);
        orderService.createOrder("O1", "C1", "EUR");

        assertThrows(OutOfStockException.class, () -> orderService.addItemToOrder("O1", "P1", 5));
    }

    @Test
    void testLockedLifecycleAfterConfirmation() {
        customerService.registerCustomer("C1", "Bob", "bob@mail.com", "Lyon", CustomerSegment.STANDARD);
        catalogService.addProduct("P1", "Clavier", Money.of(80.0, "EUR"), 10);
        orderService.createOrder("O1", "C1", "EUR");
        orderService.addItemToOrder("O1", "P1", 1);
        orderService.confirmOrder("O1");

        assertThrows(InvalidOrderStateException.class, () -> orderService.addItemToOrder("O1", "P1", 1));
    }
}
