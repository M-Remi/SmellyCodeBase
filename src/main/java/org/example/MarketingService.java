package org.example;



public class MarketingService {

    public void sendPromotionEmail(Purchase purchase) {
        client c = purchase.getClient();
        if (c.getEmail().endsWith("@vipmail.com")) {
            System.out.println("Sending VIP offer to " + c.getEmail());
        } else if (c.getLoyaltyPoints() > 500) {
            System.out.println("Sending loyalty discount to " + c.getEmail());
        } else {
            System.out.println("Sending standard newsletter to " + c.getEmail());
        }
    }

    public void suggestReferralProgram(Purchase purchase) {
        client c = purchase.getClient();
        if (c.getLoyaltyPoints() > 800 && c.getAccountBalance() > 1000) {
            System.out.println("Inviting " + c.getName() + " to referral program.");
        } else {
            System.out.println(c.getName() + " not eligible for referral program yet.");
        }
    }

    public void personalizeAdBanner(Purchase purchase) {
        client c = purchase.getClient();
        System.out.println("Generating personalized ad for " + c.getName());
        if (c.getEmail().contains("student")) {
            System.out.println("Ad: Student deals up to 50% off!");
        } else if (c.getLoyaltyPoints() > 1200) {
            System.out.println("Ad: VIP exclusive products now available!");
        } else {
            System.out.println("Ad: Discover our best sellers!");
        }
    }
}

