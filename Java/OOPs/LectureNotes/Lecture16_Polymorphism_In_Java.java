/*
====================================================
LECTURE 16: POLYMORPHISM IN JAVA
(OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
1. WHAT IS POLYMORPHISM?
----------------------------------------------------

Etymology:
----------------------------------------------------
• Poly   → Many
• Morphs → Forms

----------------------------------------------------
Definition:
----------------------------------------------------
Polymorphism is the ability of a single entity
(object, variable, or method) to EXIST IN MORE
THAN ONE FORM.

----------------------------------------------------
KEY IDEA
----------------------------------------------------
If you understand:
✔ Method Overloading
✔ Method Overriding

Then you already understand most of Polymorphism.

----------------------------------------------------
2. REAL-WORLD ANALOGIES
----------------------------------------------------

THE MOTHER ANALOGY:
----------------------------------------------------
• Same woman
• Different roles depending on context:
  - Mother to children
  - Wife to husband
  - Daughter to parents
  - Employee at office
  - Friend in society

The PERSON is same,
the ROLE (behavior) changes.

----------------------------------------------------
LORD VISHNU ANALOGY:
----------------------------------------------------
• Same entity (Vishnu)
• Different forms (avatars):
  - Ram
  - Krishna
  - Parashurama

The FORM changes based on era (Yuga),
but the entity remains the same.

----------------------------------------------------
3. POLYMORPHISM IN CODING (PRACTICAL USE)
----------------------------------------------------

BANKING SYSTEM EXAMPLE:
----------------------------------------------------

Parent Class:
----------------------------------------------------
Bank
• Method: rateOfInterest()
• Default value: 5%

Child Classes:
----------------------------------------------------
• SBI
• PNB
• HDFC

----------------------------------------------------
POLYMORPHIC BEHAVIOR
----------------------------------------------------
• Method name is SAME
• Implementation is DIFFERENT
• Behavior depends on object type

----------------------------------------------------
ADVANTAGE
----------------------------------------------------
• No need to create methods like:
  rateOfSBI(), rateOfPNB(), rateOfHDFC()
• Code is readable and maintainable

----------------------------------------------------
4. TYPES OF POLYMORPHISM
----------------------------------------------------

----------------------------------------------------
A. COMPILE-TIME POLYMORPHISM
(Method Overloading)
----------------------------------------------------

• Same method name
• Different parameters
• Decision made at COMPILE TIME
• Achieved using Method Overloading

----------------------------------------------------

----------------------------------------------------
B. RUNTIME POLYMORPHISM
(Method Overriding)
----------------------------------------------------

• Same method name & parameters
• Different implementations in child classes
• Decision made at RUNTIME
• Achieved using Method Overriding

----------------------------------------------------
5. CODE SUMMARY
----------------------------------------------------

OVERLOADING DEMO:
----------------------------------------------------
sum(int, int)
sum(int, int, int)
sum(String, String)

----------------------------------------------------
OVERRIDING DEMO:
----------------------------------------------------
rateOfInterest() overridden in:
• SBI
• PNB
• HDFC

----------------------------------------------------
FINAL SUMMARY
----------------------------------------------------
✔ One interface / method
✔ Multiple behaviors
✔ Cleaner code
✔ Core pillar of OOPs

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Polymorphism improves flexibility
✔ Same interface, different implementations
✔ Overloading → Compile-time
✔ Overriding  → Runtime
✔ Widely used in frameworks & real systems

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: What is polymorphism?
A: Ability of one entity to take multiple forms.

Q: Types of polymorphism in Java?
A: Compile-time and Runtime.

Q: Which is faster?
A: Compile-time polymorphism.

----------------------------------------------------
*/

/* ==================================================
   COMPILE-TIME POLYMORPHISM
   (METHOD OVERLOADING)
================================================== */
class Calculator {

    int sum(int a, int b) {
        return a + b;
    }

    int sum(int a, int b, int c) {
        return a + b + c;
    }

    String sum(String x, String y) {
        return x + y;
    }
}

/* ==================================================
   RUNTIME POLYMORPHISM
   (METHOD OVERRIDING)
================================================== */
class Bank {

    double rateOfInterest() {
        return 5.0;
    }
}

class SBI extends Bank {

    @Override
    double rateOfInterest() {
        return 6.5;
    }
}

class PNB extends Bank {

    @Override
    double rateOfInterest() {
        return 6.0;
    }
}

class HDFC extends Bank {

    @Override
    double rateOfInterest() {
        return 7.0;
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture16_Polymorphism_In_Java {

    public static void main(String[] args) {

        // Compile-Time Polymorphism
        Calculator calc = new Calculator();
        System.out.println("Sum (2 ints): " + calc.sum(5, 7));
        System.out.println("Sum (3 ints): " + calc.sum(5, 7, 8));
        System.out.println("Sum (Strings): " + calc.sum("Indian", "Programmer"));

        System.out.println();

        // Runtime Polymorphism
        Bank b1 = new SBI();
        Bank b2 = new PNB();
        Bank b3 = new HDFC();

        System.out.println("SBI Interest: " + b1.rateOfInterest());
        System.out.println("PNB Interest: " + b2.rateOfInterest());
        System.out.println("HDFC Interest: " + b3.rateOfInterest());
    }
}
