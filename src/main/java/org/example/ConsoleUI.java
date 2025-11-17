package org.example;


        import org.example.Intern.*;
        import org.example.PayrollService;

public class ConsoleUI {

    public void runDemo() {
        PayrollService payroll = new PayrollService();
        payroll.addEmployee(new FullTimeEmployee("Alice", 50000, 5000));
        payroll.addEmployee(new Intern("Bob", 1200));
        payroll.addEmployee(new Contractor("Carol", 50, 160));
        payroll.addEmployee(new Volunteer("Dan", 40));

        payroll.printReports();
        System.out.println("Total payroll: " + payroll.totalPayroll());
    }
}
