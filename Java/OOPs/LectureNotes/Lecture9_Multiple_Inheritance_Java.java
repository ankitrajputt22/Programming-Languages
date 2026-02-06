/*
====================================================
LECTURE 9: MULTIPLE INHERITANCE IN JAVA
(OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
WHAT IS MULTIPLE INHERITANCE?
----------------------------------------------------

Definition:
----------------------------------------------------
Multiple inheritance occurs when a single Child
Class tries to inherit properties and methods
from MORE THAN ONE Parent Class.

Example (Conceptual):
----------------------------------------------------
Class C wants to inherit from:
• Class A
• Class B

----------------------------------------------------
WHY MULTIPLE INHERITANCE IS NOT SUPPORTED
IN JAVA (WITH CLASSES)
----------------------------------------------------

The main reason is AMBIGUITY,
commonly known as the "DIAMOND PROBLEM".

----------------------------------------------------
THE DIAMOND PROBLEM
----------------------------------------------------

Scenario:
----------------------------------------------------
Class A has a method: show()
Class B has a method: show()

Class C inherits from both A and B

Now, if we do:
----------------------------------------------------
objC.show();

----------------------------------------------------
THE PROBLEM
----------------------------------------------------
The compiler gets confused:
• Should it call A.show()?
• Or should it call B.show()?

This ambiguity leads to:
----------------------------------------------------
• Confusing code
• Unpredictable behavior
• Difficult maintenance

----------------------------------------------------
JAVA DESIGN DECISION
----------------------------------------------------
To avoid ambiguity and keep the language simple:
✔ Java allows a class to extend ONLY ONE class

----------------------------------------------------
DIAMOND PROBLEM VISUALIZATION
----------------------------------------------------

        A
       / \
      B   C
       \ /
        D

• D inherits conflicting methods from B and C
• Java avoids this scenario using classes

----------------------------------------------------
HOW JAVA ACHIEVES MULTIPLE INHERITANCE
----------------------------------------------------

Java supports multiple inheritance using:
----------------------------------------------------
✔ INTERFACES

----------------------------------------------------
WHY INTERFACES WORK
----------------------------------------------------

• Interfaces do NOT provide implementation
  (historically)
• They only declare method signatures
• The implementing class MUST provide
  its own implementation

Hence:
----------------------------------------------------
✔ No ambiguity
✔ Clear behavior
✔ Safe multiple inheritance

----------------------------------------------------
KEY RULE
----------------------------------------------------
A class can:
✔ extend ONE class
✔ implement MULTIPLE interfaces

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Java supports multiple inheritance via interfaces
✔ A class can implement many interfaces
✔ Interfaces solve the diamond problem
✔ Java 8 allows default methods (still controlled)
✔ Classes keep Java simple and safe

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: Why doesn't Java support multiple inheritance?
A: To avoid ambiguity and the diamond problem.

Q: How can Java achieve multiple inheritance?
A: Using interfaces.

Q: Can a class extend two classes?
A: No.

----------------------------------------------------
*/

/* ==================================================
   INTERFACE A
================================================== */
interface A {
    void show();
}

/* ==================================================
   INTERFACE B
================================================== */
interface B {
    void show();
}

/* ==================================================
   CLASS IMPLEMENTING MULTIPLE INTERFACES
================================================== */
class C implements A, B {

    // Class C provides its own implementation
    // This removes ambiguity
    public void show() {
        System.out.println("Show method implemented in class C");
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture9_Multiple_Inheritance_Java {

    public static void main(String[] args) {

        C obj = new C();
        obj.show();   // No ambiguity
    }
}
