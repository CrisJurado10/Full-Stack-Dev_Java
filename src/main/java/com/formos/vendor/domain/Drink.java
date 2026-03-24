package com.formos.vendor.domain;

import java.util.HashMap;
import java.util.Map;

public class Drink {
    private final Size size;
    private final Map<FruitType, Double> fruitProportions;
    private final Recipe recipe;

    private Drink(Size size, Map<FruitType, Double> fruitProportions) {
        this.size = size;
        this.fruitProportions = fruitProportions;
        this.recipe = calculateRecipe();
    }

    public Size getSize() {
        return size;
    }

    public Recipe getRecipe() {
        return recipe;
    }

    private Recipe calculateRecipe() {
        Recipe generatedRecipe = new Recipe();
        int totalVolume = size.getVolumeMl();

        // Base math for 100ml drink:
        // 50ml blended fruit, 30ml ice, 20ml condensed milk, 8g sugar
        double multiplier = totalVolume / 100.0;

        double blendedFruitVolume = 50 * multiplier;
        double iceVolume = 30 * multiplier;
        double milkVolume = 20 * multiplier;
        double sugarWeight = 8 * multiplier;

        // Calculate specific raw fruits required based on proportions
        for (Map.Entry<FruitType, Double> entry : fruitProportions.entrySet()) {
            FruitType fruit = entry.getKey();
            double proportion = entry.getValue();
            
            double fruitVolume = blendedFruitVolume * proportion;
            double rawFruitWeight = fruitVolume * fruit.getGramsPerMlOfBlendedFruit();
            
            generatedRecipe.addIngredient(new Ingredient("Raw " + fruit.name(), rawFruitWeight, "g"));
        }

        // Add base ingredients
        generatedRecipe.addIngredient(new Ingredient("Ice", iceVolume, "ml"));
        generatedRecipe.addIngredient(new Ingredient("Condensed Milk", milkVolume, "ml"));
        generatedRecipe.addIngredient(new Ingredient("Sugar", sugarWeight, "g"));

        return generatedRecipe;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Size size = Size.MEDIUM; // Default to Medium (300ml)
        private final Map<FruitType, Integer> fruitParts = new HashMap<>();

        public Builder withSize(Size size) {
            this.size = size;
            return this;
        }

        /**
         * Adds a fruit to the mix with a specific number of parts.
         * Useful for mixed combinations (e.g., 2 parts Strawberry, 1 part Banana).
         */
        public Builder addFruit(FruitType fruitType, int parts) {
            if (parts <= 0) {
                throw new IllegalArgumentException("Parts must be greater than 0");
            }
            fruitParts.put(fruitType, fruitParts.getOrDefault(fruitType, 0) + parts);
            return this;
        }

        /**
         * Adds 1 part of the specified fruit.
         */
        public Builder addFruit(FruitType fruitType) {
            return addFruit(fruitType, 1);
        }

        public Drink build() {
            if (fruitParts.isEmpty()) {
                throw new IllegalStateException("At least one fruit must be added to the drink");
            }
            
            Map<FruitType, Double> calculatedProportions = new HashMap<>();
            int totalParts = fruitParts.values().stream().mapToInt(Integer::intValue).sum();
            
            for (Map.Entry<FruitType, Integer> entry : fruitParts.entrySet()) {
                calculatedProportions.put(entry.getKey(), (double) entry.getValue() / totalParts);
            }
            
            return new Drink(size, calculatedProportions);
        }
    }
}
