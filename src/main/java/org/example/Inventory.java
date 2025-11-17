
package org.example;
// File: Inventory.java
import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private Map<String, Integer> stock = new HashMap<>();

    public Inventory() {
        stock.put("Laptop", 10);
        stock.put("Mouse", 50);
        stock.put("Keyboard", 20);
        stock.put("Monitor", 15);
        stock.put("Printer", 5);
    }

    public int getStock(String product) {
        return stock.getOrDefault(product, 0);
    }

    public void reduceStock(String product, int quantity) {
        stock.put(product, stock.getOrDefault(product, 0) - quantity);
    }

    public void addStock(String product, int quantity) {
        stock.put(product, stock.getOrDefault(product, 0) + quantity);
    }
}
