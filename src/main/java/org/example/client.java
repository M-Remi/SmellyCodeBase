package org.example;



public class client {
    private String name;
    private String address;
    private String email;
    private int loyaltyPoints;
    private double accountBalance;

    public client(String name, String address, String email, int loyaltyPoints, double accountBalance) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.loyaltyPoints = loyaltyPoints;
        this.accountBalance = accountBalance;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getEmail() { return email; }
    public int getLoyaltyPoints() { return loyaltyPoints; }
    public double getAccountBalance() { return accountBalance; }

    public void addLoyaltyPoints(int points) {
        this.loyaltyPoints += points;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }
}

