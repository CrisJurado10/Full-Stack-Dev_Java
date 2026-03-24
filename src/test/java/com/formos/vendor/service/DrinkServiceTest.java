package com.formos.vendor.service;

import com.formos.vendor.domain.*;
import com.formos.vendor.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class DrinkServiceTest {
    private InventoryRepository inventoryRepo;
    private SalesRepository salesRepo;
    private DrinkService drinkService;

    @BeforeEach
    void setUp() {
        inventoryRepo = new InMemoryInventoryRepository();
        salesRepo = new InMemorySalesRepository();
        // Use margin of 1.0 for easier cost verification in tests
        PricingStrategy pricing = new CostPlusPricingStrategy(1.0);
        drinkService = new DrinkServiceImpl(inventoryRepo, salesRepo, pricing);
    }

    @Test
    void testMediumStrawberryDeduction() throws InsufficientIngredientsException {
        // Math Verification:
        // Size: MEDIUM = 300ml
        // Base math: 100ml drink requires 50ml blended fruit.
        // 300ml drink requires 150ml blended fruit.
        // Strawberry ratio: 100g raw per 100ml blended -> 1.0g/ml.
        // Expected Raw Strawberry: 150ml * 1.0g/ml = 150g.
        
        double initialStock = inventoryRepo.getStock("Raw STRAWBERRY");
        
        Drink strawberryDrink = Drink.builder()
                .withSize(Size.MEDIUM)
                .addFruit(FruitType.STRAWBERRY)
                .build();
        
        drinkService.processSale(strawberryDrink);
        
        double finalStock = inventoryRepo.getStock("Raw STRAWBERRY");
        assertEquals(initialStock - 150.0, finalStock, 0.001, "Should deduct exactly 150g of Raw Strawberry");
    }

    @Test
    void testInsufficientIngredientsThrowsException() {
        // Force inventory to zero
        Map<String, Double> allStock = inventoryRepo.getAllStock();
        for (String key : allStock.keySet()) {
            inventoryRepo.updateStock(key, -inventoryRepo.getStock(key));
        }

        Drink drink = Drink.builder()
                .withSize(Size.SMALL)
                .addFruit(FruitType.BANANA)
                .build();

        assertThrows(InsufficientIngredientsException.class, () -> {
            drinkService.processSale(drink);
        }, "Should throw InsufficientIngredientsException when stock is zero");
    }
}
