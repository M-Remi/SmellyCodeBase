package org.example;

import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.*;

// E-commerce Order Processing System with Long Method Code Smell
// All classes combined into a single file

public class OrderManagementSystem {

    // Inner class: Product
    static class Product {
        private String id;
        private String name;
        private double price;
        private int stock;
        private String category;
        private double weight;

        public Product(String id, String name, double price, int stock, String category, double weight) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.stock = stock;
            this.category = category;
            this.weight = weight;
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public double getPrice() { return price; }
        public int getStock() { return stock; }
        public void setStock(int stock) { this.stock = stock; }
        public String getCategory() { return category; }
        public double getWeight() { return weight; }
    }

    // Inner class: CustomerOrder
    static class CustomerOrder {
        private String orderId;
        private String customerId;
        private List<OrderLine> items;
        private String status;
        private double total;
        private LocalDateTime orderDate;

        public CustomerOrder(String orderId, String customerId) {
            this.orderId = orderId;
            this.customerId = customerId;
            this.items = new ArrayList<>();
            this.status = "PENDING";
            this.orderDate = LocalDateTime.now();
        }

        public String getOrderId() { return orderId; }
        public String getCustomerId() { return customerId; }
        public List<OrderLine> getItems() { return items; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public double getTotal() { return total; }
        public void setTotal(double total) { this.total = total; }
        public LocalDateTime getOrderDate() { return orderDate; }
    }

    // Inner class: OrderLine
    static class OrderLine {
        private Product product;
        private int quantity;

        public OrderLine(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        public Product getProduct() { return product; }
        public int getQuantity() { return quantity; }
    }

    // Inner class: CustomerProfile
    static class CustomerProfile {
        private String customerId;
        private String name;
        private String email;
        private String address;
        private String membershipLevel;
        private int loyaltyPoints;

        public CustomerProfile(String customerId, String name, String email, String address) {
            this.customerId = customerId;
            this.name = name;
            this.email = email;
            this.address = address;
            this.membershipLevel = "REGULAR";
            this.loyaltyPoints = 0;
        }

        public String getCustomerId() { return customerId; }
        public String getName() { return name; }
        public String getEmail() { return email; }
        public String getAddress() { return address; }
        public String getMembershipLevel() { return membershipLevel; }
        public void setMembershipLevel(String level) { this.membershipLevel = level; }
        public int getLoyaltyPoints() { return loyaltyPoints; }
        public void setLoyaltyPoints(int points) { this.loyaltyPoints = points; }
    }

    // Main class fields
    private Map<String, Product> productCatalog;
    private Map<String, CustomerOrder> orders;
    private Map<String, CustomerProfile> customers;

    public OrderManagementSystem() {
        this.productCatalog = new HashMap<>();
        this.orders = new HashMap<>();
        this.customers = new HashMap<>();
    }

