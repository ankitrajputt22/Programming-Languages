/*
====================================================
LECTURE 11: MULTIPLE INHERITANCE USING INTERFACES
(SOLVING THE DIAMOND PROBLEM IN JAVA)
====================================================

----------------------------------------------------
1. THE PROBLEM: DIAMOND PROBLEM
----------------------------------------------------

WHAT IS THE DIAMOND PROBLEM?
----------------------------------------------------
The Diamond Problem occurs in multiple inheritance
when a class inherits from two parent classes that
have methods with the SAME name.

----------------------------------------------------
SCENARIO
----------------------------------------------------
• Class A has a method: run()
• Class B has a method: run()
• Class C tries to inherit from both A and B

----------------------------------------------------
THE CONFLICT
----------------------------------------------------
If an object of Class C calls:
obj.run();

The compiler cannot decide:
• Should A.run() be executed?
• Or should B.run() be executed?

----------------------------------------------------
RESULT
----------------------------------------------------
This ambiguity creates confusion and unreliable
behavior.

----------------------------------------------------
JAVA'S DESIGN DECISION
----------------------------------------------------
To avoid ambiguity:
✔ Java does NOT support multiple inheritance
  using classes.

----------------------------------------------------
2. THE SOLUTION: USING INTERFACES
----------------------------------------------------

WHY INTERFACES WORK
----------------------------------------------------
• Interfaces DO NOT contain method bodies
• They only declare method signatures
• No implementation = no ambiguity

----------------------------------------------------
NO IMPLEMENTATION IN PARENTS
----------------------------------------------------
Interface A:
    void run();

Interface B:
    void run();

• Both declare the method
• Neither provides implementation

----------------------------------------------------
SINGLE IMPLEMENTATION IN CHILD
----------------------------------------------------
Class C implements both interfaces and provides
ONE single implementation of run().

----------------------------------------------------
NO AMBIGUITY
----------------------------------------------------
When obj.run() is called:
✔ Only the implementation inside Class C runs
✔ No confusion
✔ No diamond problem

----------------------------------------------------
3. IMPLEMENTATION STRUCTURE
----------------------------------------------------

Interface A  → declares run()
Interface B  → declares run()

Class C:
----------------------------------------------------
• implements A, B
• defines run() once

----------------------------------------------------
4. SUMMARY: WHY THIS APPROACH WORKS
----------------------------------------------------

CLASS INHERITANCE:
----------------------------------------------------
• Multiple method bodies
• Same method name
• Leads to ambiguity ❌

INTERFACE IMPLEMENTATION:
----------------------------------------------------
• Multiple declarations
• Only ONE implementation
• No ambiguity ✔

----------------------------------------------------
FINAL NOTE
----------------------------------------------------
This design keeps Java:
✔ Clean
✔ Safe
✔ Simple
✔ Flexible

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Java allows multiple inheritance via interfaces
✔ A class can implement multiple interfaces
✔ Interfaces remove ambiguity
✔ This is a key interview concept
✔ Commonly asked with "Why Java avoids MI?"

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: What is the Diamond Problem?
A: Ambiguity caused when multiple parent classes
   contain the same method.

Q: How does Java solve the Diamond Problem?
A: By using interfaces.

Q: Can a class implement multiple interfaces?
A: Yes.

----------------------------------------------------
*/

/* ==================================================
   INTERFACE A
================================================== */
interface A {
    void run();
}

/* ==================================================
   INTERFACE B
================================================== */
interface B {
    void run();
}

/* ==================================================
   CLASS IMPLEMENTING MULTIPLE INTERFACES
================================================== */
class C implements A, B {

    // Single implementation removes ambiguity
    public void run() {
        System.out.println("C class run method");
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture11_Multiple_Inheritance_Using_Interfaces {

    public static void main(String[] args) {

        // Creating object of implementing class
        C obj = new C();

        // Calling method
        obj.run();
    }
}
