package com.formos.vendor.service;

import com.formos.vendor.domain.Ingredient;

public class CostPlusPricingStrategy implements PricingStrategy {
    private final double marginMultiplier;

    public CostPlusPricingStrategy(double marginMultiplier) {
        this.marginMultiplier = marginMultiplier;
    }

    @Override
    public double calculatePrice(Iterable<Ingredient> ingredients) {
        double cost = 0;
        for (Ingredient ing : ingredients) {
            cost += getBaseCost(ing.getName()) * ing.getAmount();
        }
        return cost * marginMultiplier;
    }

    private double getBaseCost(String name) {
        return switch (name) {
            case "Raw STRAWBERRY" -> 0.05;
            case "Raw BANANA" -> 0.03;
            case "Raw MANGO" -> 0.06;
            case "Condensed Milk" -> 0.02;
            case "Sugar" -> 0.01;
            case "Ice" -> 0.005;
            default -> 0.01;
        };
    }
}
