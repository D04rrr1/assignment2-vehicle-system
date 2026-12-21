# Vehicle Management System

Assignment 2 — Object-Oriented Programming: Inheritance and Abstraction

## Project Overview

This project is a Java console application that manages different types of
vehicles and their assigned drivers. It demonstrates inheritance,
abstraction, method overriding, aggregation, and polymorphism.

The program creates a car, a motorcycle, and a truck, assigns drivers,
and displays their information using an array of Vehicle objects.

## Class Hierarchy

```text
Vehicle (abstract)
├── Car
├── Motorcycle
└── Truck

Vehicle → Driver (aggregation)
```

### Vehicle

Vehicle is the abstract superclass containing:

- `protected String brand`
- `protected int year`
- `private Driver driver`

Its constructor initializes the brand and year. It declares the abstract
methods `startEngine()` and `stopEngine()`.

The concrete method `displayInfo()` prints the brand and year.
`setDriver()` assigns a driver, while `displayDriverInfo()` displays the
driver's details or a message when no driver is assigned.

### Subclasses

| Class | Additional fields |
|-------|-------------------|
| Car | `int doors`, `String fuelType` |
| Motorcycle | `boolean hasSidecar` |
| Truck | `double capacity`, `int numAxles` |

All three classes directly inherit from Vehicle. Their constructors call
`super(brand, year)` to initialize the inherited fields.

Each subclass overrides:

- `startEngine()` to print its own engine-start message.
- `stopEngine()` to print its own engine-stop message.
- `displayInfo()` to display its additional fields after calling
  `super.displayInfo()`.

### Driver

Driver stores a driver's name and license number in private fields.
Its `displayDriverInfo()` method prints both values.

## Access Modifiers and Encapsulation

- **public:** Allows access to classes, constructors, and methods from
  other classes.
- **protected:** Allows Vehicle's brand and year to be accessed by
  subclasses and classes in the same package.
- **private:** Restricts access to fields within their declaring class.
  The driver reference is assigned through `setDriver()`.
- **Default access (package-private):** Applies when an access modifier
  is omitted. It permits access only within the same package.

This implementation uses public, protected, and private declarations.
The classes have no package declarations and belong to the unnamed
package. The unnamed package and package-private access are different
concepts.

## Composition and Aggregation

Vehicle has a reference to a Driver object, creating a “has-a”
relationship.

The assignment describes this relationship as both composition and
aggregation. This implementation demonstrates aggregation: drivers are
created independently, and one driver can be associated with multiple
vehicles.

For example, the same Driver object representing Alex is assigned to
both the Toyota car and the Honda motorcycle. Strict composition would
require exclusive ownership and a dependent lifetime, which this shared
driver design does not enforce.

## Polymorphism and Arrays

Main stores different vehicle types in one array:

```java
Vehicle[] vehicles = {car, motorcycle, truck};
```

A loop calls `startEngine()`, `displayInfo()`, `stopEngine()`, and
`displayDriverInfo()` for each vehicle.

Although the array contains Vehicle references, Java executes the
overridden methods of the actual object: Car, Motorcycle, or Truck.

## Null Handling

Before displaying driver information, Vehicle checks whether its driver
reference is null.

If no driver is assigned, the program prints:

```text
No driver assigned.
```

This prevents a NullPointerException when displaying an unassigned driver.

## Project Structure

```text
assignment2-vehicle-system/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── Driver.java
│   └── Main.java
├── docs/
│   └── screenshots/
│       └── program-output.png
├── README.md
└── .gitignore
```

## Compile and Run

### Terminal

Install a Java JDK and open a terminal in the project root:

```bash
cd src
javac *.java
java Main
```

### IntelliJ IDEA

1. Open the project.
2. Configure a Java JDK under File → Project Structure → Project.
3. Mark `src` as Sources Root.
4. Open `Main.java`.
5. Run `Main.main()` using the green triangle.

## Program Output

The program displays:

| Vehicle | Details | Driver |
|---------|---------|--------|
| Toyota car | 2022, 4 doors, Petrol | Alex |
| Honda motorcycle | 2023, no sidecar | Alex |
| Volvo truck | 2021, 15.5 tonnes, 3 axles | Sam |

Each vehicle prints its engine-start message, vehicle details,
engine-stop message, and driver information.

![Program output](docs/screenshots/program-output.png)

## Validation

The main program was run successfully in IntelliJ IDEA and finished
with exit code 0.

The console output confirmed that:

- All three vehicle types were processed through the Vehicle array.
- Each vehicle displayed its specific fields and engine messages.
- Alex was assigned to both the car and the motorcycle.
- Sam was assigned to the truck.

## Reflection

Inheritance simplifies this design by keeping shared fields and behavior
in Vehicle. The subclasses reuse the brand, year, and driver-handling
methods, while their constructors initialize the common fields through
super. Method overriding allows each vehicle type to provide its own
engine messages and additional information. The Vehicle array brings
these classes together so that one loop can process all three types.

The access modifiers clarify which parts of each class are available to
other classes. Protected allows subclasses to use brand and year, while
private keeps the other fields inside their declaring classes. A key
distinction is that protected also permits access within the same
package, whereas default access permits access only within that package.
Because all classes in this project are in the unnamed package, this
example does not demonstrate the difference across separate packages.