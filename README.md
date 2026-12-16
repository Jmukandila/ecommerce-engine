# Moteur E-Commerce — Projet POO Avancée

## Architecture du projet
Le projet est structuré en 4 couches strictement découplées (package `org.example`) :
- `domain.model` : Entités (`Customer`, `Product`, `Order`, `OrderLine`), Objet Valeur immuable (`Money`) et Stratégies (`PricingStrategy`, `ShippingStrategy`).
- `domain.exception` : Hiérarchie d'exceptions métier (`DomainException`, `OutOfStockException`, `InvalidOrderStateException`, `CurrencyMismatchException`).
- `repository` : Contrats génériques (`Repository<T, ID>`) et implémentations découplées (`InMemory*Repository`, `JsonOrderRepository`).
- `service` : Orchestration des cas d'utilisation (`CustomerService`, `CatalogService`, `OrderService`).

## Exécution et Tests
- **Démonstration complète** : Exécuter `org.example.Main` (génère automatiquement le fichier `orders.json`).
- **Tests automatisés** : Lancer `mvn test` ou exécuter `org.example.ECommerceTest` via JUnit 5.
