package com.formos.vendor.repository;

import com.formos.vendor.domain.Drink;

public interface SalesRepository {
    void recordSale(Drink drink, double price);
    double getTotalRevenue();
    int getTotalDrinksSold();
}
