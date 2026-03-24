package com.formos.vendor.domain;

public interface InventoryObserver {
    void onInventoryLow(String ingredientName, double currentAmount, double threshold);
}
