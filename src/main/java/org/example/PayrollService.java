package org.example;

import org.example.Employee;
import java.util.*;

public class PayrollService {
    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public void printReports() {
        for (Employee e : employees) {
            System.out.println(e.generateReport());
        }
    }

    public double totalPayroll() {
        double total = 0;
        for (Employee e : employees) {
            total += e.calculatePay();
        }
        return total;
    }
}

