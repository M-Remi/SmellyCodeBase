package org.example;
import java.util.ArrayList;
import java.util.List;

public class CustomerManager {
    private List<Customer2> customers = new ArrayList<>();

    public void addCustomer(Customer2 customer) {
        customers.add(customer);
    }

    public void removeCustomer(Customer2 customer) {
        customers.remove(customer);
    }

    public List<Customer2> getAllCustomers() {
        return customers;
    }

    // Feature Envy: Counting orders by accessing OrderProcessor directly (should be delegated)
    public void printCustomerOrders(OrderProcessor orderProcessor) {
        for (Customer2 customer : customers) {
            int count = orderProcessor.countOrdersForCustomer(customer);
            System.out.println(customer.getName() + " has " + count + " orders.");
        }
    }
}
