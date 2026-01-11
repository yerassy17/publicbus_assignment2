# Transport Management Project (Assignment 2)

## Description
A Java project for vehicle management. It utilizes OOP principles: abstraction, inheritance, and polymorphis.

Main functions:
- Creating and storing `Bus` and `ElectricBus` objects
- Organizing a collection of vehicles using `ArrayList` in `TransportService`
- Searching, filtering, and sorting vehicle objects
- Overriding the `toString`, `equals`, and `hashCode` methods to correctly display and compare objects

Example of output:
```
Bus { number='B1', capacity=40, route='Route 1' }
ElectricBus { number='E1', capacity=50, battery=80% }
Bus { number='B2', capacity=30, route='Route 2' }
ElectricBus { number='E1', capacity=50, battery=80% }
```

## Launch instructions
1. Download the project from GitHub or clone it:
   ```
   git clone https://github.com/yerassy17/bus_2assignment2.git
   ```
2. Go to the project folder:
   ```
   cd bus_2assignment2
   ```
3. Compile Java files:
   ```
   javac -d out src/**/*.java
   ```
4. Run the program:
   ```
   java -cp out Main
   ```


- Created the abstract class `Transport` and the subclasses `Bus` and `ElectricBus`
- Organized a collection of transport objects using `ArrayList` in `TransportService`
- Implemented search, filter, and sort methods
- Overridden the `toString`, `equals`, and `hashCode` methods
- Demonstrated the program's operation in the `Main` class
- Used OOP principles: abstraction, inheritance, polymorphism
