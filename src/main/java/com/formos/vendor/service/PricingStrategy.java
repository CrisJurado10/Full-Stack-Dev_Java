package com.formos.vendor.service;

import com.formos.vendor.domain.Ingredient;

public interface PricingStrategy {
    double calculatePrice(Iterable<Ingredient> ingredients);
}
