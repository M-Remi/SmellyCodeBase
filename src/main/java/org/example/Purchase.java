package org.example;

import java.util.List;

public class Purchase {
    private client client;
    private List<String> items;
    private double totalPrice;
    private String status;

    public Purchase(client client, List<String> items, double totalPrice, String status) {
        this.client = client;
        this.items = items;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public client getClient() { return client; }
    public List<String> getItems() { return items; }
    public double getTotalPrice() { return totalPrice; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        this.status = status;
    }
}

