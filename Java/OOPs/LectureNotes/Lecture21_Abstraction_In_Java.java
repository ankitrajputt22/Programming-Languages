/*
====================================================
LECTURE 21: ABSTRACTION IN JAVA
(OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
1. WHAT IS ABSTRACTION?
----------------------------------------------------

DEFINITION:
----------------------------------------------------
Abstraction is the process of HIDING INTERNAL
IMPLEMENTATION DETAILS and showing ONLY the
ESSENTIAL FEATURES to the user.

----------------------------------------------------
GOAL OF ABSTRACTION
----------------------------------------------------
• Reduce complexity for the user
• Increase security for the developer
• Provide a clear and simple interface

----------------------------------------------------
REAL-WORLD ANALOGY: TV REMOTE
----------------------------------------------------
• User presses the POWER button
• TV turns ON or OFF

The user does NOT need to know:
----------------------------------------------------
• Internal circuitry
• Signal processing
• Electronic components

----------------------------------------------------
KEY IDEA
----------------------------------------------------
• Buttons → Interface
• Internal wiring → Hidden logic
• Plastic casing → Abstraction

----------------------------------------------------
2. HOW TO ACHIEVE ABSTRACTION IN JAVA
----------------------------------------------------

Abstraction can be achieved in TWO ways:

----------------------------------------------------
1️⃣ ABSTRACT CLASSES
----------------------------------------------------
• Can provide 0% to 100% abstraction
• May contain:
  - Abstract methods
  - Concrete (normal) methods

----------------------------------------------------
2️⃣ INTERFACES
----------------------------------------------------
• Provide 100% abstraction
• Discussed separately

----------------------------------------------------
3. ABSTRACT CLASS & ABSTRACT METHOD
----------------------------------------------------

----------------------------------------------------
ABSTRACT CLASS
----------------------------------------------------
• Declared using the 'abstract' keyword
• Cannot be instantiated (no object creation)
• Can contain:
  - Abstract methods (no body)
  - Concrete methods (with body)

Example:
----------------------------------------------------
abstract class Car { ... }

----------------------------------------------------
ABSTRACT METHOD
----------------------------------------------------
• Declared using 'abstract' keyword
• Has NO implementation
• Ends with semicolon (;)
• Must be overridden by child class

Example:
----------------------------------------------------
abstract void fuelType();

----------------------------------------------------
IMPORTANT RULE
----------------------------------------------------
If a class contains AT LEAST ONE abstract method,
the class MUST be abstract.

----------------------------------------------------
4. IMPLEMENTATION EXAMPLE (CODE LOGIC)
----------------------------------------------------

PARENT ABSTRACT CLASS:
----------------------------------------------------
Car
• Abstract method: fuelType()
• Concrete method: color()

CHILD CONCRETE CLASS:
----------------------------------------------------
Tata
• Extends Car
• Provides implementation of fuelType()

MAIN CLASS:
----------------------------------------------------
• Object created of child class
• Calls both:
  - Abstract method (implemented)
  - Concrete method (inherited)

----------------------------------------------------
5. SUMMARY
----------------------------------------------------

✔ Abstraction hides complexity
✔ Shows only required features
✔ Abstract classes define templates
✔ Child classes provide actual logic
✔ Improves security and design

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Abstract class cannot be instantiated
✔ Abstract methods force implementation
✔ Constructors are allowed in abstract classes
✔ Abstract class can have variables
✔ Used heavily in frameworks (Spring, Android)

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: What is abstraction?
A: Hiding implementation details and showing
   only essential features.

Q: Can abstract class have non-abstract methods?
A: Yes.

Q: Can we create object of abstract class?
A: No.

----------------------------------------------------
*/

/* ==================================================
   ABSTRACT PARENT CLASS
================================================== */
abstract class Car {

    // Abstract method (no body)
    abstract void fuelType();

    // Concrete method
    void color() {
        System.out.println("Car Color: Black");
    }
}

/* ==================================================
   CONCRETE CHILD CLASS
================================================== */
class Tata extends Car {

    // Implementing abstract method
    @Override
    void fuelType() {
        System.out.println("Fuel Type: Diesel");
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture21_Abstraction_In_Java {

    public static void main(String[] args) {

        // Object of child class
        Tata nexon = new Tata();

        // Calling concrete method from abstract class
        nexon.color();

        // Calling implemented abstract method
        nexon.fuelType();
    }
}
