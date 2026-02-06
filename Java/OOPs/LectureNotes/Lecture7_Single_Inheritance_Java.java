/*
====================================================
LECTURE 7: SINGLE INHERITANCE IN JAVA
(OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
WHAT IS SINGLE INHERITANCE?
----------------------------------------------------

Definition:
----------------------------------------------------
Single Inheritance occurs when ONE Child Class
inherits properties (variables) and behaviors
(methods) from ONE Parent Class.

----------------------------------------------------
STRUCTURE
----------------------------------------------------
• Represents a basic "IS-A" relationship
• Child class is a more specific form of
  the parent class

Example:
----------------------------------------------------
HR IS-A Employee

----------------------------------------------------
SIMPLICITY
----------------------------------------------------
• Single inheritance is the MOST SIMPLE
  form of inheritance
• Easy to understand and implement
• Widely used in real-world applications

----------------------------------------------------
HOW TO IMPLEMENT SINGLE INHERITANCE IN JAVA
----------------------------------------------------

Step 1️⃣ DEFINE THE PARENT CLASS
----------------------------------------------------
• Create a class with common attributes or methods
• Example: Employee class with salary() method

----------------------------------------------------

Step 2️⃣ DEFINE THE CHILD CLASS
----------------------------------------------------
• Create another class
• Use the extends keyword
• Add child-specific methods

Syntax:
----------------------------------------------------
class Child extends Parent {
    // child-specific code
}

----------------------------------------------------

Step 3️⃣ USING THE OBJECT
----------------------------------------------------
• Create object of CHILD class
• Child object can access:
  - Its own methods
  - Inherited methods from parent

----------------------------------------------------
PRACTICAL CODE SUMMARY
----------------------------------------------------

Parent Class:
----------------------------------------------------
Employee
• Method: salary()

Child Class:
----------------------------------------------------
HR
• Method: bonus()

----------------------------------------------------
RESULT
----------------------------------------------------

HR obj = new HR();
obj.salary();   // Parent logic
obj.bonus();    // Child logic

----------------------------------------------------
KEY BENEFIT
----------------------------------------------------
Single inheritance enables:
✔ Code reusability
✔ Clean structure
✔ Reduced duplication
✔ Easy maintenance

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Java allows single inheritance using classes
✔ A child class can extend ONLY ONE parent class
✔ All public and protected members are inherited
✔ private members are NOT directly accessible
✔ Constructors are NOT inherited

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: What is single inheritance?
A: When one child class inherits from one parent class.

Q: Which keyword is used to implement inheritance?
A: extends

Q: Can Java support multiple inheritance using classes?
A: No (only through interfaces)
----------------------------------------------------
*/

/* ==================================================
   PARENT CLASS
================================================== */
class Employee {

    void salary() {
        System.out.println("Employee salary is credited.");
    }
}

/* ==================================================
   CHILD CLASS
================================================== */
class HR extends Employee {

    void bonus() {
        System.out.println("HR bonus is credited.");
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture7_Single_Inheritance_Java {

    public static void main(String[] args) {

        // Creating object of child class
        HR obj = new HR();

        // Accessing parent class method
        obj.salary();

        // Accessing child class method
        obj.bonus();
    }
}
