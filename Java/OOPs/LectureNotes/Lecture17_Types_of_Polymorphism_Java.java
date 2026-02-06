/*
====================================================
LECTURE 17: TYPES OF POLYMORPHISM IN JAVA
(OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
INTRODUCTION
----------------------------------------------------
Polymorphism in Java is broadly divided into
TWO main types based on WHEN the method call
is resolved:

1️⃣ Compile-Time Polymorphism
2️⃣ Runtime Polymorphism

----------------------------------------------------
1. COMPILE-TIME POLYMORPHISM
----------------------------------------------------

OTHER NAMES:
----------------------------------------------------
• Static Polymorphism
• Static Binding
• Early Binding
• Method Overloading

----------------------------------------------------
DEFINITION:
----------------------------------------------------
Compile-Time Polymorphism occurs when the
COMPILER determines which method to call
during the compilation phase.

----------------------------------------------------
MECHANISM:
----------------------------------------------------
• Compiler checks:
  - Method name
  - Number of parameters
  - Data types
  - Order of parameters
• Based on this method SIGNATURE,
  the call is resolved.

----------------------------------------------------
PROS:
----------------------------------------------------
✔ Fast execution
✔ No runtime overhead

----------------------------------------------------
CONS:
----------------------------------------------------
❌ Less flexible
❌ Behavior fixed at compile time

----------------------------------------------------
REQUIREMENT:
----------------------------------------------------
✔ Inheritance is NOT required

----------------------------------------------------
EXAMPLE:
----------------------------------------------------
Method Overloading
----------------------------------------------------

----------------------------------------------------
2. RUNTIME POLYMORPHISM
----------------------------------------------------

OTHER NAMES:
----------------------------------------------------
• Dynamic Polymorphism
• Dynamic Binding
• Late Binding
• Method Overriding

----------------------------------------------------
DEFINITION:
----------------------------------------------------
Runtime Polymorphism occurs when the method
to be executed is decided at PROGRAM EXECUTION
time (runtime).

----------------------------------------------------
MECHANISM:
----------------------------------------------------
• Uses Method Overriding
• JVM decides which method to call based on:
  - Actual OBJECT type
  - NOT reference type

----------------------------------------------------
PROS:
----------------------------------------------------
✔ Highly flexible
✔ Dynamic behavior possible

----------------------------------------------------
CONS:
----------------------------------------------------
❌ Slightly slower than compile-time
❌ Runtime overhead

----------------------------------------------------
REQUIREMENT:
----------------------------------------------------
✔ Inheritance is MANDATORY

----------------------------------------------------
EXAMPLE:
----------------------------------------------------
Method Overriding
----------------------------------------------------

----------------------------------------------------
3. COMPARISON SUMMARY
----------------------------------------------------

Feature                     Compile-Time        Runtime
--------------------------------------------------------
How achieved                Overloading         Overriding
Binding Type                Static / Early      Dynamic / Late
When resolved               Compilation         Runtime
Execution Speed             Fast                Slower
Inheritance Required        No                  Yes
Flexibility                 Low                 High

----------------------------------------------------
4. WHY INHERITANCE IS MANDATORY FOR RUNTIME
----------------------------------------------------

• Method Overriding only works when:
  Child class inherits from Parent class
• JVM must choose between:
  - Parent method
  - Child overridden method

Without inheritance:
----------------------------------------------------
• Classes are independent
• JVM has no choice to make
• Hence, no runtime polymorphism

----------------------------------------------------
FINAL SUMMARY
----------------------------------------------------
✔ Compile-Time → Overloading → Fast
✔ Runtime      → Overriding  → Flexible
✔ Both together form Polymorphism

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Compile-time polymorphism is resolved by compiler
✔ Runtime polymorphism is resolved by JVM
✔ Overloading depends on method signature
✔ Overriding depends on object type
✔ Runtime polymorphism enables dynamic behavior

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: Which polymorphism is faster?
A: Compile-Time Polymorphism

Q: Which polymorphism requires inheritance?
A: Runtime Polymorphism

Q: Binding type of method overloading?
A: Static Binding

----------------------------------------------------
*/

/* ==================================================
   COMPILE-TIME POLYMORPHISM
   (METHOD OVERLOADING)
================================================== */
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

/* ==================================================
   RUNTIME POLYMORPHISM
   (METHOD OVERRIDING)
================================================== */
class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture17_Types_of_Polymorphism_Java {

    public static void main(String[] args) {

        // Compile-Time Polymorphism
        Calculator calc = new Calculator();
        System.out.println("Add 2 ints: " + calc.add(5, 10));
        System.out.println("Add 3 ints: " + calc.add(5, 10, 15));
        System.out.println("Add doubles: " + calc.add(5.5, 2.5));

        System.out.println();

        // Runtime Polymorphism
        Animal a1 = new Dog();
        Animal a2 = new Cat();

        a1.sound();   // Dog's sound
        a2.sound();   // Cat's sound
    }
}
