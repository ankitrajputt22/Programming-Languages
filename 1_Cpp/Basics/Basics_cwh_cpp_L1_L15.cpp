/* 
L1--- Introduction to C++, Installing VS Code, g++ & more | C++ Tutorials for Beginners #1
*/

// #include<iostream>

// int main(){
//     std::cout<<"Hello World";
//     return 0;
// }












/* 
L2--- Basic Structure of a C++ Program | C++ Tutorials for Beginners #2
*/









/*
L3--- Variables & Comments in C++ in Hindi | C++ Tutorials for Beginners #3
*/

// #include<iostream>
// using namespace std;

// // This program was created by Code With Harry 
// /* 
// this
// is 
// a 
// multi
// line 
// comment 
// */
// int main(){
//     int sum = 6;
//     cout<< "Hello world"<< sum;
//     return 0;
// }











/* LECTURE4-- VARIABLE SCOPE & DATA TYPES IN C++____________________________________________________________
_________________________________________________________________________________________________________
*/


// # include<iostream>
// using namespace std;

// int glo = 6;
// void sum() {
//     int a; 
//     cout << glo << endl;
// }

// int main() {
//     int glo = 9;
//     glo = 78;
//     // int a = 14;
//     // int b = 15;
//     int a = 14, b = 15;
//     float pi = 3.14;
//     char c = 'd';
//     bool is_true = false;
//     sum();
//     cout << glo << endl << is_true << endl;
//     // cout << "This is tutorial 4. \nHere the value of a is " << a << ". \n The value of b is "<< b;
//     // cout << "\nThe value of pi is: " << pi;
//     // cout << "\nThe value of c is: " << c;
//     return 0;
// }









/*
L5--- C++ Basic Input/Output & More | C++ Tutorials for Beginners #5
*/

// # include<iostream>
// using namespace std;

// int main()
// {
//     int num1, num2;
//     cout<<"Enter the value of num1:\n";  /* '<<' is called Insertion operator */
//     cin>>num1;  /* '>>' is called Extraction operator */

//     cout<<"Enter the value of num2:\n"; /* '<<' is called Insertion operator */
//     cin>>num2; /* '>>' is called Extraction operator */

//     cout<<"The sum is "<< num1+num2 << endl;

//     return 0;
// }










/*
LECTURE6--C++ HEADER FILES & OPERATORS___________________________________________________________________
_________________________________________________________________________________________________________
There are two types of header files:
1. System header files: It comes with the compiler
#include<iostream>
2. User defined header files: It is written by the programmer
#include "this.h" //--> This will produce an error if this.h is no present in the current directory

*/

// #include<iostream>
// using namespace std;

// int main() {
//     int a=4, b=5;
//     cout<<"Operators in C++:"<<endl;
//     cout<<"Following are the types of Arithmetic operators in C++"<<endl;
//     // Arithmetic operators
//     cout<<"The value of a + b is "<<a+b<<endl;
//     cout<<"The value of a - b is "<<a-b<<endl;
//     cout<<"The value of a * b is "<<a*b<<endl;
//     cout<<"The value of a / b is "<<a/b<<endl;
//     cout<<"The value of a % b is "<<a%b<<endl;
//     cout<<"The value of a++ is "<<a++<<endl;
//     cout<<"The value of a-- is "<<a--<<endl;
//     cout<<"The value of ++a is "<<++a<<endl;
//     cout<<"The value of --a is "<<--a<<endl;
//     cout<<endl;

//     // Assignment Operators --> used to assign values to variables
//     // int a = 3, b = 9;
//     // char d = 'd';

//     // Comparison operators
//     cout<<"Following are the comparison operators in C++"<<endl;
//     cout<<"The value of a == b is "<<(a==b)<<endl;
//     cout<<"The value of a != b is "<<(a!=b)<<endl;
//     cout<<"The value of a >= b is "<<(a>=b)<<endl;
//     cout<<"The value of a <= b is "<<(a<=b)<<endl;
//     cout<<"The value of a > b is "<<(a>b)<<endl;
//     cout<<"The value of a < b is "<<(a<b)<<endl; 

//     // Logical operators
//     cout<<"Following are the logical operators in C++"<<endl;
//     cout<<"The value of this logical and operator ((a==b) && (a<b)) is:"<<((a==b) && (a<b))<<endl; 
//     cout<<"The value of this logical or operator ((a==b) || (a<b)) is:"<<((a==b) || (a<b))<<endl; 
//     cout<<"The value of this logical not operator (!(a==b)) is:"<<(!(a==b))<<endl; 

//     return 0;
// }









/*
LECTURE7--C++ REFERENCE VARIABLES & TYPECASTING____________________________________________________
___________________________________________________________________________________________________
*/

