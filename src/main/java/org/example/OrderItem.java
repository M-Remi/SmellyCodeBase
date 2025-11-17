package org.example;

public class OrderItem {
    private String productId;
    private String productName;
    private double unitPrice;
    private int quantity;
    private double weight;
    private String category;

    public OrderItem(String productId, String productName, double unitPrice, int quantity, double weight, String category)
    {
        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.weight = weight;
        this.category = category;
    }

    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
    public double getWeight() { return weight; }
    public String getCategory() { return category; }

}
