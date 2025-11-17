package org.example;

import java.time.LocalDateTime;

public class ShippingDetails {
    private String shippingMethod;
    private double shippingCost;
    private LocalDateTime estimatedDelivery;
    private String trackingNumber;

    public ShippingDetails(String shippingMethod, double shippingCost) {
        this.shippingMethod = shippingMethod;
        this.shippingCost = shippingCost;
    }

    public String getShippingMethod() { return shippingMethod; }
    public double getShippingCost() { return shippingCost; }
    public void setShippingCost(double shippingCost) { this.shippingCost = shippingCost; }
    public LocalDateTime getEstimatedDelivery() { return estimatedDelivery; }
    public void setEstimatedDelivery(LocalDateTime estimatedDelivery) { this.estimatedDelivery = estimatedDelivery; }
    public String getTrackingNumber() { return trackingNumber; }
    public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }
}