// #include<iostream> 
// using namespace std;
// #include <iomanip>  // Required for setprecision and fixed

// int c = 45;
// void solve();

// int main(){
    
//     //*************Build in Data types****************
//     int a, b, c;
//     cout<<"Enter the value of a:"<<endl;
//     cin>>a;
//     cout<<"Enter the value of b:"<<endl;
//     cin>>b;
//     c = a + b;
//     cout<<"The sum is "<<c<<endl;
//     cout<<"The global c is "<<::c << endl;          // :: is known as scope resolution operator

    
    
//     //************* Float, double and long double Literals****************
//     float d=34.4;                           // By default it is double without suffix
//     float e =34.4F;
//     long double f = 34.4L; 
//     cout<<"values of c, d and e are: "<<d <<", "<< e <<" and " << f <<endl;
//     cout<<endl <<endl;

//     // Proof by comparing size
//     cout<<"The size of 34.4 is (here it is double) "<<sizeof(34.4) <<endl;
//     cout<<"The size of 34.4f is (Float) "<<sizeof(34.4f) <<endl;
//     cout<<"The size of 34.4F is (Float) "<<sizeof(34.4F) <<endl;
//     cout<<"The size of 34.4l is (long double) "<<sizeof(34.4l) <<endl;
//     cout<<"The size of 34.4L is (long double) "<<sizeof(34.4L) <<endl;
      

//     // *************Reference Variables**************** 
//     // Rohan Das----> Monty -----> Rohu ------> Dangerous Coder
//     float x = 455;
//     float & y = x;
//     cout<<x<<endl;
//     cout<<y<<endl;



//     //*************Typecasting**************** 
//     int i = 45;   
//     float j = 45.46;
//     // i=56.44;       // i will be 56 as data type is int only
//     cout<<"The value of i is as (float)i "<<(float)i<<endl;
//     cout<<"The value of i is float(i) "<<float(i)<<endl;

//     cout<<"The value of j is (int)j "<<(int)j <<endl;
//     cout<<"The value of j is int(j) "<<int(j) <<endl;
//     int k = int(j);

//     cout<<"The expression is i + j "<< i+j <<endl;
//     cout<<"The expression is i + int(j) "<< i + int(j) <<endl;
//     cout<<"The expression is i + (int)j "<< i + (int)j <<endl;

//     solve();

//     return 0;
// }

// // IMPORTANT POINTS.............................................
// void solve() {
//     float j = 45.46;
//     cout << j << endl;  // Output: 45.46 (shows decimals because needed)

//     float k = 45.0;
//     cout << k << endl;  // Output: 45 (hides trailing decimals)

//     // To get 45.00 output, you need to format the output:

//     // Solution 1: Use std::fixed and std::setprecision
//     int i = 45;
//     cout << "The value of i as float: " << fixed << setprecision(2) << (float)i << endl;

//     // Solution 2: Use printf for C-style formatting
//     printf("The value of i as float: %.2f\n", (float)i);

//     // Solution 3: Manipulate cout flags
//     cout.precision(2);
//     cout << fixed << "The value of i as float: " << (float)i << endl;
// }










/*
LECTURE8--CONSTANTS, MANIPULATORS & OPERATOR PRECEDENCE_________________________________________
__________________________________________________________
*/


// #include<iostream>
// #include<iomanip>     // to use setw()
// using namespace std;

// int main(){
//     cout << endl;

//     int z = 34; 
//     cout << "The value of z was: " << z << endl;
//     z = 45; 
//     cout << "The value of z is: " << z << endl;

//     // Constants in C++______________________________________
//     const int y = 3;
//     cout<<"The value of y was: "<< y <<endl;
//     // y = 45;                // You will get an error because y is a constant..... error: assignment of read-only variable 'y'
//     cout<<"The value of y is: "<< y <<endl;
//     cout << endl;



//     // Manipulators in C++________________________________
//     int a =3, b=78, c=1233;
//     cout<<"The value of a without setw is: "<<a<<endl;
//     cout<<"The value of b without setw is: "<<b<<endl;
//     cout<<"The value of c without setw is: "<<c<<endl;
//     cout<<endl <<endl;

//     /*
//     "setw" is used to specify the width of the output.
//     In C++, setw (set width) is a manipulator from the <iomanip> header that controls the minimum number of characters used to display the next output value.

//     If the value is shorter than width, spaces are added (by default, to the left)
//     If the value is longer, it prints fully without truncation

//     */
//     cout<<"The value of a is: "<<setw(4)<<a<<endl;
//     cout<<"The value of b is: "<<setw(4)<<b<<endl;
//     cout<<"The value of c is: "<<setw(4)<<c<<endl;
//     cout << left  << setw(10) << 42 << endl;          // left aligned
//     cout << right << setw(10) << 42 << endl;          // right aligned
//     cout << setfill('-') << setw(10) << 42 << endl;    // filled with '-'
//     cout << endl << endl;


