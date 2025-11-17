package org.example;

// REFUSED BEQUEST: Volunteers inherit pay and bonus logic they don’t use
public class Volunteer extends Employee {
    private int hoursDonated;

    public Volunteer(String name, int hoursDonated) {
        super(name, 0);
        this.hoursDonated = hoursDonated;
    }

    @Override
    public double calculatePay() {
        return 0.0; // unpaid role
    }

    @Override
    public double computeBonus() {
        // REFUSED BEQUEST: meaningless
        return 0.0;
    }

    @Override
    public String generateReport() {
        return "Volunteer Report for: " + name + " | Hours Donated: " + hoursDonated;
    }

    @Override
    public String toString() {
        return "Volunteer{" + name + ", hoursDonated=" + hoursDonated + "}";
    }
}

