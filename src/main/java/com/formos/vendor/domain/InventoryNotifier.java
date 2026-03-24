package com.formos.vendor.domain;

import java.util.ArrayList;
import java.util.List;

public class InventoryNotifier {
    private final List<InventoryObserver> observers = new ArrayList<>();

    public void addObserver(InventoryObserver observer) {
        observers.add(observer);
    }

    public void notifyLowStock(String ingredientName, double currentAmount, double threshold) {
        for (InventoryObserver observer : observers) {
            observer.onInventoryLow(ingredientName, currentAmount, threshold);
        }
    }
}