//     //Operator Precedence____________________________
//     int p = 3, q = 4;
//     int r = (p*5)+q;
//     int s = ((((p*5)+q)-45)+87);
//     cout<<r <<endl;
//     cout<<s <<endl;


//     return 0;
// }










// LECTURE9--C++ CONTROL STRUCTURES, IF ELSE AND SWITCH-CASE STATEMENT_________________________
// ________________________________________________________________________________________________

// #include<iostream>
// using namespace std;

// int main(){
//     int age;
//     cout<< "Tell me your age"<<endl;
//     cin>>age;

//     // // 1. Selection control structure: If else-if else ladder_________________________
//     // if((age<18) && (age>0)){
//     //     cout<<"You can not come to my party"<<endl;
//     // }
//     // else if(age==18){
//     //     cout<<"You are a kid and you will get a kid pass to the party"<<endl;
//     // }
//     // else if(age<1){
//     //     cout<<"You are not yet born"<<endl;
//     // }
//     // else{
//     //     cout<<"You can come to the party"<<endl;
//     // }


//     // // 2. Selection control structure: Switch Case statements___________
//     // switch (age)
//     // {
//     // case 18: 
//     //     cout<<"You are 18"<<endl;
//     //     break;
//     // case 22: 
//     //     cout<<"You are 22"<<endl;
//     //     break;
//     // case 2: 
//     //     cout<<"You are 2"<<endl;
//     //     break;

//     // default:
//     // cout<<"No special cases"<<endl;
//     //     break;
//     // }
//     // cout<<"Done with switch case";

//     // Example2: without using Break Statement____________
//     // switch (age)
//     // {
//     // case 18: 
//     //     cout<<"You are 18"<<endl;
//     // case 22: 
//     //     cout<<"You are 22"<<endl;
//     // case 2: 
//     //     cout<<"You are 2"<<endl;
//     //     break;
//     // case 4:
//     //     cout<<"You are 4" <<endl;
//     // case 6:
//     //     cout<<"You are 6" <<endl;

//     // default:
//     // cout<<"No special cases"<<endl;
//     //     break;
//     // }

//     // cout<<"Done with switch case";


//     return 0;
// }








// LECTURE12-- POINTERS IN C++____________________________________________________________________________________
// _______________________________________________________________________________________________________________

// #include<iostream>
// using namespace std;

// int main(){
//     // What is a pointer? ----> Data type which holds the address of other data types________________
//     int a=3;
//     int* b;
//     b = &a;

//     // & ---> (Address of) Operator
//     cout<<"The address of a is "<<&a<<endl;
//     cout<<"The address of a is "<<b<<endl;

//     // * ---> (value at) Dereference operator
//     cout<<"The value at address b is "<<*b<<endl;

//     // Pointer to pointer______________________
//     int** c = &b;
//     cout<<"The address of b is "<<&b<<endl;
//     cout<<"The address of b is "<<c<<endl; 
//     cout<<"The value at address c is "<<*c<<endl; 
//     cout<<"The value at address value_at(value_at(c)) is "<<**c<<endl; 

//     return 0;
// }






// LECTURE13-- ARRAYS & POINTERS ARITHMETIC IN C++ ______________________________________________________________
// ______________________________________________________________________________________________________________

// #include<iostream>
// using namespace std;

// int main(){
//     // Array Example__________________________________________
//     int marks[] = {23, 45, 56, 89};
//     int mathMarks[4];

//     mathMarks[0] = 2278;
//     mathMarks[1] = 738;
//     mathMarks[2] = 378;
//     mathMarks[3] = 578;

//     cout<<"These are math marks"<<endl;
//     cout<<mathMarks[0]<<endl;
//     cout<<mathMarks[1]<<endl;
//     cout<<mathMarks[2]<<endl;
//     cout<<mathMarks[3]<<endl;

//     // You can change the value of an array
//     marks[2] = 455;
//     cout<<"These are marks"<<endl;
//     // cout<<marks[0]<<endl;
//     // cout<<marks[1]<<endl;
//     // cout<<marks[2]<<endl;
//     // cout<<marks[3]<<endl;

//     for (int i = 0; i < 4; i++)
//     {
//         cout<<"The value of marks "<<i<<" is "<<marks[i]<<endl;
//     }


//     // Pointers and arrays_________________________________
//     int* b= &marks;                // We donot use this concept in case of Arrays Instead marks itself is address 
//     int* p = marks;
//     cout<<*(p++)<<endl;
//     cout<<*(++p)<<endl;
//     // Add new = Add current + (i * size of data type) 
//     // cout<<"The value of *p is "<<*p<<endl;
//     // cout<<"The value of *(p+1) is "<<*(p+1)<<endl;
//     // cout<<"The value of *(p+2) is "<<*(p+2)<<endl;
//     // cout<<"The value of *(p+3) is "<<*(p+3)<<endl; 
    
