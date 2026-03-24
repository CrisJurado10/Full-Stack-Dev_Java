package com.formos.vendor.service;

import com.formos.vendor.domain.Drink;

public interface DrinkService {
    double processSale(Drink drink) throws InsufficientIngredientsException;
    void checkThresholds();
}
