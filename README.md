# Vehicle Management System

## A. Project Overview
A simple Java program that manages cars, motorcycles and trucks and their drivers.
- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle`.
- **Abstraction:** `Vehicle` is abstract and declares `startEngine()` and `stopEngine()`.
- **Association:** each `Vehicle` holds a `Driver` reference, and one `Driver` can be shared by several vehicles (aggregation). The assignment also calls the Vehicle–Driver link composition; here drivers are created in `Main` and assigned with `setDriver()`.

## B. Class Hierarchy
```mermaid
classDiagram
    Vehicle <|-- Car
    Vehicle <|-- Motorcycle
    Vehicle <|-- Truck
    Vehicle o-- Driver
```
- `Vehicle` (superclass): `brand`, `year`, `driver`, `displayInfo()`.
- `Car`: `doors`, `fuelType`.
- `Motorcycle`: `hasSidecar`.
- `Truck`: `capacity`, `numAxles`.

**Overridden methods:** each subclass overrides `startEngine()` and `stopEngine()` with its own message.

**Access modifiers:**
- `private`: `driver`, subclass fields, `Driver` fields.
- `protected`: `brand` and `year`, so subclasses can use them.
- default (no modifier): `displayDriverInfo()`, visible only in the same package.
- `public`: classes, constructors and most methods.

## C. Compile and Run
```
cd src
javac *.java
java Main
```

## D. Screenshots
![Program output](docs/screenshots/output.png)
## E. Reflection
Inheritance made the design simpler because `brand`, `year`, the driver and `displayInfo()` are written only once in `Vehicle`. Method overriding let each vehicle start and stop in its own way, while one loop over a `Vehicle[]` array works with all of them.

The main challenge was choosing access levels. `protected` fields are visible to subclasses but also to other classes in the same package, so they are less safe than `private`. Default access works here because all classes are in one package, but it would stop working if `Main` and `Driver` were moved into different packages.
