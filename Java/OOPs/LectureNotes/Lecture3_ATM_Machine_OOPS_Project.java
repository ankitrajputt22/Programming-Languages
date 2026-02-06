import java.util.Scanner;

/*
====================================================
LECTURE NAME: ATM MACHINE PROJECT USING OOPs (JAVA)
====================================================

----------------------------------------------------
PROJECT OVERVIEW
----------------------------------------------------
This project demonstrates Object-Oriented Programming
(OOPs) concepts in Java through a real-world example:
an ATM (Automated Teller Machine) simulator.

The project focuses on:
✔ Classes and Objects
✔ Attributes (State)
✔ Methods (Behavior)
✔ Encapsulation
✔ User interaction using Scanner

----------------------------------------------------
PROJECT STRUCTURE
----------------------------------------------------

The project is centered around an ATM class that
encapsulates both:

STATE (Attributes):
----------------------------------------------------
• float balance → stores account balance
• int pin       → stores security PIN

BEHAVIOR (Methods):
----------------------------------------------------
• checkPin()       → authenticates user
• menu()           → displays options and routes user choice
• checkBalance()   → shows current balance
• withdrawMoney()  → withdraws amount with validation
• depositMoney()   → deposits money into account

----------------------------------------------------
EXECUTION LOGIC
----------------------------------------------------

ENTRY POINT:
----------------------------------------------------
• Program starts by calling checkPin()

VALIDATION:
----------------------------------------------------
• User enters PIN
• If PIN matches predefined PIN (example: 5674),
  access is granted to menu()
• Otherwise, access is denied

RECURSIVE FLOW:
----------------------------------------------------
• After completing an action (withdraw/deposit/etc.),
  the menu() method is called again
• This allows multiple transactions in one session

ERROR HANDLING:
----------------------------------------------------
• withdrawMoney() prevents overdraft
• If withdrawal amount > balance, transaction is rejected

----------------------------------------------------
IMPLEMENTATION DETAILS
----------------------------------------------------

USER INPUT:
----------------------------------------------------
• Scanner class is used for:
  - PIN input
  - Menu choice
  - Deposit amount
  - Withdrawal amount

OBJECT INSTANTIATION:
----------------------------------------------------
• In main():
  ATM obj = new ATM();
  obj.checkPin();

----------------------------------------------------
PROJECT SUMMARY
----------------------------------------------------
• Demonstrates how classes act as blueprints
• Shows how methods manipulate object state
• Mimics real-world ATM behavior
• Excellent beginner-friendly OOP project

====================================================
END OF LECTURE NOTES
====================================================
*/

/*
----------------------------------------------------
ADDITIONAL IMPORTANT NOTES
----------------------------------------------------

✔ Attributes store the CURRENT STATE of the ATM
✔ Methods define WHAT the ATM can do
✔ Menu-driven programs often use loops or recursion
✔ Scanner enables real-time user interaction
✔ Encapsulation keeps logic inside the ATM class

----------------------------------------------------
INTERVIEW TIP
----------------------------------------------------
If asked:
"Why use OOP for this project?"

Answer:
"OOP allows us to bundle ATM data (balance, pin)
and actions (withdraw, deposit, check balance)
into a single class, making the system modular,
secure, and easy to maintain."
----------------------------------------------------
*/

/* ==================================================
   ATM CLASS (BLUEPRINT)
================================================== */
class ATM {

    float balance = 10000;   // initial balance
    int pin = 5674;          // predefined PIN

    Scanner sc = new Scanner(System.in);

    // Method to check PIN
    void checkPin() {
        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin == pin) {
            System.out.println("PIN verified successfully.");
            menu();
        } else {
            System.out.println("Invalid PIN. Access denied.");
        }
    }

    // Menu method
    void menu() {
        System.out.println("\n---- ATM MENU ----");
        System.out.println("1. Check Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. Exit");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                checkBalance();
                break;

            case 2:
                withdrawMoney();
                break;

            case 3:
                depositMoney();
                break;

            case 4:
                System.out.println("Thank you for using the ATM.");
                return;

            default:
                System.out.println("Invalid choice. Try again.");
        }

        // Recursive call to allow multiple transactions
        menu();
    }

    // Method to check balance
    void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    // Method to withdraw money
    void withdrawMoney() {
        System.out.print("Enter amount to withdraw: ");
        float amount = sc.nextFloat();

        if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
        }
    }

    // Method to deposit money
    void depositMoney() {
        System.out.print("Enter amount to deposit: ");
        float amount = sc.nextFloat();

        balance += amount;
        System.out.println("₹" + amount + " deposited successfully.");
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture3_ATM_Machine_OOPS_Project {

    public static void main(String[] args) {

        // Creating ATM object
        ATM obj = new ATM();

        // Starting the ATM application
        obj.checkPin();
    }
}
