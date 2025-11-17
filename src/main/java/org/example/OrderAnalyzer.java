package org.example;



public class OrderAnalyzer {

    public boolean isHighValueClient(Purchase purchase) {
        client c = purchase.getClient();
        return c.getLoyaltyPoints() > 1000 && c.getAccountBalance() > 5000;
    }

    public boolean isFrequentBuyer(Purchase purchase) {
        client c = purchase.getClient();
        return c.getLoyaltyPoints() > 300 && c.getEmail().endsWith("@vipmail.com");
    }

    public String purchaseSummary(Purchase purchase) {
        client c = purchase.getClient();
        StringBuilder sb = new StringBuilder();
        sb.append("Purchase Summary for ").append(c.getName()).append("\n")
                .append("Address: ").append(c.getAddress()).append("\n")
                .append("Email: ").append(c.getEmail()).append("\n")
                .append("Items Count: ").append(purchase.getItems().size()).append("\n")
                .append("Total: $").append(purchase.getTotalPrice()).append("\n")
                .append("Status: ").append(purchase.getStatus());
        return sb.toString();
    }

    public void applyLoyaltyDiscount(Purchase purchase) {
        client c = purchase.getClient();
        if (c.getLoyaltyPoints() > 500) {
            double discount = purchase.getTotalPrice() * 0.1;
            System.out.println("Applying $" + discount + " discount for loyal client " + c.getName());
        } else {
            System.out.println("No discount applied for " + c.getName());
        }
    }

    public void recommendProducts(Purchase purchase) {
        client c = purchase.getClient();
        System.out.println("Recommendations for " + c.getName() + ": ");
        if (c.getLoyaltyPoints() > 1000) {
            System.out.println("- Premium Headphones");
            System.out.println("- Smartwatch");
        } else if (c.getEmail().contains("student")) {
            System.out.println("- Laptop Sleeve");
            System.out.println("- Discount Software License");
        } else {
            System.out.println("- Gift Card");
            System.out.println("- Free Shipping Coupon");
        }
    }
}

