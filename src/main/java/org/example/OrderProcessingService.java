package org.example;

import java.time.LocalDateTime;

public class OrderProcessingService {
    // FEATURE ENVY: This method is obsessed with Customer's data
    public double calculateCustomerDiscount(Customer customer, Order order) {
        double discount = 0.0;

        // Feature Envy: Accessing customer's loyalty tier
        if (customer.getLoyaltyTier().equals("GOLD")) {
            discount = order.getTotalAmount() * 0.15;
        } else if (customer.getLoyaltyTier().equals("SILVER")) {
            discount = order.getTotalAmount() * 0.10;
        } else if (customer.getLoyaltyTier().equals("BRONZE")) {
            discount = order.getTotalAmount() * 0.05;
        }

        // Feature Envy: Checking customer's order history
        if (customer.getOrderHistory().size() > 10) {
            discount += order.getTotalAmount() * 0.03;
        }

        // Feature Envy: Using customer's loyalty points
        if (customer.getLoyaltyPoints() > 1000) {
            discount += 20.0;
        }

        return discount;
    }

    // FEATURE ENVY: This method is obsessed with OrderItem's details
    public double calculateOrderTotal(Order order) {
        double subtotal = 0.0;

        // Feature Envy: Accessing items and their properties
        for (OrderItem item : order.getItems()) {
            double itemTotal = item.getUnitPrice() * item.getQuantity();

            // Feature Envy: Checking item category
            if (item.getCategory().equals("ELECTRONICS")) {
                itemTotal *= 0.95; // 5% discount on electronics
            } else if (item.getCategory().equals("BOOKS")) {
                itemTotal *= 0.90; // 10% discount on books
            }

            subtotal += itemTotal;
        }

        return subtotal;
    }

    // FEATURE ENVY: This method is obsessed with ShippingDetails and Address
    public double calculateShippingCost(Order order) {
        ShippingDetails shipping = order.getShippingDetails();
        Customer customer = order.getCustomer();
        Address address = customer.getAddress();

        double baseCost = 0.0;

        // Feature Envy: Using shipping method
        if (shipping.getShippingMethod().equals("EXPRESS")) {
            baseCost = 25.0;
        } else if (shipping.getShippingMethod().equals("STANDARD")) {
            baseCost = 10.0;
        } else if (shipping.getShippingMethod().equals("ECONOMY")) {
            baseCost = 5.0;
        }

        // Feature Envy: Calculating based on order items' weight
        double totalWeight = 0.0;
        for (OrderItem item : order.getItems()) {
            totalWeight += item.getWeight() * item.getQuantity();
        }

        if (totalWeight > 10.0) {
            baseCost += (totalWeight - 10.0) * 2.0;
        }

        // Feature Envy: Checking customer's address country
        if (!address.getCountry().equals("USA")) {
            baseCost += 15.0;
        }

        // Feature Envy: State-based surcharge
        if (address.getState().equals("AK") || address.getState().equals("HI")) {
            baseCost += 10.0;
        }

        return baseCost;
    }

    // FEATURE ENVY: This method is obsessed with Customer's payment details
    public boolean validatePayment(Customer customer, Order order) {
        PaymentMethod payment = customer.getPreferredPayment();

        // Feature Envy: Accessing payment method details
        if (payment == null) {
            return false;
        }

        // Feature Envy: Checking payment type
        if (!payment.getType().equals("CREDIT") && !payment.getType().equals("DEBIT")) {
            return false;
        }

        // Feature Envy: Validating card number format
        String cardNumber = payment.getCardNumber();
        if (cardNumber.length() != 16) {
            return false;
        }

        // Feature Envy: Checking expiry date
        String expiry = payment.getExpiryDate();
        String[] parts = expiry.split("/");
        if (parts.length != 2) {
            return false;
        }

        int month = Integer.parseInt(parts[0]);
        int year = Integer.parseInt(parts[1]);

        if (month < 1 || month > 12 || year < 2024) {
            return false;
        }

        return true;
    }

