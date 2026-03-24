package com.formos.vendor.domain;

public enum FruitType {
    STRAWBERRY(1.0), // 100g per 100ml blended fruit -> 1.0g/ml
    BANANA(1.2),     // 120g per 100ml blended fruit -> 1.2g/ml
    MANGO(1.4);      // 140g per 100ml blended fruit -> 1.4g/ml

    private final double gramsPerMlOfBlendedFruit;

    FruitType(double gramsPerMlOfBlendedFruit) {
        this.gramsPerMlOfBlendedFruit = gramsPerMlOfBlendedFruit;
    }

    public double getGramsPerMlOfBlendedFruit() {
        return gramsPerMlOfBlendedFruit;
    }
}
