package org.example;


// REFUSED BEQUEST: Ignores base salary and bonus fields
public class Contractor extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public Contractor(String name, double hourlyRate, int hoursWorked) {
        super(name, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public double computeBonus() {
        // REFUSED BEQUEST: Contractors do not get bonuses
        return 0.0;
    }

    @Override
    public String generateReport() {
        return "Contractor Report for: " + name +
                " | Hours: " + hoursWorked +
                " | Rate: " + hourlyRate;
    }

    @Override
    public String toString() {
        return "Contractor{" + name + ", pay=" + calculatePay() + "}";
    }
}
