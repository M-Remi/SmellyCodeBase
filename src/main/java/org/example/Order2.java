package org.example;

public class Order2 {
    private int quantity;
    private String productName;
    private String customerName;
    private String customerEmail;

    public Order2(int quantity, String productName, String customerName, String customerEmail) {
        this.quantity = quantity;
        this.productName = productName;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
    }

    public String getCustomerName() { return customerName; }
    public String getProductName() { return productName; }

    @Override
    public String toString() {
        return quantity + "x " + productName + " for " + customerName + " (" + customerEmail + ")";
    }
}
