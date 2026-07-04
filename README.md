# Duck Simulator — Strategy Design Pattern

A Java implementation of the classic **Duck Simulator**, built to demonstrate the **Strategy Design Pattern** by modeling a family of duck species with interchangeable, runtime-configurable behaviors.

## Overview

Traditional object-oriented modeling of a duck hierarchy runs into a common problem: not all ducks fly, not all ducks quack, and behaviors like these don't map cleanly onto a single inheritance tree without duplicating code or creating awkward overrides. This project solves that problem by **composing behavior instead of inheriting it**.

Each duck is assigned a **flying behavior** and a **quacking behavior** at construction time (or dynamically at runtime), rather than hardcoding that logic into the duck subclass itself. This keeps the system open for extension — new behaviors or new duck species can be added without modifying existing code.

## Design Pattern: Strategy

The **Strategy Pattern** defines a family of algorithms, encapsulates each one, and makes them interchangeable. It lets the algorithm vary independently from the clients that use it.

In this project:

- `FlyBehavior` and `QuackBehavior` are defined as interfaces, each representing an interchangeable "strategy."
- Concrete implementations (e.g., `FlyWithWings`, `FlyNoWay`, `Quack`, `MuteQuack`, `Squeak`) encapsulate specific behavior variants.
- The abstract `Duck` class holds a reference to a `FlyBehavior` and a `QuackBehavior`, delegating behavior calls to these composed objects rather than implementing them directly.
- Concrete duck subclasses (e.g., `MallardDuck`, `RubberDuck`, `DecoyDuck`) simply select which strategy objects to use — the *behavior itself* lives outside the duck class hierarchy.

This produces a design that favors **composition over inheritance** and adheres to the **Open/Closed Principle**: the system is open to new behaviors and new duck types, but closed to modification of existing, tested code.

## Project Structure

```
dp-project/
├── pom.xml
├── .vscode/
└── src/
    └── main/
        └── java/
            └── ducksimulator/
                ├── Duck.java                 # Abstract base class
                ├── FlyBehavior.java          # Strategy interface
                ├── QuackBehavior.java        # Strategy interface
                ├── FlyWithWings.java         # Concrete strategy
                ├── FlyNoWay.java             # Concrete strategy
                ├── Quack.java                # Concrete strategy
                ├── MuteQuack.java            # Concrete strategy
                ├── MallardDuck.java          # Concrete duck
                ├── RubberDuck.java           # Concrete duck
                └── DuckSimulator.java        # Entry point / demo
```

> Note: adjust the file list above to match the actual class names in `src/main/java/ducksimulator`.

## Key OOP Concepts Demonstrated

| Concept | Application |
|---|---|
| **Composition over inheritance** | Ducks *have* a `FlyBehavior` and `QuackBehavior` rather than inheriting fixed behavior |
| **Program to an interface, not an implementation** | `Duck` depends on the `FlyBehavior`/`QuackBehavior` interfaces, not concrete classes |
| **Encapsulation of what varies** | Behaviors that change frequently are pulled out of the `Duck` class entirely |
| **Runtime flexibility** | Behaviors can be swapped on a duck instance after construction (e.g., `setFlyBehavior()`) |

## Getting Started

### Prerequisites

- Java JDK 11+
- Maven

### Build

```bash
mvn clean install
```

### Run

```bash
mvn exec:java -Dexec.mainClass="ducksimulator.DuckSimulator"
```

> Update the main class path above if your entry point differs.

## Example Usage

```java
Duck mallard = new MallardDuck();
mallard.performFly();   // Flies with wings
mallard.performQuack(); // Quacks

Duck rubberDuck = new RubberDuck();
rubberDuck.performFly();   // Can't fly
rubberDuck.performQuack(); // Squeaks
```

## Why This Matters

This project is a hands-on implementation of one of the most widely cited examples in the *Gang of Four* design patterns literature (as popularized in *Head First Design Patterns*). It demonstrates practical understanding of:

- Interface-driven design
- Reducing tight coupling between classes
- Writing code that is extensible without being fragile

## Author

**fatiha693**

## License

This project is for educational purposes as part of a coursework assignment on object-oriented design patterns.
