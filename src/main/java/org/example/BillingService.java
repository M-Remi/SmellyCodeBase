package org.example;



public class BillingService {

    public double calculateDiscount(Purchase purchase) {
        client c = purchase.getClient();
        if (c.getLoyaltyPoints() > 1000) {
            return purchase.getTotalPrice() * 0.25;
        } else if (c.getAccountBalance() > 3000) {
            return purchase.getTotalPrice() * 0.15;
        } else if (c.getEmail().endsWith("@premium.com")) {
            return purchase.getTotalPrice() * 0.05;
        } else {
            return 0.0;
        }
    }

    public void generateInvoice(Purchase purchase) {
       client c = purchase.getClient();
        double discount = calculateDiscount(purchase);
        double finalPrice = purchase.getTotalPrice() - discount;

        System.out.println("==== Invoice ====");
        System.out.println("Client: " + c.getName());
        System.out.println("Address: " + c.getAddress());
        System.out.println("Email: " + c.getEmail());
        System.out.println("Loyalty Points: " + c.getLoyaltyPoints());
        System.out.println("Account Balance: $" + c.getAccountBalance());
        System.out.println("Original Price: $" + purchase.getTotalPrice());
        System.out.println("Discount: $" + discount);
        System.out.println("Final Price: $" + finalPrice);
        System.out.println("=================");
    }

    public void updateBalanceAfterPurchase(Purchase purchase) {
        client c = purchase.getClient();
        double discount = calculateDiscount(purchase);
        double finalPrice = purchase.getTotalPrice() - discount;
        double newBalance = c.getAccountBalance() - finalPrice;
        System.out.println("Updating balance for " + c.getName());
        System.out.println("Old balance: $" + c.getAccountBalance());
        System.out.println("New balance: $" + newBalance);
        c.setAccountBalance(newBalance);
    }
}