    // LONG METHOD #1: Process Order - 60+ lines
    public String processOrder(String customerId, List<String> productIds, List<Integer> quantities) {
        System.out.println("Starting order processing for customer: " + customerId);

        // Validate customer exists
        CustomerProfile customer = customers.get(customerId);
        if (customer == null) {
            System.err.println("Customer not found: " + customerId);
            return null;
        }
        System.out.println("Customer found: " + customer.getName());

        // Create new order
        String orderId = "ORD-" + System.currentTimeMillis();
        CustomerOrder order = new CustomerOrder(orderId, customerId);
        System.out.println("Created order: " + orderId);

        // Validate and add items
        double subtotal = 0.0;
        for (int i = 0; i < productIds.size(); i++) {
            String productId = productIds.get(i);
            int quantity = quantities.get(i);

            Product product = productCatalog.get(productId);
            if (product == null) {
                System.err.println("Product not found: " + productId);
                continue;
            }

            if (product.getStock() < quantity) {
                System.err.println("Insufficient stock for: " + product.getName());
                continue;
            }

            OrderLine line = new OrderLine(product, quantity);
            order.getItems().add(line);

            double lineTotal = product.getPrice() * quantity;
            subtotal += lineTotal;
            System.out.println("Added: " + product.getName() + " x" + quantity + " = $" + lineTotal);
        }

        if (order.getItems().isEmpty()) {
            System.err.println("No valid items in order");
            return null;
        }

        // Calculate discount based on membership
        double discount = 0.0;
        String membershipLevel = customer.getMembershipLevel();
        if (membershipLevel.equals("GOLD")) {
            discount = subtotal * 0.15;
            System.out.println("Gold member discount: $" + discount);
        } else if (membershipLevel.equals("SILVER")) {
            discount = subtotal * 0.10;
            System.out.println("Silver member discount: $" + discount);
        } else if (membershipLevel.equals("BRONZE")) {
            discount = subtotal * 0.05;
            System.out.println("Bronze member discount: $" + discount);
        }

        // Apply loyalty points discount
        int loyaltyPoints = customer.getLoyaltyPoints();
        if (loyaltyPoints >= 100) {
            double pointsDiscount = Math.min(loyaltyPoints / 10.0, subtotal * 0.2);
            discount += pointsDiscount;
            customer.setLoyaltyPoints(loyaltyPoints - (int)(pointsDiscount * 10));
            System.out.println("Loyalty points discount: $" + pointsDiscount);
        }

        // Calculate tax
        double tax = (subtotal - discount) * 0.08;
        System.out.println("Tax: $" + tax);

        // Calculate total
        double total = subtotal - discount + tax;
        order.setTotal(total);
        System.out.println("Order total: $" + total);

        // Update inventory
        for (OrderLine line : order.getItems()) {
            Product product = line.getProduct();
            int newStock = product.getStock() - line.getQuantity();
            product.setStock(newStock);
            System.out.println("Updated stock for " + product.getName() + ": " + newStock);
        }

        // Award loyalty points
        int earnedPoints = (int)(total / 10);
        customer.setLoyaltyPoints(customer.getLoyaltyPoints() + earnedPoints);
        System.out.println("Awarded loyalty points: " + earnedPoints);

        // Save order
        order.setStatus("CONFIRMED");
        orders.put(orderId, order);
        System.out.println("Order confirmed: " + orderId);

        return orderId;
    }

