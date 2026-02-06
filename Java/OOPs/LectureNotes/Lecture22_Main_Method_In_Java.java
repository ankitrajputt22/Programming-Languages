/*
====================================================
LECTURE 22: JAVA main METHOD EXPLAINED
====================================================

The Java main method is the ENTRY POINT of any
Java application.

----------------------------------------------------
STANDARD SYNTAX
----------------------------------------------------

public static void main(String[] args)

----------------------------------------------------
BREAKDOWN OF EACH KEYWORD
----------------------------------------------------

----------------------------------------------------
1. public (ACCESS MODIFIER)
----------------------------------------------------

MEANING:
----------------------------------------------------
• public means accessible from everywhere

WHY IT IS NEEDED:
----------------------------------------------------
• The JVM (Java Virtual Machine) needs to find
  and execute the main method to start the program
• JVM may reside in a different directory/package
• If main() is not public, JVM cannot access it

----------------------------------------------------
IMPORTANT EXAMPLE:
----------------------------------------------------
The JVM always searches for:
public static void main(String[] args)

----------------------------------------------------
2. static (NON-ACCESS MODIFIER)
----------------------------------------------------

MEANING:
----------------------------------------------------
• static methods belong to the CLASS
• They do NOT belong to any object

WHY IT IS NEEDED:
----------------------------------------------------
• Normally, methods are called using objects
• But JVM cannot create an object before main()
• static allows JVM to call main() directly
  without creating any object

----------------------------------------------------
KEY IDEA:
----------------------------------------------------
No object → Still main() runs → Because static

----------------------------------------------------
3. void (RETURN TYPE)
----------------------------------------------------

MEANING:
----------------------------------------------------
• void means the method returns NOTHING

WHY IT IS USED:
----------------------------------------------------
• Java does not expect the main method to return
  any value to the JVM
• Unlike C/C++ (int main()), Java main ends
  execution without returning data

----------------------------------------------------
4. main (METHOD NAME)
----------------------------------------------------

MEANING:
----------------------------------------------------
• main is a FIXED name
• JVM looks specifically for this name
• It is the STARTING POINT of execution

----------------------------------------------------
IMPORTANT NOTE:
----------------------------------------------------
If method name is changed:
----------------------------------------------------
• Program compiles
• Program does NOT run

----------------------------------------------------
5. String[] args (PARAMETERS)
----------------------------------------------------

STRUCTURE:
----------------------------------------------------
• args is an ARRAY of String objects

WHY STRING?
----------------------------------------------------
• Command-line inputs are text-based
• Strings can be easily converted to:
  - int
  - float
  - double

WHY ARRAY?
----------------------------------------------------
• Allows MULTIPLE command-line inputs
• Each value is stored at an index

----------------------------------------------------
COMMAND LINE ARGUMENT EXAMPLE:
----------------------------------------------------
java Demo 10 Rahul 99.5

Stored as:
----------------------------------------------------
args[0] → "10"
args[1] → "Rahul"
args[2] → "99.5"

----------------------------------------------------
SUMMARY TABLE
----------------------------------------------------

Keyword         Category              Purpose
----------------------------------------------------
public          Access Modifier       Visible to JVM everywhere
static          Non-Access Modifier   No object required
void            Return Type           Returns nothing
main            Method Name           Entry point
String[] args   Parameters            Command-line input

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ main method can be overloaded but JVM calls
  only the standard signature
✔ args name can be changed, type cannot
✔ String[] args == String args[]
✔ Order of public static does not matter
✔ static public also works

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: Why is main method static?
A: JVM cannot create object before calling main.

Q: Can main method return a value?
A: No, return type must be void.

Q: Can we change args name?
A: Yes, but type must remain String[].

----------------------------------------------------
*/

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture22_Main_Method_In_Java {

    public static void main(String[] args) {

        System.out.println("Program Started");

        System.out.println("Number of Command Line Arguments: " + args.length);

        for (int i = 0; i < args.length; i++) {
            System.out.println("args[" + i + "] = " + args[i]);
        }

        System.out.println("Program Ended");
    }
}
