/*
====================================================
LECTURE 6: INHERITANCE IN JAVA
(OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
WHAT IS INHERITANCE?
----------------------------------------------------

Definition:
----------------------------------------------------
Inheritance is a mechanism in Java where one class
(Child / Subclass) acquires the properties
(variables) and behaviors (methods) of another
class (Parent / Superclass).

----------------------------------------------------
REAL-WORLD ANALOGY
----------------------------------------------------
A child inherits physical and behavioral traits
from their parents.

----------------------------------------------------
RELATIONSHIP
----------------------------------------------------
Inheritance represents an "IS-A" relationship.

Examples:
• Car IS-A Vehicle
• Dog IS-A Animal
• Student IS-A Person

----------------------------------------------------
WHY USE INHERITANCE?
----------------------------------------------------

1️⃣ CODE REUSABILITY
----------------------------------------------------
• Common functionality is written once
  in the parent class
• Reused by multiple child classes
• Saves time and effort

----------------------------------------------------

2️⃣ REDUCES DUPLICATION
----------------------------------------------------
• Avoids rewriting the same code
• Cleaner and more maintainable codebase

----------------------------------------------------

3️⃣ METHOD OVERRIDING
----------------------------------------------------
• Subclass can provide its own implementation
  of a method defined in the parent class
• Enables runtime polymorphism

----------------------------------------------------
KEY TERMINOLOGY
----------------------------------------------------

SUPERCLASS (PARENT):
----------------------------------------------------
• Class whose properties and methods are inherited

SUBCLASS (CHILD):
----------------------------------------------------
• Class that inherits properties and methods

extends KEYWORD:
----------------------------------------------------
• Used to achieve inheritance in Java

----------------------------------------------------
SYNTAX OF INHERITANCE
----------------------------------------------------

class Parent {
    // parent fields and methods
}

class Child extends Parent {
    // inherits accessible members
}

----------------------------------------------------
PRACTICAL EXAMPLE
----------------------------------------------------

SCENARIO:
----------------------------------------------------
Vehicle (Parent Class)
• price
• mileage
• color

Car (Child Class)
• fuelType
• sunroof

----------------------------------------------------
OUTCOME
----------------------------------------------------
• Car object can access:
  - Its own members
  - Inherited members from Vehicle

----------------------------------------------------
INHERITANCE vs ASSOCIATION
----------------------------------------------------

IS-A (INHERITANCE):
----------------------------------------------------
• Car IS-A Vehicle

HAS-A (ASSOCIATION):
----------------------------------------------------
• Car HAS-A Engine
• Engine is a component, not a type of car

----------------------------------------------------
SUMMARY
----------------------------------------------------
Inheritance allows:
✔ Hierarchical classification
✔ Efficient code reuse
✔ Cleaner and scalable applications

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Java supports single inheritance using classes
✔ Multiple inheritance is supported via interfaces
✔ Only public and protected members are inherited
✔ private members are NOT directly accessible
✔ Constructors are NOT inherited

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: What relationship does inheritance represent?
A: IS-A relationship

Q: Which keyword is used for inheritance?
A: extends

Q: Difference between IS-A and HAS-A?
A:
IS-A → inheritance
HAS-A → association
----------------------------------------------------
*/

/* ==================================================
   PARENT CLASS (SUPERCLASS)
================================================== */
class Vehicle {

    double price;
    double mileage;
    String color;

    void displayVehicleDetails() {
        System.out.println("Vehicle Price: " + price);
        System.out.println("Vehicle Mileage: " + mileage);
        System.out.println("Vehicle Color: " + color);
    }
}

/* ==================================================
   CHILD CLASS (SUBCLASS)
================================================== */
class Car extends Vehicle {

    String fuelType;
    boolean sunroof;

    void displayCarDetails() {
        displayVehicleDetails();  // inherited method
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Sunroof Available: " + sunroof);
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture6_Inheritance_In_Java {

    public static void main(String[] args) {

        // Creating Car object
        Car car = new Car();

        // Inherited attributes
        car.price = 1200000;
        car.mileage = 18.5;
        car.color = "White";

        // Car-specific attributes
        car.fuelType = "Petrol";
        car.sunroof = true;

        // Accessing inherited + own methods
        car.displayCarDetails();
    }
}
