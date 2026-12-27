# Assignment 1: Smartphone & PhoneShop

**Student:** Dilnaz Kuanysheva  
**Group:** IT-2611  
**Variant:** 9

## Description
Java OOP project modeling a smartphone store using encapsulation, and array-based storage, and input validation.

## Project Structure
- `Smartphone.java` — entity class with fields (`id`, `model`, `price`, `storageGb`, `inStock`), overloaded constructors, getters/setters with validation, `applyDiscount()`, `sell()`, `restock()`, and `toString()`.
- `PhoneShop.java` — organizes a fixed-size array of `Smartphone` objects (`add`, `findById`, `removeById`, `getAveragePrice`, `printInStock`, `printAll`).
- `Main.java` — demonstrates functionality and console output.
- `SmartphoneTest.java` —  tests covering normal, edge, and invalid input cases.

## How to Run
Run `Main.java` for the demo or `SmartphoneTest.java` to verify all 8 unit tests pass.
