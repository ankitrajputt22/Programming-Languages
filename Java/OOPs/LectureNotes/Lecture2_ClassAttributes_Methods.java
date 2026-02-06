/*
====================================================
LECTURE NAME: CLASS ATTRIBUTES AND CLASS METHODS
(IN JAVA — OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
OVERVIEW
----------------------------------------------------
This lecture explains how class attributes and
class methods define the PROPERTIES and BEHAVIOR
of objects in Java.

Every object in Java is made up of:
1) State  → Attributes (data members)
2) Behavior → Methods (functions)

----------------------------------------------------
1. CLASS ATTRIBUTES
----------------------------------------------------

Attributes (also called data members or fields)
are variables defined inside a class.

They represent the PROPERTIES of an object.

Example:
In a Student class, attributes can be:
- String name
- int rollNumber
- String address

----------------------------------------------------
ACCESSING ATTRIBUTES
----------------------------------------------------

Attributes are accessed using:
- An object of the class
- The dot (.) operator

Example:
Student std1 = new Student();
std1.name = "Rahul";

----------------------------------------------------
ATTRIBUTE INDEPENDENCE
----------------------------------------------------

Each object has its OWN COPY of attributes.

Example:
Student std1 = new Student();
Student std2 = new Student();

Changing std1.name does NOT affect std2.name.

This is because:
✔ Objects store data independently in memory.

----------------------------------------------------
THE final KEYWORD
----------------------------------------------------

If an attribute is declared as final:
- Its value cannot be changed once initialized.

Example:
final int rollNumber = 10;

This is useful when:
- A value should remain constant
- Data integrity is required

----------------------------------------------------
2. CLASS METHODS
----------------------------------------------------

Methods are FUNCTIONS defined inside a class.

They represent the BEHAVIOR or ACTIONS
an object can perform.

----------------------------------------------------
METHOD STRUCTURE
----------------------------------------------------

A method consists of:
- Access modifier (public, private, etc.)
- Return type (void, int, String, etc.)
- Method name
- Method body (logic)

Example:
public void eat() {
    // logic
}

----------------------------------------------------
CALLING METHODS
----------------------------------------------------

Methods are called using:
- Object name
- Dot (.) operator

Example:
Dog dog1 = new Dog();
dog1.eat();

----------------------------------------------------
CONTEXTUAL DATA
----------------------------------------------------

When a method is called:
- It uses the attributes of THE OBJECT
  that called it.

Example:
dog1.name = "Bruno";
dog1.eat();

The eat() method will use:
✔ name = "Bruno"

----------------------------------------------------
SUMMARY OF OBJECTS
----------------------------------------------------

Every object in Java is a combination of:

STATE (Attributes):
- What the object has
- What the object knows

BEHAVIOR (Methods):
- What the object does

By mastering attributes and methods,
you can model real-world entities effectively.

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL NOTES (IMPORTANT FOR LEARNING)
----------------------------------------------------

✔ Attributes define data
✔ Methods define actions
✔ Objects interact using methods
✔ Dot operator connects object with its members
✔ final keyword makes variables immutable
✔ Attributes + Methods = Complete Object

----------------------------------------------------
COMMON INTERVIEW QUESTION
----------------------------------------------------
Q: What is an object in Java?
A: An object is an instance of a class that
   contains attributes (state) and methods
   (behavior).
----------------------------------------------------
*/

/* ==================================================
   STUDENT CLASS (ATTRIBUTES DEMONSTRATION)
================================================== */
class Student {

    // Attributes (Data Members)
    String name;
    final int rollNumber;   // final attribute
    String address;

    // Constructor to initialize final variable
    Student(String name, int rollNumber, String address) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.address = address;
    }

    // Method (Behavior)
    void printDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Address: " + address);
    }
}

/* ==================================================
   DOG CLASS (METHOD DEMONSTRATION)
================================================== */
class Dog {

    // Attribute
    String name;

    // Method
    void eat() {
        System.out.println(name + " is eating.");
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture2_ClassAttributes_Methods {

    public static void main(String[] args) {

        // Creating Student objects
        Student std1 = new Student("Rahul", 1, "Delhi");
        Student std2 = new Student("Amit", 2, "Mumbai");

        // Accessing attributes
        std1.name = "Rahul Sharma";   // allowed
        // std1.rollNumber = 10;      // ❌ not allowed (final)

        // Calling methods
        std1.printDetails();
        System.out.println();
        std2.printDetails();

        // Creating Dog object
        Dog dog1 = new Dog();
        dog1.name = "Bruno";

        // Calling method (behavior)
        dog1.eat();
    }
}
