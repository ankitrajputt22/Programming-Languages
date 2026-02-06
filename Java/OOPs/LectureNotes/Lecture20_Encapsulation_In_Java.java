/*
====================================================
LECTURE 20: ENCAPSULATION IN JAVA
(OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
1. WHAT IS ENCAPSULATION?
----------------------------------------------------

ETYMOLOGY:
----------------------------------------------------
The word Encapsulation comes from "Capsule".
A capsule binds different medicines into
a single protective unit.

----------------------------------------------------
DEFINITION:
----------------------------------------------------
Encapsulation is the process of:
• Binding data members (variables)
• And the methods that operate on that data
into a SINGLE UNIT called a CLASS.

This is also known as:
----------------------------------------------------
• Data Binding

----------------------------------------------------
PRIMARY BENEFIT:
----------------------------------------------------
SECURITY

Encapsulation prevents direct access to a
class’s internal data and allows controlled,
safe interaction with it.

----------------------------------------------------
2. HOW TO ACHIEVE ENCAPSULATION
----------------------------------------------------

Encapsulation is achieved in TWO STEPS:

----------------------------------------------------
STEP 1: DATA HIDING
----------------------------------------------------
• Declare all variables as PRIVATE
• Prevents direct access from outside classes

Example:
----------------------------------------------------
private int age;

----------------------------------------------------
STEP 2: CONTROLLED ACCESS
----------------------------------------------------
• Provide PUBLIC methods to access data
• These are called:
  - Getter methods
  - Setter methods

----------------------------------------------------
3. GETTERS AND SETTERS
----------------------------------------------------

GETTER METHODS:
----------------------------------------------------
• Used to READ private variables
• Return the value
• Naming convention: getVariableName()

Example:
----------------------------------------------------
public int getAge()

----------------------------------------------------

SETTER METHODS:
----------------------------------------------------
• Used to MODIFY private variables
• Accept parameters
• Often include VALIDATION logic

Example:
----------------------------------------------------
public void setAge(int age)

----------------------------------------------------
WHY VALIDATION IS IMPORTANT
----------------------------------------------------
• Prevents invalid data
• Gives full control over data assignment

----------------------------------------------------
4. REAL-WORLD ANALOGY: THE FORT (KILA)
----------------------------------------------------

Imagine a large fort:
----------------------------------------------------
• All important resources are inside
• Walls block direct access

There are ONLY TWO GATES:
----------------------------------------------------
• GET Gate  → to take something out
• SET Gate  → to put something in

----------------------------------------------------
IMPORTANT RULE:
----------------------------------------------------
You CANNOT jump over the walls.
You MUST use the gates.

In Java:
----------------------------------------------------
• Walls  → private variables
• Gates  → getters & setters

----------------------------------------------------
5. CODE IMPLEMENTATION OVERVIEW
----------------------------------------------------

STUDENT CLASS:
----------------------------------------------------
• Private variables:
  - name
  - age
  - rollNumber

• Public methods:
  - setName(), getName()
  - setAge(), getAge()
  - setRollNumber(), getRollNumber()

----------------------------------------------------
MAIN CLASS:
----------------------------------------------------
• Direct access to variables causes ERROR
• Data must be accessed using methods

----------------------------------------------------
6. SUMMARY
----------------------------------------------------

✔ Data is hidden
✔ Access is controlled
✔ Security is improved
✔ Code becomes robust & maintainable

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Encapsulation is a core pillar of OOP
✔ Always keep variables private
✔ Use setters for validation
✔ Use getters for safe access
✔ Improves maintainability & debugging

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: What is Encapsulation?
A: Wrapping data and methods into a single unit
   with controlled access.

Q: How is Encapsulation achieved?
A: Using private variables and public getters/setters.

Q: Main benefit of Encapsulation?
A: Security and data integrity.

----------------------------------------------------
*/

/* ==================================================
   STUDENT CLASS (ENCAPSULATION DEMO)
================================================== */
class Student {

    // Private data members (Data Hiding)
    private String name;
    private int age;
    private int rollNumber;

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for age (with validation)
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid Age!");
        }
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for roll number
    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    // Getter for roll number
    public int getRollNumber() {
        return rollNumber;
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture20_Encapsulation_In_Java {

    public static void main(String[] args) {

        Student s1 = new Student();

        // ❌ Direct access NOT allowed
        // s1.name = "Rahul";    // Compilation Error
        // s1.age = 20;         // Compilation Error

        // ✅ Access using setters
        s1.setName("Rahul");
        s1.setAge(20);
        s1.setRollNumber(101);

        // ✅ Access using getters
        System.out.println("Name: " + s1.getName());
        System.out.println("Age: " + s1.getAge());
        System.out.println("Roll No: " + s1.getRollNumber());
    }
}
