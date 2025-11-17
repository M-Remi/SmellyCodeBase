package org.example;

public abstract class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() { return name; }
    public double getBaseSalary() { return baseSalary; }

    // Generic bonus computation for all employees
    public double computeBonus() {
        return baseSalary * 0.1;
    }

    // Report generation for all employees
    public String generateReport() {
        return "Employee Report for: " + name +
                " | Base Salary: " + baseSalary +
                " | Bonus: " + computeBonus();
    }

    public abstract double calculatePay();
}

