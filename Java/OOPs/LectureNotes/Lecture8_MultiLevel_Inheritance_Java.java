/*
====================================================
LECTURE 8: MULTI-LEVEL INHERITANCE IN JAVA
(OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
WHAT IS MULTI-LEVEL INHERITANCE?
----------------------------------------------------

Definition:
----------------------------------------------------
Multi-Level Inheritance occurs when a class is
derived from another derived class, forming
a CHAIN of inheritance across multiple levels.

----------------------------------------------------
REAL-WORLD ANALOGY
----------------------------------------------------
Family hierarchy:
Grandparent → Parent → Child

• Child inherits traits from Parent
• Parent inherited traits from Grandparent
• Hence, Child indirectly inherits traits
  from Grandparent as well

----------------------------------------------------
STRUCTURE
----------------------------------------------------

In a chain like:
Class A ← Class B ← Class C

• Class A → Superclass of Class B
• Class B → Subclass of Class A
• Class B → Superclass of Class C
• Class C → Subclass of Class B

----------------------------------------------------
KEY CHARACTERISTICS
----------------------------------------------------

1️⃣ TRANSITIVE INHERITANCE
----------------------------------------------------
• The bottom-most class (Class C) inherits
  properties and methods from ALL classes
  above it (Class B and Class A)

----------------------------------------------------

2️⃣ ONE-WAY RELATIONSHIP
----------------------------------------------------
• Inheritance works bottom-up
• Class C can access members of Class B and A
• Class A CANNOT access members of Class B or C
• Parent classes do NOT know about child-specific features

----------------------------------------------------
IMPLEMENTATION IN JAVA
----------------------------------------------------

• Achieved using the extends keyword
• Used at EACH level of inheritance

Example Structure:
----------------------------------------------------

class A {
    void methodA() { }
}

class B extends A {
    void methodB() { }
}

class C extends B {
    void methodC() { }
}

----------------------------------------------------
CODE EXECUTION BEHAVIOR
----------------------------------------------------

When an object of Class C is created:
----------------------------------------------------
• It can call its own method      → methodC()
• It can call parent method       → methodB()
• It can call grandparent method  → methodA()

----------------------------------------------------
SUMMARY
----------------------------------------------------
Multi-Level Inheritance enables:
✔ Hierarchical classification
✔ Step-by-step specialization
✔ Organized and reusable code
✔ Clean extension of functionality

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Java supports multi-level inheritance using classes
✔ Access is limited by access modifiers
✔ private members are NOT directly accessible
✔ Constructors are executed from top to bottom
✔ Commonly used in layered system design

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: What is multi-level inheritance?
A: Inheritance where a class is derived from
   another derived class, forming a chain.

Q: Can Java support multi-level inheritance?
A: Yes.

Q: Can the top-most class access child methods?
A: No.

----------------------------------------------------
*/

/* ==================================================
   GRANDPARENT CLASS
================================================== */
class A {

    void methodA() {
        System.out.println("Method A (Grandparent)");
    }
}

/* ==================================================
   PARENT CLASS
================================================== */
class B extends A {

    void methodB() {
        System.out.println("Method B (Parent)");
    }
}

/* ==================================================
   CHILD CLASS
================================================== */
class C extends B {

    void methodC() {
        System.out.println("Method C (Child)");
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture8_MultiLevel_Inheritance_Java {

    public static void main(String[] args) {

        // Creating object of bottom-most class
        C obj = new C();

        // Accessing methods from all levels
        obj.methodA();  // from Class A
        obj.methodB();  // from Class B
        obj.methodC();  // from Class C
    }
}
