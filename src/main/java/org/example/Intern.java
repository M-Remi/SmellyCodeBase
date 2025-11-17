package org.example;

// REFUSED BEQUEST: Inherits irrelevant methods from Employee
public class Intern extends Employee {
    private double stipend;

    public Intern(String name, double stipend) {
        super(name, 0.0);
        this.stipend = stipend;
    }

    @Override
    public double calculatePay() {
        return stipend;
    }

    @Override
    public double computeBonus() {
        // REFUSED BEQUEST: Not applicable
        return 0.0;
    }

    @Override
    public String generateReport() {
        return "Intern Report for: " + name + " | Stipend: " + stipend;
    }

    @Override
    public String toString() {
        return "Intern{" + name + ", stipend=" + stipend + "}";
    }
}

