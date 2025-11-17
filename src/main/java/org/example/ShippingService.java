package org.example;



public class ShippingService {

    public String generateShippingLabel(Purchase purchase) {
        client c = purchase.getClient();
        return "SHIP TO:\n" +
                c.getName() + "\n" +
                c.getAddress() + "\n" +
                "Email: " + c.getEmail() + "\n" +
                "Total: $" + purchase.getTotalPrice() + "\n" +
                "Status: " + purchase.getStatus() + "\n";
    }

    public void shipPurchase(Purchase purchase) {
        client c = purchase.getClient();
        System.out.println("Preparing to ship purchase for " + c.getName());
        System.out.println("Shipping label:\n" + generateShippingLabel(purchase));
        purchase.setStatus("Shipped");
        System.out.println("Purchase status updated to 'Shipped' for " + c.getName());
    }

    public boolean qualifiesForExpress(Purchase purchase) {
        client c = purchase.getClient();
        return c.getLoyaltyPoints() > 800 || c.getEmail().contains("prime");
    }

    public double calculateShippingCost(Purchase purchase) {
        client c = purchase.getClient();
        if (qualifiesForExpress(purchase)) {
            System.out.println(c.getName() + " qualifies for express shipping.");
            return 0.0;
        } else if (c.getAddress().contains("Remote")) {
            return 25.0;
        } else {
            return 10.0;
        }
    }
}

