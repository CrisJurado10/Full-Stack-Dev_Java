package com.formos.vendor.repository;

import java.util.HashMap;
import java.util.Map;
import com.formos.vendor.domain.InventoryNotifier;

public class InMemoryInventoryRepository implements InventoryRepository {
    private final Map<String, Double> stock = new HashMap<>();
    private final InventoryNotifier notifier = new InventoryNotifier();

    public InMemoryInventoryRepository() {
        // Initial hardcoded inventory
        stock.put("Raw STRAWBERRY", 2000.0);
        stock.put("Raw BANANA", 2000.0);
        stock.put("Raw MANGO", 2000.0);
        stock.put("Condensed Milk", 5000.0);
        stock.put("Sugar", 1000.0);
        stock.put("Ice", 10000.0);
    }

    @Override
    public double getStock(String name) { return stock.getOrDefault(name, 0.0); }

    @Override
    public void updateStock(String name, double amount) {
        stock.put(name, stock.getOrDefault(name, 0.0) + amount);
    }

    @Override
    public Map<String, Double> getAllStock() { return new HashMap<>(stock); }

    @Override
    public InventoryNotifier getNotifier() { return notifier; }
}
