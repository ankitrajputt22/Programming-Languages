package Projects;
/* Atm machine created by me_______________________________________________________________________

import java.util.Scanner;

class Atm {
    private Scanner sc = new Scanner(System.in);
    private float balance;
    private final int PIN = 5674;

    public Atm() {
        System.out.println("Welcome to ATM Machine");
        checkPin();   // constructor calling method
    }

    public void checkPin() {
        System.out.println("Enter your PIN number: ");
        
        int enteredPin = sc.nextInt();

        if (enteredPin == PIN) {
            menu();
        }
        else {
            System.out.println("Enter the valid PIN");
        }
    }

    public void menu() {
        System.err.println("Enter your Choic: ");
        System.out.println("1. Check Account Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. Exit");

       
        int opt = sc.nextInt();

        if (opt == 1) {
            checkBalance();
        }
        else if (opt == 2) {
            withdrawMoney();
        }
        else if (opt == 3) {
            depositMoney();
        }
        else if (opt == 4) {
            return;
        }
        else {
            System.out.println("Enter a valid Choice");
            menu();
        }
    }

    public void checkBalance() {
        System.out.println("Balance: " + balance);
        menu();
    }

    public void withdrawMoney() {
        System.out.println("Enter amount to withdraw");

        float amount = sc.nextFloat();
        if (amount > balance) {
            System.out.println("Insufficient Balance");
        }
        else {
            balance = balance - amount;
            System.out.println("Money Withdrawl Successfully");
        }
        menu();
    }

    public void depositMoney() {
        System.out.println("Enter the amount to be deposited");
        Scanner sc = new Scanner(System.in);

        float amount = sc.nextFloat();
        balance = balance + amount;

        System.out.println("Money Deposited Successfully");

        menu();
    }
    
}


public class AtmMachine {
    public static void main(String[] args) {
        Atm obj = new Atm();
       
    }
}

*/


// Atm machine impovements by chatgpt ____________________________________________________________
import java.util.Scanner;

class Atm {

    private double balance;
    private final int PIN = 5674;
    private Scanner sc = new Scanner(System.in);

    // 🔹 Constructor
    public Atm() {
        System.out.println("Welcome to ATM Machine");
        checkPin();   // constructor calling method
    }

    // 🔹 PIN verification
    private void checkPin() {
        int attempts = 3;

        while (attempts > 0) {
            System.out.print("Enter your PIN: ");
            int enteredPin = sc.nextInt();

            if (enteredPin == PIN) {
                menu();
                return;
            } else {
                attempts--;
                System.out.println("Wrong PIN. Attempts left: " + attempts);
            }
        }
        System.out.println("Card Blocked!");
    }

    // 🔹 Menu
    private void menu() {
        while (true) {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Deposit Money");
            System.out.println("4. Exit");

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
                    System.out.println("Please collect your card. Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    private void withdrawMoney() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else if (amount > balance) {
            System.out.println("Insufficient Balance");
        } else {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        }
    }

    private void depositMoney() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else {
            balance += amount;
            System.out.println("Deposit Successful");
        }
    }
}

public class AtmMachine {
    public static void main(String[] args) {
        new Atm(); // constructor triggers everything
    }
}
