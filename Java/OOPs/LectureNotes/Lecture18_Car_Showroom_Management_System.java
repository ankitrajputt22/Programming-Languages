import java.util.Scanner;
import java.util.UUID;

/*
====================================================
LECTURE 18: CAR SHOWROOM MANAGEMENT SYSTEM
(OBJECT ORIENTED PROGRAMMING PROJECT IN JAVA)
====================================================

----------------------------------------------------
1. PROJECT OVERVIEW & FEATURES
----------------------------------------------------

GOAL:
----------------------------------------------------
To build a console-based management system
to manage:
• Showrooms
• Employees
• Cars

----------------------------------------------------
KEY ENTITIES (CLASSES)
----------------------------------------------------

SHOWROOM:
----------------------------------------------------
• Name
• Address
• Manager Name
• Total Employees
• Cars in Stock

EMPLOYEES:
----------------------------------------------------
• Name
• Unique Employee ID (UUID)
• Age
• Department

CARS:
----------------------------------------------------
• Name
• Color
• Fuel Type
• Price
• Car Type (SUV / Sedan)
• Transmission (Manual / Automatic)

UTILITY (INTERFACE):
----------------------------------------------------
• setDetails()
• getDetails()

Ensures consistency across all classes.

----------------------------------------------------
FUNCTIONALITY
----------------------------------------------------
• Add new showroom / employee / car
• View existing records
• Menu-driven program

====================================================
2. CORE OOP IMPLEMENTATION
====================================================

INHERITANCE:
----------------------------------------------------
• Employees extends Showroom
• Cars extends Showroom

Allows child classes to access showroom data.

----------------------------------------------------
INTERFACES:
----------------------------------------------------
• Utility interface enforces method structure

----------------------------------------------------
CRUCIAL SYNTAX RULE:
----------------------------------------------------
When using both inheritance & interface:

class Child extends Parent implements Interface

----------------------------------------------------
POLYMORPHISM (METHOD OVERRIDING):
----------------------------------------------------
Each class provides its own implementation of:
• setDetails()
• getDetails()

====================================================
3. TECHNICAL HIGHLIGHTS
====================================================

OBJECT ARRAYS:
----------------------------------------------------
• Showroom[] showrooms
• Employees[] employees
• Cars[] cars

Allows managing multiple records using loops.

----------------------------------------------------
UUID GENERATION:
----------------------------------------------------
• java.util.UUID used for unique employee IDs

----------------------------------------------------
DYNAMIC COUNTERS:
----------------------------------------------------
• showroomCounter
• employeeCounter
• carCounter

Prevents ArrayIndexOutOfBoundsException.

----------------------------------------------------
MAIN LOOP:
----------------------------------------------------
• while loop + switch case
• Handles menu navigation

====================================================
4. CODE OPERATION FLOW
====================================================

START:
----------------------------------------------------
• Displays main menu

ADD DATA:
----------------------------------------------------
• Creates object at current counter index
• Calls setDetails()

VIEW DATA:
----------------------------------------------------
• Loops through array
• Calls overridden getDetails()

EXIT:
----------------------------------------------------
• Option 0 terminates program

====================================================
END OF LECTURE NOTES
====================================================
*/

/* ==================================================
   UTILITY INTERFACE
================================================== */
interface Utility {
    void setDetails();
    void getDetails();
}

/* ==================================================
   SHOWROOM CLASS
================================================== */
class Showroom implements Utility {

    String showroomName;
    String showroomAddress;
    String managerName;
    int totalEmployees;
    int carsInStock;

    public void setDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Showroom Name: ");
        showroomName = sc.nextLine();

        System.out.print("Enter Showroom Address: ");
        showroomAddress = sc.nextLine();

        System.out.print("Enter Manager Name: ");
        managerName = sc.nextLine();

        System.out.print("Enter Total Employees: ");
        totalEmployees = sc.nextInt();

        System.out.print("Enter Cars in Stock: ");
        carsInStock = sc.nextInt();
    }

    public void getDetails() {
        System.out.println("\n--- Showroom Details ---");
        System.out.println("Name: " + showroomName);
        System.out.println("Address: " + showroomAddress);
        System.out.println("Manager: " + managerName);
        System.out.println("Total Employees: " + totalEmployees);
        System.out.println("Cars in Stock: " + carsInStock);
    }
}

/* ==================================================
   EMPLOYEES CLASS
================================================== */
class Employees extends Showroom implements Utility {

    String empName;
    String empId;
    int empAge;
    String department;

    public void setDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        empName = sc.nextLine();

        empId = UUID.randomUUID().toString();

        System.out.print("Enter Employee Age: ");
        empAge = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        department = sc.nextLine();
    }

    public void getDetails() {
        System.out.println("\n--- Employee Details ---");
        System.out.println("Name: " + empName);
        System.out.println("Employee ID: " + empId);
        System.out.println("Age: " + empAge);
        System.out.println("Department: " + department);
    }
}

/* ==================================================
   CARS CLASS
================================================== */
class Cars extends Showroom implements Utility {

    String carName;
    String carColor;
    String fuelType;
    double price;
    String carType;
    String transmission;

    public void setDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Car Name: ");
        carName = sc.nextLine();

        System.out.print("Enter Car Color: ");
        carColor = sc.nextLine();

        System.out.print("Enter Fuel Type: ");
        fuelType = sc.nextLine();

        System.out.print("Enter Car Price: ");
        price = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Car Type (SUV/Sedan): ");
        carType = sc.nextLine();

        System.out.print("Enter Transmission (Manual/Automatic): ");
        transmission = sc.nextLine();
    }

    public void getDetails() {
        System.out.println("\n--- Car Details ---");
        System.out.println("Name: " + carName);
        System.out.println("Color: " + carColor);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Price: " + price);
        System.out.println("Type: " + carType);
        System.out.println("Transmission: " + transmission);
    }
}

/* ==================================================
   MAIN CLASS
================================================== */
public class Lecture18_Car_Showroom_Management_System {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Showroom[] showrooms = new Showroom[5];
        Employees[] employees = new Employees[5];
        Cars[] cars = new Cars[5];

        int showroomCounter = 0;
        int employeeCounter = 0;
        int carCounter = 0;

        while (true) {
            System.out.println("\n===== CAR SHOWROOM MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Showroom");
            System.out.println("2. Add Employee");
            System.out.println("3. Add Car");
            System.out.println("4. Get Showrooms");
            System.out.println("5. Get Employees");
            System.out.println("6. Get Cars");
            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    showrooms[showroomCounter] = new Showroom();
                    showrooms[showroomCounter].setDetails();
                    showroomCounter++;
                    break;

                case 2:
                    employees[employeeCounter] = new Employees();
                    employees[employeeCounter].setDetails();
                    employeeCounter++;
                    break;

                case 3:
                    cars[carCounter] = new Cars();
                    cars[carCounter].setDetails();
                    carCounter++;
                    break;

                case 4:
                    for (int i = 0; i < showroomCounter; i++)
                        showrooms[i].getDetails();
                    break;

                case 5:
                    for (int i = 0; i < employeeCounter; i++)
                        employees[i].getDetails();
                    break;

                case 6:
                    for (int i = 0; i < carCounter; i++)
                        cars[i].getDetails();
                    break;

                case 0:
                    System.out.println("Exiting Program...");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
