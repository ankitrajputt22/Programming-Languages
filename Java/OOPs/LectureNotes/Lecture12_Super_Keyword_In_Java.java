/*
====================================================
LECTURE 12: super KEYWORD IN JAVA
(OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
1. WHAT IS THE super KEYWORD?
----------------------------------------------------

Definition:
----------------------------------------------------
The super keyword is a reference variable used
to refer to the IMMEDIATE PARENT class object.

----------------------------------------------------
WHY super IS NEEDED
----------------------------------------------------
When a parent class and child class have:
• Same variable names
• Same method names (method overriding)

Java gives PRIORITY to the child class members.

To access the parent class version, we use:
----------------------------------------------------
super

----------------------------------------------------
WHEN TO USE super
----------------------------------------------------
• When parent and child have same variable name
• When a method is overridden
• When calling parent class constructor

----------------------------------------------------
2. THREE USES OF super KEYWORD
----------------------------------------------------

----------------------------------------------------
A. INVOKING PARENT CLASS VARIABLES
----------------------------------------------------

Scenario:
----------------------------------------------------
• Parent class has variable: color
• Child class also has variable: color

Default behavior:
----------------------------------------------------
color → refers to CHILD variable

Using super:
----------------------------------------------------
super.color → refers to PARENT variable

----------------------------------------------------
B. INVOKING PARENT CLASS METHODS
----------------------------------------------------

Scenario:
----------------------------------------------------
• Parent and child both have eat() method
• Child overrides the method

Default behavior:
----------------------------------------------------
eat() → calls CHILD method

Using super:
----------------------------------------------------
super.eat() → calls PARENT method

----------------------------------------------------
WHY THIS IS USEFUL
----------------------------------------------------
• To reuse parent logic
• To extend behavior instead of replacing it

----------------------------------------------------
C. INVOKING PARENT CLASS CONSTRUCTOR
----------------------------------------------------

How:
----------------------------------------------------
Use super() inside child constructor

Important Rule:
----------------------------------------------------
• super() MUST be the FIRST statement
  inside the constructor

Execution Order:
----------------------------------------------------
• Parent constructor runs first
• Then child constructor runs

----------------------------------------------------
3. KEY TAKEAWAY
----------------------------------------------------

✔ super maintains connection with parent class
✔ Helps access overridden variables & methods
✔ Essential in inheritance-based designs
✔ Very important for interviews & real projects

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ super refers ONLY to immediate parent
✔ super cannot access child-specific members
✔ If no super() is written, Java calls it implicitly
✔ Constructors execute top-to-bottom in inheritance
✔ Used heavily in method overriding

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: What is super keyword?
A: A reference variable to access parent class members.

Q: Can super() be placed anywhere in constructor?
A: No, it must be the FIRST statement.

Q: How many ways can super be used?
A: Three (variables, methods, constructor)

----------------------------------------------------
*/

/* ==================================================
   PARENT CLASS
================================================== */
class Animal {

    String color = "White";

    Animal() {
        System.out.println("Animal is created");
    }

    void eat() {
        System.out.println("Animal is eating");
    }
}

/* ==================================================
   CHILD CLASS
================================================== */
class Dog extends Animal {

    String color = "Black";

    Dog() {
        super(); // calls parent constructor
        System.out.println("Dog is created");
    }

    void printColor() {
        System.out.println("Dog color: " + color);          // child variable
        System.out.println("Animal color: " + super.color); // parent variable
    }

    void eat() {
        System.out.println("Dog is eating");
        super.eat(); // calling parent method
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture12_Super_Keyword_In_Java {

    public static void main(String[] args) {

        Dog d = new Dog();

        System.out.println();
        d.printColor();

        System.out.println();
        d.eat();
    }
}
