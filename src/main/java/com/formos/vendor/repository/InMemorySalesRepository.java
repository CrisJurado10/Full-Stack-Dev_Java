package com.formos.vendor.repository;

import com.formos.vendor.domain.Drink;
import java.util.ArrayList;
import java.util.List;

public class InMemorySalesRepository implements SalesRepository {
    private final List<SaleRecord> sales = new ArrayList<>();

    private record SaleRecord(Drink drink, double price) {}

    @Override
    public void recordSale(Drink drink, double price) {
        sales.add(new SaleRecord(drink, price));
    }

    @Override
    public double getTotalRevenue() {
        return sales.stream().mapToDouble(SaleRecord::price).sum();
    }

    @Override
    public int getTotalDrinksSold() {
        return sales.size();
    }
}
