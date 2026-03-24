package com.formos.vendor.domain;

import java.util.ArrayList;
import java.util.List;

public class Recipe {
    private final List<Ingredient> ingredients = new ArrayList<>();

    public void addIngredient(Ingredient ingredient) {
        this.ingredients.add(ingredient);
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Recipe:\n");
        for (Ingredient ingredient : ingredients) {
            sb.append("- ").append(ingredient.toString()).append("\n");
        }
        return sb.toString();
    }
}
