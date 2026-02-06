/*
====================================================
LECTURE 15: METHOD OVERRIDING IN JAVA
(OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
1. METHOD OVERLOADING vs METHOD OVERRIDING
----------------------------------------------------

METHOD OVERLOADING:
----------------------------------------------------
• Focuses on PARAMETERS / ARGUMENTS
• Same method name
• Different number or type of parameters
• Happens within the same class or via inheritance
• Compile-Time Polymorphism

Example:
----------------------------------------------------
sum(int a, int b)
sum(int a, int b, int c)

----------------------------------------------------

METHOD OVERRIDING:
----------------------------------------------------
• Focuses on METHOD BODY (implementation)
• Child class provides its own logic
• Method name, parameters, and return type
  MUST be exactly the same
• Requires inheritance
• Runtime Polymorphism

----------------------------------------------------
2. CONCEPT OF METHOD OVERRIDING
----------------------------------------------------

Definition:
----------------------------------------------------
Method Overriding occurs when a subclass provides
a specific implementation of a method that is
already defined in its parent class.

----------------------------------------------------
REQUIREMENT
----------------------------------------------------
✔ Inheritance is mandatory
✔ Same method signature
✔ Different implementation (body)

----------------------------------------------------
REAL-WORLD EXAMPLE: BANKING SYSTEM
----------------------------------------------------

Parent Class:
----------------------------------------------------
Bank
• Method: getRateOfInterest()
• Default return value: 5%

----------------------------------------------------
Child Classes:
----------------------------------------------------
• SBI
• PNB
• HDFC

----------------------------------------------------
THE PROBLEM
----------------------------------------------------
If SBI does NOT override the method:
----------------------------------------------------
sbi.getRateOfInterest() → returns 5%
(which may be incorrect)

----------------------------------------------------
THE SOLUTION
----------------------------------------------------
Each bank overrides getRateOfInterest()
to return its own interest rate.

----------------------------------------------------
3. WHY USE METHOD OVERRIDING?
----------------------------------------------------

EFFICIENCY:
----------------------------------------------------
• No need to create separate method names
  like getRateSBI(), getRatePNB()

POLYMORPHISM:
----------------------------------------------------
• Backbone of Runtime Polymorphism
• Same method call behaves differently
  based on object type

CODE CLEANLINESS:
----------------------------------------------------
• Consistent method interface
• Different behaviors for different objects

----------------------------------------------------
4. BEST PRACTICES
----------------------------------------------------

@Override ANNOTATION:
----------------------------------------------------
• Not mandatory, but highly recommended
• Improves readability
• Helps compiler catch errors
• Ensures method is actually overridden

----------------------------------------------------
5. SUMMARY
----------------------------------------------------

✔ Method Overriding redefines parent behavior
✔ Requires inheritance
✔ Same method signature
✔ Enables runtime polymorphism
✔ Essential for real-world OOP design

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Overridden method is chosen at runtime
✔ Decision depends on OBJECT type, not reference type
✔ Access modifier cannot be more restrictive
✔ Static methods cannot be overridden
✔ Final methods cannot be overridden

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: What is method overriding?
A: Redefining a parent class method in a child class.

Q: Is method overriding compile-time or runtime?
A: Runtime.

Q: Why use @Override annotation?
A: To ensure correct overriding and avoid errors.

----------------------------------------------------
*/

/* ==================================================
   PARENT CLASS
================================================== */
class Bank {

    double getRateOfInterest() {
        return 5.0;
    }
}

/* ==================================================
   CHILD CLASS - SBI
================================================== */
class SBI extends Bank {

    @Override
    double getRateOfInterest() {
        return 6.5;
    }
}

/* ==================================================
   CHILD CLASS - PNB
================================================== */
class PNB extends Bank {

    @Override
    double getRateOfInterest() {
        return 6.0;
    }
}

/* ==================================================
   CHILD CLASS - HDFC
================================================== */
class HDFC extends Bank {

    @Override
    double getRateOfInterest() {
        return 7.0;
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture15_Method_Overriding_Java {

    public static void main(String[] args) {

        // Runtime Polymorphism
        Bank b1 = new SBI();
        Bank b2 = new PNB();
        Bank b3 = new HDFC();

        System.out.println("SBI Rate: " + b1.getRateOfInterest());
        System.out.println("PNB Rate: " + b2.getRateOfInterest());
        System.out.println("HDFC Rate: " + b3.getRateOfInterest());
    }
}
