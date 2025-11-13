/* 
L22 ......OOPs Recap & Nesting of Member Functions in C++ | C++ Tutorials for Beginners #22 @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
*/


/*
OOPs - Classes and objects
C++ --> initially called --> C with classes by stroustroup
class --> extension of structures (in C)

structures had limitations ->
    - members are public
    - No methods
classes --> structures + more
classes --> can have methods and properties
classes --> can make few members as private & few as public
structures in C++ are typedefed


you can declare objects along with the class declarion like this : 
    class Employee {
        Class definition
    } harry, rohan, lovish; 
harry.salary = 8 makes no sense if salary is private
*/




#include <iostream>
#include <bits/stdc++.h>
using namespace std;

#define newline1 cout << "\n";
#define newline2 cout << "\n\n";
#define newline3 cout << "\n\n\n";

class binary {
    private:
        string s;
        void chk_bin(void);

    public:
        void read(void);
        void ones_compliment(void);
        void display(void);
};

void binary :: read(void) {
    cout << "Enter a binary number" << endl;
    cin >> s;
}

void binary :: chk_bin(void) {
    for (int i = 0; i < s.length(); i++) {
        if (s.at(i) != '0' && s.at(i) != '1') {
            cout << "Incorrect binary format" << endl << endl;
            exit(0);
        }
    }
}

void binary :: ones_compliment(void) {
    chk_bin();  //Nesting of member functions..............................

    for (int i = 0; i < s.length(); i++) {
        if (s.at(i) == '0') {
            s.at(i) = '1';
        }
        else {
            s.at(i) = '0';
        }
    }
}

void binary :: display(void) {
    chk_bin();   //Nesting of member functions..............................

    cout << "Binary number - " ;
    for (int i = 0; i < s.length(); i++) {
        cout << s.at(i);
    }
    cout << endl;
}

int main() {
    newline1;

    binary b;
    // b.s = "1010010";  //cannot use this as string s is private 
    b.read();
    // b.chk_bin();    //will give error because chk_bin() is private function
    newline1;

    b.display();
    newline1;

    b.ones_compliment();
    newline1;

    cout << "Binary no after ones compliment :- " << endl;
    b.display();
    newline2;

    return 0;
}