//     return 0;
// }






// LECTURE14-- Structures, Unions & Enums in C++________________________________________________________________
// _____________________________________________________________________________________________________________
// #include<iostream>
// using namespace std;

// struct scholar{
//     int nameId;
//     char favChar;
//     float fees;
// };

// // Aliter way to create user defined structures:__________
// typedef struct employee
// {
//     /* data */
//     int eId; //4
//     char favChar; //1
//     float salary; //4
// } we_can_name_structure_here_and_use_this_name_to_create_instances_directly;


// union money       // better memory management.Unions use shared memory so only 1 variable can be used at a time. Here max of (4,1,4)=4 will be used meanwhile in case of structure (4+1+4)=9 byte memory will be used 
// {
//     /* data */
//     int rice; //4
//     char car; //1
//     float pounds; //4
// };


// int main(){
//     // // Example1 How to create instances of struct:_____________
//     // struct employee harry;
//     // struct employee rohanDas;
//     // harry.eId = 1;
//     // harry.favChar = 'c';
//     // harry.salary = 120000000;
//     // cout<<"The eId is "<<harry.eId<<endl; 
//     // cout<<"The facChar is "<<harry.favChar<<endl; 
//     // cout<<"The salary is "<<harry.salary<<endl; 

//     // // Example2: 
//     // we_can_name_structure_here_and_use_this_name_to_create_instances_directly amit;
//     // amit.eId = 34;
//     // amit.favChar = 'c';
//     // amit.salary = 122222;
//     // cout<<"amit ki different values: "<<endl;
//     // cout<<amit.eId <<endl;
//     // cout<<amit.favChar <<endl;


    
//     // Creating instances of union__________
//     // union money m1;   
//     // m1.rice = 34;
//     // m1.car = 'c';
//     // cout<<"m1.rice will give garbage value because m1.rice is overwritten by m1.car: " <<m1.rice <<endl; 
//     // cout<<m1.car <<endl;


    
//     // Creating Enum_____________________________
//     // enum Meal{ breakfast, lunch, dinner};
//     // cout<<breakfast <<endl;  // 0
//     // cout<<lunch  <<endl;     // 1
//     // cout<<dinner  <<endl;    // 2
//     // // In C++, enums (enumerations) do not inherently have explicit indexes assigned to their constants. By default, the compiler assigns values starting from 0 in the order they are declared. However, you can control the values explicitly using the enumeration specifier.

//     // // Example2:
//     // enum Color{Red=10, Green, Yellow};
//     // cout<<Red <<endl;
//     // cout<<Green <<endl;


//     // // Example3:
//     // enum Color2{Gree=66, Blue=22 ,Black=44};
//     // cout<<Gree <<endl;
//     // cout<<Black<<endl;
//     // Color2 m1 = Blue;
//     // cout<<m1 <<endl;
//     // cout<<(m1==0) <<endl;
   
//     return 0;
// }



// We can only use 1 variable at a time otherwise the compiler will give us a garbage value in union
// #include <iostream> 
// using namespace std;

// union money
// {
//     /* data */
//     int rice; //4
//     char car; //1
//     float pounds; //4
// };

// int main() {
//     union money m1;
//     m1.rice = 34;
//     // m1.car = 'd';

//     cout<<m1.rice <<endl;
//     // cout<m1.car <<endl;
// }





// LECTURE15-- FUNCTIONS & FUNCTION PROTOTYPES IN C++________________________________________________________
// __________________________________________________________________________________________________________

// #include<iostream>
// using namespace std;

// // Function prototype_________________________________
// // SYNTAX: type function_name (arguments);
// // int sum(int a, int b);        //--> Acceptable
// // int sum(int a, b);            //--> Not Acceptable 
// int sum(int, int);               //--> Acceptable 
// // void g(void);                 //--> Acceptable 
// void greet();                        //--> Acceptable 

// int main(){
//     int num1, num2;
//     cout<<"Enter first number"<<endl;
//     cin>>num1;
//     cout<<"Enter second number"<<endl;
//     cin>>num2;
//     // num1 and num2 are actual parameters
//     cout<<"The sum is "<<sum(num1, num2) <<endl;
//     greet();
//     return 0;
// }

// int sum(int a, int b){
//     // Formal Parameters a and b will be taking values from actual parameters num1 and num2.
//     int c = a+b;
//     return c;
// }

// void greet(){
//     cout<<"Hello, Good Morning"  <<endl;;
// }









