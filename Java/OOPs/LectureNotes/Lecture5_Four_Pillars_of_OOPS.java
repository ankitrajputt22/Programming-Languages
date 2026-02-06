/*
====================================================
LECTURE 5: THE 4 PILLARS OF OBJECT ORIENTED
PROGRAMMING (OOPs)
====================================================

----------------------------------------------------
INTRODUCTION
----------------------------------------------------
Object-Oriented Programming (OOPs) is based on
four fundamental principles called the
"4 Pillars of OOPs".

These pillars help in building:
✔ Secure software
✔ Reusable code
✔ Flexible and maintainable systems

The 4 Pillars are:
1) Abstraction
2) Inheritance
3) Encapsulation
4) Polymorphism

----------------------------------------------------
1. ABSTRACTION
----------------------------------------------------

Definition:
----------------------------------------------------
Abstraction is the process of showing ONLY the
essential details to the user and hiding the
unnecessary implementation details.

----------------------------------------------------
REAL-LIFE EXAMPLE
----------------------------------------------------
Driving a car:
• You use steering, pedals, and gears
• You do NOT need to know how pistons or
  engine internals work

----------------------------------------------------
IMPLEMENTATION IN JAVA
----------------------------------------------------
Abstraction is achieved using:
• Abstract Classes
• Interfaces

----------------------------------------------------
2. INHERITANCE
----------------------------------------------------

Definition:
----------------------------------------------------
Inheritance is a mechanism where one class
(Subclass / Child) acquires the properties
and methods of another class
(Superclass / Parent).

Relationship:
----------------------------------------------------
• "IS-A" relationship

Example:
----------------------------------------------------
Car IS-A Vehicle

----------------------------------------------------
ADVANTAGES
----------------------------------------------------
✔ Code reusability
✔ Reduced duplication
✔ Easier maintenance

----------------------------------------------------
3. ENCAPSULATION
----------------------------------------------------

Definition:
----------------------------------------------------
Encapsulation is the technique of binding:
• Data (variables)
• Methods (functions)
into a single unit called a CLASS.

It also restricts direct access to data to
protect it from misuse.

----------------------------------------------------
REAL-LIFE EXAMPLE
----------------------------------------------------
Medical Capsule:
• Different medicines inside
• Covered by a protective shell

----------------------------------------------------
IMPLEMENTATION IN JAVA
----------------------------------------------------
• Access Modifiers:
  - private
  - public
  - protected
  - default
• Getter and Setter methods

----------------------------------------------------
4. POLYMORPHISM
----------------------------------------------------

Definition:
----------------------------------------------------
Polymorphism means "many forms".

It allows:
• Same method name
• Different behavior

----------------------------------------------------
EXAMPLE
----------------------------------------------------
eat() behaves differently for:
• Human
• Animal

----------------------------------------------------
TYPES OF POLYMORPHISM
----------------------------------------------------

1️⃣ Method Overloading (Compile-Time / Static)
------------------------------------------------
• Same method name
• Different parameters

2️⃣ Method Overriding (Run-Time / Dynamic)
------------------------------------------------
• Subclass provides its own implementation
• Method already exists in superclass

----------------------------------------------------
FINAL NOTE
----------------------------------------------------
Using the 4 pillars of OOPs helps in building:
✔ Secure
✔ Efficient
✔ Flexible
✔ Scalable software systems

====================================================
END OF LECTURE NOTES
====================================================
*/

/* ==================================================
   1️⃣ ABSTRACTION (INTERFACE EXAMPLE)
================================================== */
interface Vehicle {
    void start();
}

/* ==================================================
   2️⃣ INHERITANCE + POLYMORPHISM (OVERRIDING)
================================================== */
class Car implements Vehicle {

    @Override
    public void start() {
        System.out.println("Car starts with a key.");
    }
}

/* ==================================================
   3️⃣ ENCAPSULATION
================================================== */
class BankAccount {

    // private data (encapsulation)
    private double balance;

    // setter
    public void setBalance(double balance) {
        this.balance = balance;
    }

    // getter
    public double getBalance() {
        return balance;
    }
}

/* ==================================================
   4️⃣ POLYMORPHISM (METHOD OVERLOADING)
================================================== */
class MathOperation {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture5_Four_Pillars_of_OOPS {

    public static void main(String[] args) {

        // Abstraction + Polymorphism
        Vehicle v = new Car();
        v.start();

        // Encapsulation
        BankAccount account = new BankAccount();
        account.setBalance(5000);
        System.out.println("Account Balance: " + account.getBalance());

        // Polymorphism (Overloading)
        MathOperation op = new MathOperation();
        System.out.println("Addition (2 args): " + op.add(10, 20));
        System.out.println("Addition (3 args): " + op.add(10, 20, 30));
    }
}
