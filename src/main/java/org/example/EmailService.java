package org.example;

public class EmailService {
    public void sendOrderConfirmation(String email, String product, int quantity) {
        // Feature Envy: EmailService depends on data from OrderProcessor and Customer
        System.out.println("Sending email to " + email + ": Your order of " + quantity + " " + product + "(s) is confirmed!");
    }
}

