package org.example;


public class FullTimeEmployee extends Employee {
    private double benefitsAllowance;

    public FullTimeEmployee(String name, double baseSalary, double benefitsAllowance) {
        super(name, baseSalary);
        this.benefitsAllowance = benefitsAllowance;
    }

    @Override
    public double calculatePay() {
        return baseSalary + computeBonus() + benefitsAllowance;
    }

    @Override
    public String toString() {
        return "FullTimeEmployee{" + name + ", total pay=" + calculatePay() + "}";
    }
}

