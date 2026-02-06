/*
====================================================
LECTURE 19: ACCESS MODIFIERS IN JAVA
(OBJECT ORIENTED PROGRAMMING)
====================================================

----------------------------------------------------
1. WHAT ARE ACCESS MODIFIERS?
----------------------------------------------------

Definition:
----------------------------------------------------
Access Modifiers control the VISIBILITY and
ACCESSIBILITY of:
• Classes
• Variables
• Methods
• Constructors

----------------------------------------------------
PURPOSE
----------------------------------------------------
• Restrict unauthorized access
• Protect sensitive data
• Support Encapsulation
• Improve code security & maintainability

----------------------------------------------------
2. FOUR TYPES OF ACCESS MODIFIERS
----------------------------------------------------

----------------------------------------------------
A. PUBLIC
----------------------------------------------------

VISIBILITY:
----------------------------------------------------
• Accessible EVERYWHERE

Accessible From:
----------------------------------------------------
✔ Same class
✔ Same package
✔ Subclasses
✔ Different packages

IMPORTANT EXAMPLE:
----------------------------------------------------
• main() method is always public
• JVM must access it from anywhere to run the program

----------------------------------------------------

----------------------------------------------------
B. PRIVATE
----------------------------------------------------

VISIBILITY:
----------------------------------------------------
• Accessible ONLY within the SAME CLASS

Accessible From:
----------------------------------------------------
✔ Same class
❌ Same package
❌ Subclasses
❌ Different packages

IMPORTANT NOTE:
----------------------------------------------------
• Private members cannot be accessed using objects
  outside the class
• Compiler throws error: "has private access"

----------------------------------------------------

----------------------------------------------------
C. DEFAULT (NO KEYWORD)
----------------------------------------------------

VISIBILITY:
----------------------------------------------------
• Accessible ONLY within the SAME PACKAGE

Accessible From:
----------------------------------------------------
✔ Same class
✔ Same package
❌ Subclasses in different packages
❌ Different package (non-subclass)

IMPORTANT NOTE:
----------------------------------------------------
• If no access modifier is specified,
  Java automatically applies DEFAULT access

----------------------------------------------------

----------------------------------------------------
D. PROTECTED
----------------------------------------------------

VISIBILITY:
----------------------------------------------------
• Same package
• Subclasses in different packages

Accessible From:
----------------------------------------------------
✔ Same class
✔ Same package
✔ Subclass (different package)
❌ Different package (non-subclass)

IMPORTANT DIFFERENCE:
----------------------------------------------------
• Protected is MORE accessible than default
• Used mainly with inheritance

----------------------------------------------------
3. ACCESS COMPARISON SUMMARY
----------------------------------------------------

Modifier     Same Class   Same Package(Sub or non-subclass)   Subclass (Diff Pkg)   Diff Pkg (Non-Subclass)
------------------------------------------------------------------------------------
public          Yes           Yes                                   Yes                    Yes
protected       Yes           Yes                                   Yes                    No
default         Yes           Yes                                    No                     No
private         Yes           No                                     No                     No

----------------------------------------------------
4. KEY TAKEAWAYS
----------------------------------------------------

SECURITY:
----------------------------------------------------
• Use private for sensitive data
• Access using getters & setters

INHERITANCE:
----------------------------------------------------
• Use protected for members required by subclasses

BROAD ACCESS:
----------------------------------------------------
• Use public for methods meant to be used everywhere

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Access modifiers support Encapsulation
✔ Variables should generally be private
✔ Methods can control access to private data
✔ Correct modifier choice improves software design

----------------------------------------------------
INTERVIEW QUESTIONS
----------------------------------------------------

Q: Which access modifier is most restrictive?
A: private

Q: Which access modifier gives maximum visibility?
A: public

Q: Difference between default and protected?
A:
• default → same package only
• protected → same package + subclass (diff package)

----------------------------------------------------
*/

/* ==================================================
   CLASS DEMONSTRATING ACCESS MODIFIERS
================================================== */
class Demo {

    public int publicVar = 10;
    private int privateVar = 20;
    int defaultVar = 30;          // default access
    protected int protectedVar = 40;

    // Public method
    public void showPublic() {
        System.out.println("Public Variable: " + publicVar);
    }

    // Private method
    private void showPrivate() {
        System.out.println("Private Variable: " + privateVar);
    }

    // Default method
    void showDefault() {
        System.out.println("Default Variable: " + defaultVar);
    }

    // Protected method
    protected void showProtected() {
        System.out.println("Protected Variable: " + protectedVar);
    }

    // Accessing private member within same class
    void accessPrivateInsideClass() {
        showPrivate();
    }
}

/* ==================================================
   CHILD CLASS (INHERITANCE DEMO)
================================================== */
class ChildDemo extends Demo {

    void accessProtected() {
        System.out.println("Accessing Protected Var: " + protectedVar);
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture19_Access_Modifiers_In_Java {

    public static void main(String[] args) {

        Demo obj = new Demo();

        // Public access
        obj.showPublic();

        // Default access (same package)
        obj.showDefault();

        // Protected access (same package)
        obj.showProtected();

        // ❌ Private access not allowed
        // obj.showPrivate();   // Compilation Error

        // Access private using public method
        obj.accessPrivateInsideClass();

        System.out.println();

        // Inheritance demo
        ChildDemo child = new ChildDemo();
        child.accessProtected();
    }
}
