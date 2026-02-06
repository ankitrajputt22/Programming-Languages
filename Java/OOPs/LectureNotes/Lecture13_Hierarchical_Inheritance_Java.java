/*
====================================================
LECTURE 13: HIERARCHICAL INHERITANCE IN JAVA
(OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
1. WHAT IS HIERARCHICAL INHERITANCE?
----------------------------------------------------

Definition:
----------------------------------------------------
Hierarchical inheritance occurs when ONE parent
class is inherited by MULTIPLE child classes.

----------------------------------------------------
BIOLOGY ANALOGY
----------------------------------------------------
Family Tree:
• One grandfather
• Multiple children (Father, Uncle, etc.)

In Java:
----------------------------------------------------
• One Parent class (root)
• Multiple Child classes (branches)

----------------------------------------------------
STRUCTURE
----------------------------------------------------

        Class A (Parent)
           |
   --------------------
   |        |        |
Class B  Class C  Class D
 (Child)  (Child)  (Child)

----------------------------------------------------
KEY POINT
----------------------------------------------------
✔ One parent → multiple children is ALLOWED
✔ One child → multiple parents is NOT allowed
  (with classes)

----------------------------------------------------
WHY IT IS IMPORTANT
----------------------------------------------------
• Very common inheritance pattern
• Promotes code reuse
• Keeps shared logic in one place

----------------------------------------------------
2. CODE IMPLEMENTATION
----------------------------------------------------

PARENT CLASS:
----------------------------------------------------
Class A
• Contains common method: print()

CHILD CLASS 1:
----------------------------------------------------
Class B extends A
• Has its own method: printB()

CHILD CLASS 2:
----------------------------------------------------
Class C extends A
• Has its own method: printC()

----------------------------------------------------
ACCESSING METHODS
----------------------------------------------------

• Object of Class B can access:
  - print()  → from Class A
  - printB() → from Class B

• Object of Class C can access:
  - print()  → from Class A
  - printC() → from Class C

----------------------------------------------------
3. OUTPUT BEHAVIOR
----------------------------------------------------

• objB.print() → calls Class A method
• objC.print() → also calls Class A method

This proves:
----------------------------------------------------
✔ Parent class properties are shared
  among multiple child classes

----------------------------------------------------
4. SUMMARY
----------------------------------------------------

Hierarchical inheritance represents:
----------------------------------------------------
✔ One-to-many relationship
✔ One base class
✔ Multiple specialized subclasses

It is used when:
----------------------------------------------------
• Classes share common behavior
• Each class also has unique features

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Java fully supports hierarchical inheritance
✔ All children share parent’s public/protected members
✔ private members are NOT directly accessible
✔ Improves maintainability and readability
✔ Widely used in real-world applications

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: What is hierarchical inheritance?
A: One parent class inherited by multiple child classes.

Q: Is hierarchical inheritance allowed in Java?
A: Yes.

Q: How is it different from multiple inheritance?
A:
• Hierarchical → one parent, many children (allowed)
• Multiple     → many parents, one child (not allowed)

----------------------------------------------------
*/

/* ==================================================
   PARENT CLASS
================================================== */
class A {

    void print() {
        System.out.println("Print method from Class A (Parent)");
    }
}

/* ==================================================
   CHILD CLASS B
================================================== */
class B extends A {

    void printB() {
        System.out.println("PrintB method from Class B (Child)");
    }
}

/* ==================================================
   CHILD CLASS C
================================================== */
class C extends A {

    void printC() {
        System.out.println("PrintC method from Class C (Child)");
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture13_Hierarchical_Inheritance_Java {

    public static void main(String[] args) {

        // Object of Child Class B
        B objB = new B();
        objB.print();    // Parent method
        objB.printB();   // Child B method

        System.out.println();

        // Object of Child Class C
        C objC = new C();
        objC.print();    // Parent method
        objC.printC();   // Child C method
    }
}
