/*
====================================================
LECTURE 10: INTERFACE IN JAVA
(OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
1. INTRODUCTION TO INTERFACES
----------------------------------------------------

THE PROBLEM:
----------------------------------------------------
In Java, Multiple Inheritance using classes
(one class inheriting from multiple classes)
is NOT allowed because it causes ambiguity
(the Diamond Problem).

----------------------------------------------------
THE SOLUTION:
----------------------------------------------------
Interfaces are used to achieve multiple
inheritance behavior in Java.

----------------------------------------------------
DEFINITION:
----------------------------------------------------
An interface is a SET OF ABSTRACT METHODS.

• It acts like a CONTRACT
• Any class that implements an interface
  MUST provide implementation for ALL
  methods declared in the interface

----------------------------------------------------
2. KEY CHARACTERISTICS OF INTERFACES
----------------------------------------------------

DEFAULT BEHAVIOR:
----------------------------------------------------
• All methods in an interface are:
  - public
  - abstract
• You do NOT need to write these keywords
  explicitly

----------------------------------------------------
NO METHOD BODY:
----------------------------------------------------
• Interfaces only declare methods
• They do NOT contain method bodies
  (implementation)

----------------------------------------------------
ABSTRACTION:
----------------------------------------------------
• Interfaces provide 100% abstraction
• Only method declarations are visible

----------------------------------------------------
NO INSTANTIATION:
----------------------------------------------------
• You CANNOT create an object of an interface
• Objects are created only for classes
  that IMPLEMENT the interface

----------------------------------------------------
NO CONSTRUCTORS:
----------------------------------------------------
• Interfaces do not have constructors
• Because objects of interfaces cannot be created

----------------------------------------------------
3. IMPLEMENTATION DETAILS
----------------------------------------------------

KEYWORDS:
----------------------------------------------------
• Classes use extends to inherit classes
• Classes use implements to implement interfaces

----------------------------------------------------
MANDATORY OVERRIDING:
----------------------------------------------------
• If a class implements an interface,
  it MUST override ALL methods of that interface
• Otherwise, the class must be declared abstract

----------------------------------------------------
OBJECT CREATION SYNTAX:
----------------------------------------------------

InterfaceName obj = new ImplementingClassName();

Example:
Animal lion = new Lion();

• Animal → Interface
• Lion   → Implementing class

----------------------------------------------------
4. REAL-WORLD ANALOGY: PIZZA EXAMPLE
----------------------------------------------------

HEAD CHEF:
----------------------------------------------------
• Defines a standard Pizza Recipe
• Acts like an INTERFACE
• Declares steps:
  - Make Dough
  - Prepare Sauce
  - Shape Dough
  - Bake

JUNIOR CHEFS:
----------------------------------------------------
• Implement the recipe
• Follow the same steps
• But each can have their own style

----------------------------------------------------
5. ADVANTAGES & DISADVANTAGES
----------------------------------------------------

ADVANTAGES:
----------------------------------------------------
✔ Achieves Multiple Inheritance
✔ Enforces standard structure
✔ Supports loose coupling
✔ Improves scalability and flexibility

DISADVANTAGES:
----------------------------------------------------
❌ Everything is public
❌ Class is forced to implement all methods
   even if some are not required

----------------------------------------------------
6. CODE EXAMPLE SUMMARY
----------------------------------------------------

Interface:
----------------------------------------------------
Car
• Method: start()

Implementing Classes:
----------------------------------------------------
• ElectricCar → "Electric car starting..."
• DieselCar  → "Diesel car starting..."

Main:
----------------------------------------------------
• Uses interface reference
• Demonstrates polymorphism

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Interfaces support multiple inheritance
✔ A class can implement multiple interfaces
✔ Interfaces improve loose coupling
✔ Interface reference enables runtime polymorphism
✔ Widely used in frameworks (Spring, Android, etc.)

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: Why use interface instead of class?
A: To achieve abstraction and multiple inheritance.

Q: Can we create an object of interface?
A: No.

Q: Can a class implement multiple interfaces?
A: Yes.

----------------------------------------------------
*/

/* ==================================================
   INTERFACE DECLARATION
================================================== */
interface Car {

    void start();  // public abstract by default
}

/* ==================================================
   IMPLEMENTING CLASS 1
================================================== */
class ElectricCar implements Car {

    public void start() {
        System.out.println("Electric car starting...");
    }
}

/* ==================================================
   IMPLEMENTING CLASS 2
================================================== */
class DieselCar implements Car {

    public void start() {
        System.out.println("Diesel car starting...");
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture10_Interface_In_Java {

    public static void main(String[] args) {

        // Interface reference with implementing class object
        Car car1 = new ElectricCar();
        Car car2 = new DieselCar();

        // Polymorphic behavior
        car1.start();
        car2.start();
    }
}
