/*
====================================================
LECTURE 23: STATIC KEYWORD IN JAVA
====================================================

----------------------------------------------------
1. WHAT IS THE static KEYWORD?
----------------------------------------------------

PRIMARY PURPOSE:
----------------------------------------------------
• Memory Management

CORE CONCEPT:
----------------------------------------------------
When a variable, method, or block is declared
as static, it belongs to the CLASS itself
and NOT to individual objects.

----------------------------------------------------
KEY IDEA:
----------------------------------------------------
• Non-static members → Object level
• Static members     → Class level

----------------------------------------------------
EFFICIENCY:
----------------------------------------------------
• Static members are loaded ONLY ONCE
  when the class is loaded into memory
• No need to create objects using `new`
• Saves memory by avoiding duplicate copies

====================================================
2. STATIC VARIABLES
====================================================

USAGE:
----------------------------------------------------
• Used for data that is COMMON to all objects

Example:
----------------------------------------------------
• College name shared by all students

----------------------------------------------------
MEMORY ALLOCATION:
----------------------------------------------------
• Stored in Class Area
• Created ONCE at class loading time

----------------------------------------------------
ADVANTAGE:
----------------------------------------------------
• Memory efficient
• Consistent shared data

====================================================
3. STATIC METHODS
====================================================

CHARACTERISTICS:
----------------------------------------------------
• Belong to the class
• Can be called using:
  ClassName.methodName()

----------------------------------------------------
RESTRICTION 1:
----------------------------------------------------
• Static methods can access ONLY static members
  directly
• Cannot access non-static members directly

----------------------------------------------------
RESTRICTION 2:
----------------------------------------------------
• `this` keyword cannot be used
• `super` keyword cannot be used
(because no object exists)

----------------------------------------------------
WHY main() IS STATIC?
----------------------------------------------------
• JVM must run main() before creating objects
• static allows execution without object creation
• Prevents unnecessary memory allocation

====================================================
4. STATIC BLOCKS
====================================================

PURPOSE:
----------------------------------------------------
• Used to initialize static data members

EXECUTION TIMING:
----------------------------------------------------
• Runs automatically when class is loaded
• Executes ONLY ONCE
• Runs BEFORE main() method

----------------------------------------------------
IMPORTANT OBSERVATION:
----------------------------------------------------
If a class has:
• Static block
• main method

Execution order:
----------------------------------------------------
1️⃣ Static block
2️⃣ main() method

====================================================
SUMMARY OF static KEYWORD
====================================================

Type       Belongs To   Access Method                Initialization
----------------------------------------------------
Variable   Class        Shared by all objects        Once (class load)
Method     Class        ClassName.method()           N/A
Block      Class        Runs automatically           Before main()

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Static improves memory efficiency
✔ Static data is shared across objects
✔ Static methods cannot be overridden
✔ Static members are resolved at compile time

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: Why are static members memory efficient?
A: They are created only once per class.

Q: Can static method access non-static data?
A: No, directly it cannot.

Q: When does static block execute?
A: When class is loaded, before main().

----------------------------------------------------
*/

/* ==================================================
   CLASS DEMONSTRATING static KEYWORD
================================================== */
class Student {

    // Static variable (shared by all objects)
    static String collegeName;

    // Non-static variable (object-specific)
    String studentName;

    // Static block
    static {
        collegeName = "Indian Institute of Technology";
        System.out.println("Static Block Executed");
    }

    // Constructor
    Student(String name) {
        this.studentName = name;
    }

    // Static method
    static void showCollege() {
        System.out.println("College Name: " + collegeName);
    }

    // Non-static method
    void showStudent() {
        System.out.println("Student Name: " + studentName);
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture23_Static_Keyword_In_Java {

    public static void main(String[] args) {

        System.out.println("Main Method Started");

        // Calling static method without object
        Student.showCollege();

        // Creating objects
        Student s1 = new Student("Rahul");
        Student s2 = new Student("Amit");

        s1.showStudent();
        s2.showStudent();

        System.out.println("Main Method Ended");
    }
}
