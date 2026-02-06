/*
====================================================
LECTURE 4: CONSTRUCTORS IN JAVA
(OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
WHAT IS A CONSTRUCTOR?
----------------------------------------------------

Definition:
----------------------------------------------------
A constructor is a special type of method used to
INITIALIZE objects.

• It is called AUTOMATICALLY when an object
  of a class is created.
• It prepares the object for use.

----------------------------------------------------
RULES OF CONSTRUCTORS
----------------------------------------------------

1) Constructor name must be EXACTLY the same
   as the class name.

2) Constructors DO NOT have a return type.
   (Not even void)

3) Constructors are invoked automatically
   when the object is created using `new`.

----------------------------------------------------
WHY USE A CONSTRUCTOR?
----------------------------------------------------

OBJECT SETUP:
----------------------------------------------------
• Used to assign initial values to object attributes
  (fields).

IMMEDIATE ACTION:
----------------------------------------------------
• Any code that must run immediately when an
  object is created is placed inside a constructor.
• Example:
  - Authentication
  - Default setup
  - Logging messages

----------------------------------------------------
TYPES OF CONSTRUCTORS
----------------------------------------------------

1️⃣ DEFAULT CONSTRUCTOR
----------------------------------------------------
• Constructor with NO parameters.

• If you do NOT create any constructor,
  Java automatically provides a hidden
  default constructor.

Usage:
----------------------------------------------------
• When all objects should start with
  the SAME default values.

----------------------------------------------------

2️⃣ PARAMETERIZED CONSTRUCTOR
----------------------------------------------------
• Constructor that accepts parameters.

Usage:
----------------------------------------------------
• Used to initialize object attributes
  with custom values provided during
  object creation.

----------------------------------------------------
CONSTRUCTOR OVERLOADING
----------------------------------------------------

Definition:
----------------------------------------------------
• A class can have MULTIPLE constructors
  with different parameter lists.

Differences can be in:
----------------------------------------------------
• Number of parameters
• Data types of parameters

Java decides which constructor to call
based on the arguments passed while
creating the object.

----------------------------------------------------
CODE EXAMPLE EXPLANATION
----------------------------------------------------

A Students class is created with:
----------------------------------------------------
• Attributes: id, age

A parameterized constructor:
----------------------------------------------------
Students(int id, int age)

• Uses `this` keyword to differentiate
  between instance variables and parameters.

When calling:
----------------------------------------------------
new Students(500, 19)

• Constructor runs automatically
• Values are assigned
• Any statements inside constructor execute

----------------------------------------------------
KEY TAKEAWAY
----------------------------------------------------

Constructors ensure that an object is:
✔ Valid
✔ Fully initialized
✔ Ready to use
from the moment it is created.

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Constructors are NOT inherited
✔ Constructors can be overloaded
✔ Constructor executes only ONCE per object
✔ Used to enforce initialization rules
✔ `this` keyword refers to current object

----------------------------------------------------
COMMON INTERVIEW QUESTIONS
----------------------------------------------------

Q: Can a constructor return a value?
A: No, constructors do not have return types.

Q: Can a class have multiple constructors?
A: Yes, using constructor overloading.

Q: What happens if no constructor is written?
A: Java provides a default constructor automatically.
----------------------------------------------------
*/

/* ==================================================
   STUDENTS CLASS (CONSTRUCTOR DEMONSTRATION)
================================================== */
class Students {

    int id;
    int age;

    // 1️⃣ Default Constructor
    Students() {
        System.out.println("Default constructor called.");
        id = 0;
        age = 0;
    }

    // 2️⃣ Parameterized Constructor
    Students(int id, int age) {
        this.id = id;
        this.age = age;
        System.out.println("Parameterized constructor called.");
    }

    // Method to display student data
    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Age: " + age);
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture4_Constructors_In_Java {

    public static void main(String[] args) {

        // Calling default constructor
        Students s1 = new Students();
        s1.display();

        System.out.println();

        // Calling parameterized constructor
        Students s2 = new Students(500, 19);
        s2.display();
    }
}
