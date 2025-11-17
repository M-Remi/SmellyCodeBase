package org.example;

// File: MainApp.java
public class MainApp {
    public static void main(String[] args) {
        Customer2 customer1 = new Customer2("Alice", "alice@example.com");
        Customer2 customer2 = new Customer2("Bob", "bob@example.com");
        Customer2 customer3 = new Customer2("Charlie", "charlie@example.com");

        Inventory inventory = new Inventory();
        OrderProcessor orderProcessor = new OrderProcessor(inventory);

        // Simulate multiple orders (Feature Envy: MainApp accesses Customer & Inventory indirectly)
        orderProcessor.processOrder(customer1, 2, "Laptop");
        orderProcessor.processOrder(customer2, 5, "Mouse");
        orderProcessor.processOrder(customer3, 1, "Keyboard");
        orderProcessor.processOrder(customer1, 3, "Mouse");
        orderProcessor.processOrder(customer2, 1, "Laptop");

        // Print all orders
        orderProcessor.printOrders();

        // Customer management (Feature Envy: MainApp accesses Customer list directly)
        CustomerManager manager = new CustomerManager();
        manager.addCustomer(customer1);
        manager.addCustomer(customer2);
        manager.addCustomer(customer3);

        System.out.println("All customers:");
        for (Customer2 customer : manager.getAllCustomers()) {
            System.out.println(customer);
        }
    }
}









