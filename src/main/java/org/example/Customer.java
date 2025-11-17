package org.example;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String customerId;
    private String name;
    private String email;
    private String phone;
    private Address address;
    private String loyaltyTier; // GOLD, SILVER, BRONZE
    private int loyaltyPoints;
    private List<Order> orderHistory;
    private PaymentMethod preferredPayment;
    public Customer(String customerId, String name, String email, String phone)
    {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.orderHistory = new ArrayList<>();
        this.loyaltyPoints = 0;
        this.loyaltyTier = "BRONZE";
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
    public String getLoyaltyTier() { return loyaltyTier; }
    public void setLoyaltyTier(String loyaltyTier) { this.loyaltyTier = loyaltyTier; }
    public int getLoyaltyPoints() { return loyaltyPoints; }
    public void setLoyaltyPoints(int loyaltyPoints) { this.loyaltyPoints = loyaltyPoints; }
    public List<Order> getOrderHistory() { return orderHistory; }
    public PaymentMethod getPreferredPayment() { return preferredPayment; }
    public void setPreferredPayment(PaymentMethod preferredPayment) { this.preferredPayment = preferredPayment; }


}