    // LONG METHOD #2: Generate Invoice - 60+ lines
    public void generateInvoice(String orderId, String filename) {
        System.out.println("Generating invoice for order: " + orderId);

        CustomerOrder order = orders.get(orderId);
        if (order == null) {
            System.err.println("Order not found: " + orderId);
            return;
        }

        CustomerProfile customer = customers.get(order.getCustomerId());
        if (customer == null) {
            System.err.println("Customer not found for order: " + orderId);
            return;
        }

        try {
            PrintWriter writer = new PrintWriter(new FileWriter(filename));

            // Header
            writer.println("================================================");
            writer.println("              INVOICE");
            writer.println("================================================");
            writer.println();

            // Order information
            writer.println("Order ID: " + order.getOrderId());
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            writer.println("Order Date: " + order.getOrderDate().format(formatter));
            writer.println("Status: " + order.getStatus());
            writer.println();

            // Customer information
            writer.println("------------------------------------------------");
            writer.println("CUSTOMER INFORMATION");
            writer.println("------------------------------------------------");
            writer.println("Customer ID: " + customer.getCustomerId());
            writer.println("Name: " + customer.getName());
            writer.println("Email: " + customer.getEmail());
            writer.println("Address: " + customer.getAddress());
            writer.println("Membership: " + customer.getMembershipLevel());
            writer.println("Loyalty Points: " + customer.getLoyaltyPoints());
            writer.println();

            // Items
            writer.println("------------------------------------------------");
            writer.println("ORDER ITEMS");
            writer.println("------------------------------------------------");
            writer.printf("%-40s %8s %10s %12s%n", "Product", "Qty", "Price", "Total");
            writer.println("------------------------------------------------");

            double subtotal = 0.0;
            for (OrderLine line : order.getItems()) {
                Product product = line.getProduct();
                int quantity = line.getQuantity();
                double price = product.getPrice();
                double lineTotal = price * quantity;
                subtotal += lineTotal;

                writer.printf("%-40s %8d $%9.2f $%11.2f%n",
                        product.getName(), quantity, price, lineTotal);
            }

            writer.println("------------------------------------------------");
            writer.printf("%-40s %8s %10s $%11.2f%n", "", "", "Subtotal:", subtotal);

            // Calculate discount
            double discount = 0.0;
            String membershipLevel = customer.getMembershipLevel();
            if (membershipLevel.equals("GOLD")) {
                discount = subtotal * 0.15;
            } else if (membershipLevel.equals("SILVER")) {
                discount = subtotal * 0.10;
            } else if (membershipLevel.equals("BRONZE")) {
                discount = subtotal * 0.05;
            }

            if (discount > 0) {
                writer.printf("%-40s %8s %10s -$%10.2f%n", "", "", "Discount:", discount);
            }

            // Tax
            double tax = (subtotal - discount) * 0.08;
            writer.printf("%-40s %8s %10s $%11.2f%n", "", "", "Tax (8%):", tax);

            writer.println("================================================");
            writer.printf("%-40s %8s %10s $%11.2f%n", "", "", "TOTAL:", order.getTotal());
            writer.println("================================================");
            writer.println();
            writer.println("Thank you for your business!");
            writer.println();

            writer.close();
            System.out.println("Invoice generated successfully: " + filename);

        } catch (IOException e) {
            System.err.println("Error generating invoice: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // LONG METHOD #3: Process Return - 60+ lines
    public boolean processReturn(String orderId, List<String> productIds, List<Integer> quantities, String reason) {
        System.out.println("Processing return for order: " + orderId);
        System.out.println("Reason: " + reason);

        // Validate order
        CustomerOrder order = orders.get(orderId);
        if (order == null) {
            System.err.println("Order not found: " + orderId);
            return false;
        }

        if (!order.getStatus().equals("CONFIRMED") && !order.getStatus().equals("DELIVERED")) {
            System.err.println("Order cannot be returned. Status: " + order.getStatus());
            return false;
        }

        // Check if return window is still open (30 days)
        LocalDateTime orderDate = order.getOrderDate();
        LocalDateTime now = LocalDateTime.now();
        long daysSinceOrder = java.time.temporal.ChronoUnit.DAYS.between(orderDate, now);

        if (daysSinceOrder > 30) {
            System.err.println("Return window expired. Order date: " + orderDate);
            return false;
        }
        System.out.println("Return window valid. Days since order: " + daysSinceOrder);

        // Validate customer
        CustomerProfile customer = customers.get(order.getCustomerId());
        if (customer == null) {
            System.err.println("Customer not found: " + order.getCustomerId());
            return false;
        }

        // Process each return item
        double refundAmount = 0.0;
        List<OrderLine> validReturns = new ArrayList<>();

        for (int i = 0; i < productIds.size(); i++) {
            String productId = productIds.get(i);
            int returnQuantity = quantities.get(i);

            System.out.println("Processing return: " + productId + " x" + returnQuantity);

            // Find item in order
            OrderLine orderLine = null;
            for (OrderLine line : order.getItems()) {
                if (line.getProduct().getId().equals(productId)) {
                    orderLine = line;
                    break;
                }
            }

            if (orderLine == null) {
                System.err.println("Product not found in order: " + productId);
                continue;
            }

            if (returnQuantity > orderLine.getQuantity()) {
                System.err.println("Return quantity exceeds order quantity");
                continue;
            }

            // Calculate refund for this item
            Product product = orderLine.getProduct();
            double itemRefund = product.getPrice() * returnQuantity;
            refundAmount += itemRefund;

            // Restore inventory
            int currentStock = product.getStock();
            product.setStock(currentStock + returnQuantity);
            System.out.println("Restored stock for " + product.getName() + ": " + product.getStock());

            validReturns.add(new OrderLine(product, returnQuantity));
        }

        if (validReturns.isEmpty()) {
            System.err.println("No valid items to return");
            return false;
        }

        // Apply restocking fee for non-defective returns
        double restockingFee = 0.0;
        if (!reason.equalsIgnoreCase("DEFECTIVE") && !reason.equalsIgnoreCase("WRONG_ITEM")) {
            restockingFee = refundAmount * 0.15;
            System.out.println("Restocking fee (15%): $" + restockingFee);
        }

        // Calculate final refund
        double finalRefund = refundAmount - restockingFee;

        // Adjust loyalty points (remove points earned from returned items)
        int pointsToDeduct = (int)(refundAmount / 10);
        int currentPoints = customer.getLoyaltyPoints();
        customer.setLoyaltyPoints(Math.max(0, currentPoints - pointsToDeduct));
        System.out.println("Deducted loyalty points: " + pointsToDeduct);

        // Update order status
        order.setStatus("PARTIALLY_RETURNED");
        System.out.println("Order status updated to: PARTIALLY_RETURNED");

        // Process refund
        System.out.println("Processing refund: $" + finalRefund);
        System.out.println("Refund will be credited to original payment method");

        // Log the return
        System.out.println("Return processed successfully");
        System.out.println("Items returned: " + validReturns.size());
        System.out.println("Total refund amount: $" + finalRefund);

        return true;
    }

    // LONG METHOD #4: Generate Sales Report - 60+ lines
    public void generateSalesReport(LocalDateTime startDate, LocalDateTime endDate, String filename) {
        System.out.println("Generating sales report");
        System.out.println("Period: " + startDate + " to " + endDate);

        List<CustomerOrder> periodOrders = new ArrayList<>();
        for (CustomerOrder order : orders.values()) {
            if (order.getOrderDate().isAfter(startDate) && order.getOrderDate().isBefore(endDate)) {
                periodOrders.add(order);
            }
        }

        if (periodOrders.isEmpty()) {
            System.out.println("No orders found in the specified period");
            return;
        }

        try {
            PrintWriter writer = new PrintWriter(new FileWriter(filename));

            // Report header
            writer.println("========================================================");
            writer.println("                  SALES REPORT");
            writer.println("========================================================");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            writer.println("Period: " + startDate.format(formatter) + " to " + endDate.format(formatter));
            writer.println("Generated: " + LocalDateTime.now().format(formatter));
            writer.println();

            // Summary statistics
            double totalRevenue = 0.0;
            int totalOrders = periodOrders.size();
            int totalItems = 0;
            Map<String, Integer> categorySales = new HashMap<>();
            Map<String, Double> categoryRevenue = new HashMap<>();

            for (CustomerOrder order : periodOrders) {
                totalRevenue += order.getTotal();
                totalItems += order.getItems().size();

                for (OrderLine line : order.getItems()) {
                    Product product = line.getProduct();
                    String category = product.getCategory();

                    categorySales.put(category,
                            categorySales.getOrDefault(category, 0) + line.getQuantity());

                    double lineRevenue = product.getPrice() * line.getQuantity();
                    categoryRevenue.put(category,
                            categoryRevenue.getOrDefault(category, 0.0) + lineRevenue);
                }
            }

            // Overall statistics
            writer.println("--------------------------------------------------------");
            writer.println("OVERALL STATISTICS");
            writer.println("--------------------------------------------------------");
            writer.println("Total Orders: " + totalOrders);
            writer.println("Total Items Sold: " + totalItems);
            writer.printf("Total Revenue: $%.2f%n", totalRevenue);
            writer.printf("Average Order Value: $%.2f%n", totalRevenue / totalOrders);
            writer.println();

            // Category breakdown
            writer.println("--------------------------------------------------------");
            writer.println("SALES BY CATEGORY");
            writer.println("--------------------------------------------------------");
            writer.printf("%-20s %15s %15s%n", "Category", "Units Sold", "Revenue");
            writer.println("--------------------------------------------------------");

            for (String category : categorySales.keySet()) {
                int units = categorySales.get(category);
                double revenue = categoryRevenue.get(category);
                writer.printf("%-20s %15d $%14.2f%n", category, units, revenue);
            }
            writer.println();

            // Top customers
            writer.println("--------------------------------------------------------");
            writer.println("TOP CUSTOMERS");
            writer.println("--------------------------------------------------------");
            Map<String, Double> customerSpending = new HashMap<>();

            for (CustomerOrder order : periodOrders) {
                String customerId = order.getCustomerId();
                customerSpending.put(customerId,
                        customerSpending.getOrDefault(customerId, 0.0) + order.getTotal());
            }

            List<Map.Entry<String, Double>> sortedCustomers = new ArrayList<>(customerSpending.entrySet());
            sortedCustomers.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

            writer.printf("%-15s %-25s %15s%n", "Customer ID", "Name", "Total Spent");
            writer.println("--------------------------------------------------------");

            int topCount = Math.min(10, sortedCustomers.size());
            for (int i = 0; i < topCount; i++) {
                Map.Entry<String, Double> entry = sortedCustomers.get(i);
                CustomerProfile customer = customers.get(entry.getKey());
                String customerName = customer != null ? customer.getName() : "Unknown";
                writer.printf("%-15s %-25s $%14.2f%n",
                        entry.getKey(), customerName, entry.getValue());
            }

            writer.println();
            writer.println("========================================================");
            writer.println("                  END OF REPORT");
            writer.println("========================================================");

            writer.close();
            System.out.println("Sales report generated successfully: " + filename);

        } catch (IOException e) {
            System.err.println("Error generating sales report: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Helper methods to add test data
    public void addProduct(Product product) {
        productCatalog.put(product.getId(), product);
    }

    public void addCustomer(CustomerProfile customer) {
        customers.put(customer.getCustomerId(), customer);
    }
}