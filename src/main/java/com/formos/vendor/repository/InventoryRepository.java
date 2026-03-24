package com.formos.vendor.repository;

import java.util.Map;
import com.formos.vendor.domain.InventoryNotifier;

public interface InventoryRepository {
    double getStock(String ingredientName);
    void updateStock(String ingredientName, double amount);
    Map<String, Double> getAllStock();
    InventoryNotifier getNotifier();
}
