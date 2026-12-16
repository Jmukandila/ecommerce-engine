package org.example.domain.model;

public class Customer {
    private final String id;
    private String name;
    private String email;
    private String shippingAddress;
    private CustomerSegment segment;

    public Customer(String id, String name, String email, String shippingAddress, CustomerSegment segment) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("L'ID client est obligatoire.");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Le nom est obligatoire.");
        if (email == null || !email.contains("@")) throw new IllegalArgumentException("Email invalide.");
        if (shippingAddress == null || shippingAddress.isBlank()) throw new IllegalArgumentException("Adresse requise.");

        this.id = id;
        this.name = name;
        this.email = email;
        this.shippingAddress = shippingAddress;
        this.segment = (segment != null) ? segment : CustomerSegment.STANDARD;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getShippingAddress() { return shippingAddress; }
    public CustomerSegment getSegment() { return segment; }
    public void setSegment(CustomerSegment segment) { this.segment = segment; }
}
