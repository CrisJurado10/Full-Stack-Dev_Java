package com.formos.vendor.service;

import com.formos.vendor.domain.*;
import com.formos.vendor.repository.InventoryRepository;
import com.formos.vendor.repository.SalesRepository;

public class DrinkServiceImpl implements DrinkService {
    private final InventoryRepository inventoryRepository;
    private final SalesRepository salesRepository;
    private final PricingStrategy pricingStrategy;

    public DrinkServiceImpl(InventoryRepository inventory, SalesRepository sales, PricingStrategy pricing) {
        this.inventoryRepository = inventory;
        this.salesRepository = sales;
        this.pricingStrategy = pricing;
    }

    @Override
    public synchronized double processSale(Drink drink) throws InsufficientIngredientsException {
        Recipe recipe = drink.getRecipe();
        
        // 1. Check availability
        for (Ingredient ing : recipe.getIngredients()) {
            if (inventoryRepository.getStock(ing.getName()) < ing.getAmount()) {
                throw new InsufficientIngredientsException("Not enough " + ing.getName());
            }
        }

        // 2. Deduct inventory
        for (Ingredient ing : recipe.getIngredients()) {
            inventoryRepository.updateStock(ing.getName(), -ing.getAmount());
        }

        // 3. Calculate price and record
        double price = pricingStrategy.calculatePrice(recipe.getIngredients());
        salesRepository.recordSale(drink, price);

        // 4. Trigger threshold checks
        checkThresholds();

        return price;
    }

    @Override
    public void checkThresholds() {
        checkIngredientThreshold("Condensed Milk", 20 * 12);
        checkIngredientThreshold("Sugar", 8 * 12);
        checkIngredientThreshold("Ice", 30 * 12);
        checkIngredientThreshold("Raw STRAWBERRY", 50 * 12 * 1.0);
        checkIngredientThreshold("Raw BANANA", 50 * 12 * 1.2);
        checkIngredientThreshold("Raw MANGO", 50 * 12 * 1.4);
    }

    private void checkIngredientThreshold(String name, double threshold) {
        double current = inventoryRepository.getStock(name);
        if (current < threshold) {
            inventoryRepository.getNotifier().notifyLowStock(name, current, threshold);
        }
    }
}
