import java.util.Scanner;

/*
====================================================
LECTURE NAME: INTRODUCTION TO OBJECT ORIENTED
PROGRAMMING (OOPs) IN JAVA
SOURCE: Indian Programmer Channel
====================================================

----------------------------------------------------
CORE CONCEPTS OF OOPs
----------------------------------------------------

1. WHY MOVE FROM PROCEDURAL TO OOPs?

Procedural programming focuses on functions and
lists of instructions.

OOPs focuses on OBJECTS that represent real-world
entities.

Example: Student Data Storage

Procedural Approach:
--------------------------------------------------
- You may create multiple arrays:
  rollNumber[]
  name[]
  address[]
- Or hundreds of individual variables
- This becomes messy, hard to manage, and
  error-prone as data grows

OOPs Approach:
--------------------------------------------------
- Create a single Student class
- Class acts as a template
- Each student becomes an object
- Data is well-structured and organized

----------------------------------------------------
2. CLASSES AND OBJECTS
----------------------------------------------------

CLASS:
--------------------------------------------------
- A blueprint or template
- Defines properties (data) and behaviors (methods)
- Does NOT occupy memory by itself

Example:
"Furniture" is a class

OBJECT:
--------------------------------------------------
- A real instance of a class
- Occupies memory
- Has its own state and identity

Example:
"Chair" or "Table" are objects of Furniture class

----------------------------------------------------
3. ENCAPSULATION AND SECURITY
----------------------------------------------------

OOPs is more secure than procedural programming
due to:

- Encapsulation
- Abstraction

Encapsulation:
--------------------------------------------------
- Wrapping data and methods into a single unit
  (class)
- Data is hidden using access modifiers

Access Modifiers:
--------------------------------------------------
private   → accessible only inside the class
public    → accessible everywhere

Using private variables ensures:
--------------------------------------------------
- Data cannot be modified directly
- Access only through methods (getters/setters)
- Improved security

----------------------------------------------------
PRACTICAL IMPLEMENTATION IN JAVA
----------------------------------------------------

1. CREATING A CLASS

A Student class is created with:
- name
- rollNumber

----------------------------------------------------
2. INSTANTIATING AN OBJECT
----------------------------------------------------

Syntax:
Student std1 = new Student();

new keyword:
--------------------------------------------------
- Allocates memory for the object

Constructor:
--------------------------------------------------
- Special method with same name as class
- Used to initialize objects

----------------------------------------------------
3. ACCESSING MEMBERS
----------------------------------------------------

Members (variables & methods) are accessed using:
DOT (.) operator

Example:
std1.name = "Ram";

----------------------------------------------------
4. METHODS
----------------------------------------------------

Methods:
--------------------------------------------------
- Functions defined inside a class
- Represent behavior of an object

Example:
printData() method prints student details
for the object that calls it

----------------------------------------------------
CONNECTING THE DOTS: SCANNER CLASS
----------------------------------------------------

Scanner is also an example of OOPs in Java.

Example:
Scanner sc = new Scanner(System.in);

- Scanner → Class
- sc → Object
- nextInt() → Method

sc.nextInt() reads input using object behavior

----------------------------------------------------
KEY HIGHLIGHTS
----------------------------------------------------

Blueprint Analogy:
--------------------------------------------------
- Class → Blueprint
- Object → Actual house

Efficiency:
--------------------------------------------------
- Reduces redundancy
- Stores complex related data easily

Security:
--------------------------------------------------
- private keyword protects data
- Prevents unauthorized access

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL NOTES (IMPORTANT FOR EXAMS & INTERVIEWS)
----------------------------------------------------

✔ OOPs improves readability and maintainability
✔ Real-world modeling is easier with classes
✔ Each object has its own copy of data
✔ Encapsulation = Data hiding + controlled access
✔ Constructor runs automatically when object is created
✔ Java follows OOP principles strictly

----------------------------------------------------
OOPs PILLARS (HIGH-LEVEL)
----------------------------------------------------
1. Encapsulation
2. Abstraction
3. Inheritance
4. Polymorphism

(This lecture mainly focuses on Encapsulation and
Abstraction)
----------------------------------------------------
*/

/* ==================================================
   STUDENT CLASS (BLUEPRINT)
================================================== */
class Student {

    // private data members (Encapsulation)
    private String name;
    private int rollNumber;

    // Constructor
    Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    // Method to display student data
    void printData() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture1_OOPS_Introduction {

    public static void main(String[] args) {

        // Creating Scanner object (OOPs in action)
        Scanner sc = new Scanner(System.in);

        // Taking input
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter roll number: ");
        int roll = sc.nextInt();

        // Creating Student object using constructor
        Student std1 = new Student(name, roll);

        // Calling method using object
        std1.printData();

        sc.close();
    }
}