    // FEATURE ENVY: This method is obsessed with Customer's loyalty status
    public void updateCustomerLoyalty(Customer customer, Order order) {
        int currentPoints = customer.getLoyaltyPoints();
        double orderAmount = order.getTotalAmount();

        // Feature Envy: Calculating points based on amount
        int earnedPoints = (int) (orderAmount / 10);
        customer.setLoyaltyPoints(currentPoints + earnedPoints);

        // Feature Envy: Updating loyalty tier
        int totalPoints = customer.getLoyaltyPoints();
        String currentTier = customer.getLoyaltyTier();

        if (totalPoints >= 5000 && !currentTier.equals("GOLD")) {
            customer.setLoyaltyTier("GOLD");
        } else if (totalPoints >= 2000 && currentTier.equals("BRONZE")) {
            customer.setLoyaltyTier("SILVER");
        }

        // Feature Envy: Checking order history count
        int orderCount = customer.getOrderHistory().size();
        if (orderCount >= 20 && !currentTier.equals("GOLD")) {
            customer.setLoyaltyTier("GOLD");
        }
    }

    // FEATURE ENVY: This method is obsessed with Order's delivery estimation
    public LocalDateTime estimateDeliveryDate(Order order) {
        ShippingDetails shipping = order.getShippingDetails();
        Customer customer = order.getCustomer();
        Address address = customer.getAddress();

        LocalDateTime orderDate = order.getOrderDate();
        int daysToAdd = 0;

        // Feature Envy: Using shipping method
        if (shipping.getShippingMethod().equals("EXPRESS")) {
            daysToAdd = 2;
        } else if (shipping.getShippingMethod().equals("STANDARD")) {
            daysToAdd = 5;
        } else if (shipping.getShippingMethod().equals("ECONOMY")) {
            daysToAdd = 10;
        }

        // Feature Envy: Checking address details
        if (!address.getCountry().equals("USA")) {
            daysToAdd += 5;
        }

        if (address.getState().equals("AK") || address.getState().equals("HI")) {
            daysToAdd += 3;
        }

        // Feature Envy: Checking order items for special handling
        for (OrderItem item : order.getItems()) {
            if (item.getCategory().equals("FRAGILE")) {
                daysToAdd += 1;
                break;
            }
        }

        return orderDate.plusDays(daysToAdd);
    }

    // FEATURE ENVY: This method formats customer information
    public String formatCustomerInfo(Customer customer) {
        StringBuilder info = new StringBuilder();

        // Feature Envy: Accessing all customer properties
        info.append("Customer ID: ").append(customer.getCustomerId()).append("\n");
        info.append("Name: ").append(customer.getName()).append("\n");
        info.append("Email: ").append(customer.getEmail()).append("\n");
        info.append("Phone: ").append(customer.getPhone()).append("\n");

        // Feature Envy: Accessing address details
        Address address = customer.getAddress();
        if (address != null) {
            info.append("Address: ").append(address.getStreet()).append(", ");
            info.append(address.getCity()).append(", ");
            info.append(address.getState()).append(" ");
            info.append(address.getZipCode()).append(", ");
            info.append(address.getCountry()).append("\n");
        }

        // Feature Envy: Loyalty information
        info.append("Loyalty Tier: ").append(customer.getLoyaltyTier()).append("\n");
        info.append("Loyalty Points: ").append(customer.getLoyaltyPoints()).append("\n");
        info.append("Total Orders: ").append(customer.getOrderHistory().size()).append("\n");

        return info.toString();
    }
    // FEATURE ENVY: This method generates order summary
    public String generateOrderSummary(Order order) {
        StringBuilder summary = new StringBuilder();

        // Feature Envy: Accessing order properties
        summary.append("Order ID: ").append(order.getOrderId()).append("\n");
        summary.append("Order Date: ").append(order.getOrderDate()).append("\n");
        summary.append("Status: ").append(order.getStatus()).append("\n\n");

        // Feature Envy: Accessing customer info
        Customer customer = order.getCustomer();
        summary.append("Customer: ").append(customer.getName()).append("\n");
        summary.append("Email: ").append(customer.getEmail()).append("\n\n");

        // Feature Envy: Listing all items
        summary.append("Items:\n");
        for (OrderItem item : order.getItems()) {
            summary.append("  - ").append(item.getProductName());
            summary.append(" (").append(item.getQuantity()).append("x)");
            summary.append(" $").append(item.getUnitPrice()).append("\n");
        }

        // Feature Envy: Financial details
        summary.append("\nSubtotal: $").append(order.getTotalAmount()).append("\n");
        summary.append("Discount: -$").append(order.getDiscountAmount()).append("\n");
        summary.append("Tax: $").append(order.getTaxAmount()).append("\n");

        // Feature Envy: Shipping details
        ShippingDetails shipping = order.getShippingDetails();
        if (shipping != null) {
            summary.append("Shipping: $").append(shipping.getShippingCost()).append("\n");
            summary.append("Method: ").append(shipping.getShippingMethod()).append("\n");
        }

        return summary.toString();
    }
}
