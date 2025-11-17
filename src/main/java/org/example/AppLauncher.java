package org.example;


import java.util.Arrays;

public class AppLauncher {
    public static void main(String[] args) {
        client client = new client(
                "Alice Johnson",
                "123 Main Street",
                "alice@vipmail.com",
                1200,
                6000.00
        );

        Purchase purchase = new Purchase(client, Arrays.asList("Laptop", "Mouse", "Keyboard"), 1500.00, "Processing");

        OrderAnalyzer analyzer = new OrderAnalyzer();
        BillingService billing = new BillingService();
        ShippingService shipping = new ShippingService();
        MarketingService marketing = new MarketingService();

        System.out.println(analyzer.purchaseSummary(purchase));
        analyzer.applyLoyaltyDiscount(purchase);
        analyzer.recommendProducts(purchase);

        billing.generateInvoice(purchase);
        billing.updateBalanceAfterPurchase(purchase);

        shipping.shipPurchase(purchase);
        double shippingCost = shipping.calculateShippingCost(purchase);
        System.out.println("Shipping cost: $" + shippingCost);

        marketing.sendPromotionEmail(purchase);
        marketing.personalizeAdBanner(purchase);
        marketing.suggestReferralProgram(purchase);
    }
}
