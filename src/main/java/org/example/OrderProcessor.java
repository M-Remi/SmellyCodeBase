package org.example;
// File: OrderProcessor.java
import java.util.List;
import java.util.ArrayList;

public class OrderProcessor {
    private List<Order2> orders = new ArrayList<>();
    private Inventory inventory;

    public OrderProcessor(Inventory inventory) {
        this.inventory = inventory;
    }

    public void processOrder(Customer2 customer, int quantity, String productName) {
        // Feature Envy: Accessing customer details and inventory data heavily
        String customerName = customer.getName();
        String customerEmail = customer.getEmail();
        int availableStock = inventory.getStock(productName);

        System.out.println("Processing order for " + customerName + ": " + quantity + " " + productName + "(s)");

        if (availableStock >= quantity) {
            inventory.reduceStock(productName, quantity);
            Order2 order = new Order2(quantity, productName, customerName, customerEmail);
            orders.add(order);

            EmailService emailService = new EmailService();
            emailService.sendOrderConfirmation(customerEmail, productName, quantity);
        } else {
            System.out.println("Not enough stock for " + productName + ". Available: " + availableStock);
        }
    }

    public void printOrders() {
        System.out.println("\n--- All Orders ---");
        for (Order2 order : orders) {
            System.out.println(order);
        }
    }

    // Feature Envy: Counting orders per customer by accessing Order fields directly
    public int countOrdersForCustomer(Customer2 customer) {
        int count = 0;
        for (Order2 order : orders) {
            if (order.getCustomerName().equals(customer.getName())) {
                count++;
            }
        }
        return count;
    }
}
