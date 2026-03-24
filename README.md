# Formos Fruit Drink Vendor System
**Technical Assessment - Java Developer Role**

A robust, enterprise-grade CLI solution engineered for high-performance inventory management and sales processing. This application demonstrates the application of SOLID principles and advanced design patterns within a Clean Architecture framework.

## Architectural Implementation

The system is partitioned into four distinct layers to ensure maximum maintainability, testability, and decoupling:

*   **Domain Layer:** Encapsulates the core business logic and entities (`Drink`, `Ingredient`, `Recipe`) with immutable states where appropriate.
*   **Service Layer:** Orchestrates business rules, including sale processing and inventory threshold monitoring.
*   **Repository Layer:** Abstracted data access using the Repository Pattern with an In-Memory implementation for state persistence.
*   **Presentation Layer:** A resilient CLI loop featuring high-grade input validation and proactive user feedback.

### Applied Design Patterns
| Pattern | Purpose |
| :--- | :--- |
| **Observer** | Decouples inventory monitoring from the sales process, triggering reactive low-stock alerts. |
| **Strategy** | Encapsulates the pricing engine, allowing for dynamic profit-margin adjustments without modifying core services. |
| **Builder** | Provides a fluent API for constructing complex drink configurations (mixed fruits, variable sizes). |
| **Clean Architecture** | Ensures that the business logic remains independent of external interfaces and frameworks. |

## Domain Logic & Mathematical Accuracy
The system strictly adheres to the requested specifications:
*   **Standard Base (100ml):** 50ml Blended Fruit | 30ml Ice | 20ml Condensed Milk | 8g Sugar.
*   **Scaling Logic:** All sizes (Small: 200ml, Medium: 300ml, Large: 400ml) scale linearly from the base 100ml ratio.
*   **Fruit Density:** 
    *   Strawberry: 100g / 100ml blended.
    *   Banana: 120g / 100ml blended.
    *   Mango: 140g / 100ml blended.

## Prerequisites
*   **Java SDK 17+**
*   **Apache Maven 3.6.3+**

## Getting Started

### Build and Test
The project includes a comprehensive JUnit 5 suite to verify mathematical deductions and inventory integrity.
```bash
mvn clean compile test
```

### Execution
Execute the compiled bytecode:
```bash
java -cp target/classes com.formos.vendor.presentation.ConsoleApp
```

## Compliance Matrix

### Core Requirements
- [x] **Persistence:** Hardcoded initial inventory with in-memory state management.
- [x] **Inventory:** Detailed listing with proper unit formatting (g/ml).
- [x] **Atomic Sales:** Transactional deduction of inventory upon successful sale.
- [x] **Validation:** Denial of sale logic for insufficient ingredient levels.

### Optional (Bonus) Enhancements
- [x] **Observer Pattern:** Real-time console warnings when stock falls below 4-standard-drink levels.
- [x] **Mixed Fruit Support:** Allows custom fruit combinations based on "parts" ratios.
- [x] **Multi-Size Architecture:** Support for Small, Medium (Standard), and Large formats.
- [x] **Financial Strategy:** Dynamic pricing calculated via raw costs + 50% profit margin.
- [x] **Reporting:** Aggregated daily sales report including total volume and revenue.

---
*Developed for the Formos Technical Assessment.*
