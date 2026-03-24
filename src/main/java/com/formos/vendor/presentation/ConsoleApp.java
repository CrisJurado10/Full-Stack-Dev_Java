package com.formos.vendor.presentation;

import com.formos.vendor.domain.*;
import com.formos.vendor.repository.*;
import com.formos.vendor.service.*;

import java.util.Scanner;
import java.util.Map;

/**
 * Finalized Presentation Layer for Formos Vendor App.
 * Adheres to strict UX, input validation, and English console output.
 */
public class ConsoleApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static InventoryRepository inventoryRepo;
    private static SalesRepository salesRepo;
    private static DrinkService drinkService;

    public static void main(String[] args) {
        initializeSystem();

        boolean running = true;
        System.out.println("=========================================");
        System.out.println("   FORMOS FRUIT DRINK VENDOR SYSTEM      ");
        System.out.println("=========================================");

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> listInventory();
                case "2" -> sellDrink();
                case "3" -> printSalesReport();
                case "4" -> running = false;
                default -> System.out.println("[ERROR] Invalid option. Please try again.");
            }
        }
        System.out.println("Exiting system. Goodbye!");
    }

    private static void initializeSystem() {
        inventoryRepo = new InMemoryInventoryRepository();
        salesRepo = new InMemorySalesRepository();
        PricingStrategy pricing = new CostPlusPricingStrategy(1.5); // 50% profit margin
        drinkService = new DrinkServiceImpl(inventoryRepo, salesRepo, pricing);

        // Low stock observer: triggers warning if below level for 4 standard (Medium) drinks
        inventoryRepo.getNotifier().addObserver((name, current, threshold) ->
            System.err.println("\n*** LOW STOCK WARNING: " + name + " is at " + String.format("%.2f", current) + " (Threshold: " + String.format("%.2f", threshold) + ") ***")  
        );
    }

    private static void printMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1) List Inventory");
        System.out.println("2) Sell a Drink");
        System.out.println("3) Print Daily Sales Report");
        System.out.println("4) Exit");
        System.out.print("Selection: ");
    }

    private static void listInventory() {
        System.out.println("\n--- CURRENT INVENTORY ---");
        System.out.printf("%-20s | %-15s\n", "Ingredient", "Amount");
        System.out.println("------------------------------------------");

        Map<String, Double> stock = inventoryRepo.getAllStock();
        stock.forEach((name, amount) -> {
            String unit = (name.contains("Ice") || name.contains("Milk")) ? "ml" : "g";
            System.out.printf("%-20s | %8.2f %-3s\n", name, amount, unit);
        });
    }

    private static void sellDrink() {
        try {
            Drink.Builder builder = Drink.builder();

            // 1. Strict Size Selection with Cancel Option
            Size selectedSize = null;
            while (selectedSize == null) {
                System.out.println("\nSelect Size:");
                System.out.println("1) Small (200ml)");
                System.out.println("2) Medium (300ml)");
                System.out.println("3) Large (400ml)");
                System.out.println("0) Cancel Order");
                System.out.print("Selection (0-3): ");
                String input = scanner.nextLine().trim();
                switch (input) {
                    case "1" -> selectedSize = Size.SMALL;
                    case "2" -> selectedSize = Size.MEDIUM;
                    case "3" -> selectedSize = Size.LARGE;
                    case "0" -> {
                        System.out.println("Order canceled.");
                        return;
                    }
                    default -> System.out.println("[ERROR] Please enter 0, 1, 2, or 3.");
                }
            }
            builder.withSize(selectedSize);

            // 2. Fruit Selection (Supports Mixed Drinks)
            int fruitsAdded = 0;
            boolean addingFruits = true;
            while (addingFruits) {
                System.out.println("\nSelect Fruit:");
                FruitType[] types = FruitType.values();
                for (int i = 0; i < types.length; i++) {
                    System.out.printf("%d) %s\n", (i + 1), types[i].name());
                }
                System.out.println("4) FINISH AND PAY");
                System.out.print("Selection: ");
                String fruitChoice = scanner.nextLine().trim();

                if (fruitChoice.equals("4")) {
                    if (fruitsAdded == 0) {
                        System.out.println("[ERROR] You must add at least one fruit before paying.");
                        continue;
                    }
                    break; // Salir del bucle y cobrar
                }

                int index;
                try {
                    index = Integer.parseInt(fruitChoice) - 1;
                    if (index < 0 || index >= types.length) throw new NumberFormatException();
                } catch (NumberFormatException e) {
                    System.out.println("[ERROR] Invalid fruit selection.");
                    continue;
                }

                int parts = 0;
                while (parts <= 0) {
                    System.out.print("Enter number of parts (positive integer): ");
                    try {
                        parts = Integer.parseInt(scanner.nextLine().trim());
                        if (parts <= 0) System.out.println("[ERROR] Parts must be > 0.");
                    } catch (NumberFormatException e) {
                        System.out.println("[ERROR] Please enter a valid number.");
                    }
                }

                builder.addFruit(types[index], parts);
                fruitsAdded++;

                // Strict y/n validation
                boolean validPrompt = false;
                while (!validPrompt) {
                    System.out.print("Add another fruit? (y/n): ");
                    String promptInput = scanner.nextLine().trim().toLowerCase();
                    if (promptInput.equals("y")) {
                        validPrompt = true;
                    } else if (promptInput.equals("n")) {
                        addingFruits = false;
                        validPrompt = true;
                    } else {
                        System.out.println("[ERROR] Please enter 'y' or 'n'.");
                    }
                }
            }

            // 3. Process Sale with Business Logic
            System.out.println("\nProcessing order...");
            Drink drink = builder.build();
            double price = drinkService.processSale(drink);

            System.out.println("[SUCCESS] Sale complete!");
            System.out.printf("Total Charged: $%.2f\n", price);
            System.out.println(drink.getRecipe());

        } catch (InsufficientIngredientsException e) {
            System.out.println("[ERROR] Sale denied: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("[ERROR] An unexpected error occurred: " + e.getMessage());
        }
    }

    private static void printSalesReport() {
        System.out.println("\n--- DAILY SALES REPORT ---");
        System.out.printf("Total Drinks Sold: %d\n", salesRepo.getTotalDrinksSold());
        System.out.printf("Total Revenue:     $%.2f\n", salesRepo.getTotalRevenue());
        System.out.println("---------------------------");
    }
}