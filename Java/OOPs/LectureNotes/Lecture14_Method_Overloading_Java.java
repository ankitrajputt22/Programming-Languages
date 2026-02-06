/*
====================================================
LECTURE 14: METHOD OVERLOADING IN JAVA
(OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
1. WHAT IS METHOD OVERLOADING?
----------------------------------------------------

Definition:
----------------------------------------------------
Method Overloading allows a class to have MORE
THAN ONE METHOD with the SAME NAME, as long as
their PARAMETER LISTS are DIFFERENT.

----------------------------------------------------
IMPORTANT CONTEXT
----------------------------------------------------
• In Java (OOP), functions inside a class
  are called METHODS
• Hence, this concept is called Method Overloading
• In procedural languages like C, this is often
  referred to as Function Overloading

----------------------------------------------------
2. KEY CONDITIONS FOR METHOD OVERLOADING
----------------------------------------------------

For methods to be overloaded (and avoid compiler
errors), the following rules must be satisfied:

----------------------------------------------------
1️⃣ SAME METHOD NAME
----------------------------------------------------
• All overloaded methods must have
  EXACTLY the same name

----------------------------------------------------
2️⃣ DIFFERENT NUMBER OF ARGUMENTS
----------------------------------------------------
Example:
• sum(int a, int b)
• sum(int a, int b, int c)

----------------------------------------------------
3️⃣ DIFFERENT DATA TYPES
----------------------------------------------------
Even if the number of parameters is the same,
their DATA TYPES must be different.

Example:
• sum(int a, int b)
• sum(String x, String y)

----------------------------------------------------
IMPORTANT NOTE
----------------------------------------------------
✔ At least ONE of the above conditions
  must be satisfied

----------------------------------------------------
3. WHY USE METHOD OVERLOADING?
----------------------------------------------------

READABILITY:
----------------------------------------------------
• Same operation, same method name
• Makes code cleaner and easier to understand

MEMORY / NAMING EASE:
----------------------------------------------------
• No need to remember multiple method names
• Avoids names like:
  sumInt(), sumDouble(), sumThreeInts()

----------------------------------------------------
4. CODE EXAMPLE SUMMARY
----------------------------------------------------

The following variations of sum() are used:

----------------------------------------------------
sum(int a, int b)
----------------------------------------------------
• Adds two integers
• Example: 5 + 7 = 12

----------------------------------------------------
sum(int a, int b, int c)
----------------------------------------------------
• Adds three integers
• Example: 5 + 7 + 8 = 20

----------------------------------------------------
sum(String x, String y)
----------------------------------------------------
• Concatenates two strings
• Example: "Indian" + "Programmer"

----------------------------------------------------
5. IMPORTANT NUANCE (VERY IMPORTANT)
----------------------------------------------------

RETURN TYPE:
----------------------------------------------------
• Method overloading is NOT determined
  by return type alone
• Changing ONLY the return type causes
  a compiler error

Example (INVALID):
----------------------------------------------------
int sum(int a, int b)
double sum(int a, int b)   ❌ NOT allowed

----------------------------------------------------
FINAL SUMMARY
----------------------------------------------------
✔ Same method name
✔ Different parameter list
✔ Compile-time polymorphism
✔ Improves code readability

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Method overloading is Compile-Time Polymorphism
✔ Decision is made by compiler
✔ Parameter list = number + type + order
✔ Access modifier does NOT affect overloading
✔ Widely used in Java libraries (println, Math)

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: What is method overloading?
A: Same method name with different parameter lists.

Q: Can return type alone overload a method?
A: No.

Q: Is method overloading compile-time or runtime?
A: Compile-time.

----------------------------------------------------
*/

/* ==================================================
   CLASS DEMONSTRATING METHOD OVERLOADING
================================================== */
class Calculator {

    // Method 1: Two integers
    int sum(int a, int b) {
        return a + b;
    }

    // Method 2: Three integers
    int sum(int a, int b, int c) {
        return a + b + c;
    }

    // Method 3: Two strings
    String sum(String x, String y) {
        return x + y;
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture14_Method_Overloading_Java {

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        // Calling overloaded methods
        System.out.println("Sum of 5 and 7: " + calc.sum(5, 7));
        System.out.println("Sum of 5, 7 and 8: " + calc.sum(5, 7, 8));
        System.out.println("String Sum: " + calc.sum("Indian", "Programmer"));
    }
}
