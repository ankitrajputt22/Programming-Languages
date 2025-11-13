/* 
L21...... Classes, Public and Private access modifiers in C++ | C++ Tutorials for Beginners #21 @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
*/

#include <iostream>
#include <bits/stdc++.h>
using namespace std;

#define newline1 cout << "\n";
#define newline2 cout << "\n\n";
#define newline3 cout << "\n\n\n";

class Employee {
    private:
        int a, b, c;
    public:
        int d, e;
        void setData(int a1, int b1, int c1);    //Declaration of function
        void getData() {
            cout<<"The value of a is "<< a <<endl;
            cout<<"The value of b is "<< b <<endl;
            cout<<"The value of c is "<< c <<endl;
            cout<<"The value of d is "<< d <<endl;
            cout<<"The value of e is "<< e <<endl;
        }
};

void Employee :: setData(int a1, int b1, int c1) {     //:: is scope resolution operator
    a = a1;  
    b = b1;
    c = c1;
}

int main() {
    newline1;
    Employee harry;
    // harry.a = 134;     //This will throw error as a is private
    harry.d = 34;
    harry.e = 89;

    harry.setData(1,5,4);
    harry.getData();

    newline2;

    return 0;
}