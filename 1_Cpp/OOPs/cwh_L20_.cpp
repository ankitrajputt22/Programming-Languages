// L23.... C++ Objects Memory Allocation & using Arrays in Classes | C++ Tutorials for Beginners #23..........................@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@


// #include <iostream>
// using namespace std;

// class Shop {
//     int itemId[100];
//     int itemPrice[100];
//     int counter;

//     public:
//         void initCounter(void) { 
//             counter = 1; 
//         }
//         void setPrice(void);
//         void displayPrice(void);
// };

// void Shop :: setPrice(void) {
//     cout << "Enter Id of your item no " << counter << endl;
//     cin >> itemId[counter];
//     cout << "Enter Price of your item" << endl;
//     cin >> itemPrice[counter];
//     counter++;
// }

// void Shop :: displayPrice(void) {
//     for (int i = 1; i < counter; i++) {
//         cout << "The Price of item with Id " << itemId[i] << " is " << itemPrice[i] << endl;
//     }
// }

// int main() {
//     Shop dukaan;
//     dukaan.initCounter();
//     dukaan.setPrice();
//     dukaan.setPrice();
//     dukaan.setPrice();
//     dukaan.displayPrice();

//     return 0;
// }




// L24....Static Data Members & Methods in C++ OOPS | C++ Tutorials for Beginners #24..................................
//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// #include <iostream>
// using namespace std;

// class Employee {
//     int id;
//     static int count;

//     public:
//         void setData(void) {
//             cout << "Enter the id" << endl;
//             cin >> id;
//             count++;
//         }
//         void getData(void) {
//             cout << "The id of this employee is " << id << " and this is employee number " << count << endl;
//         }

//         static void getCount(void) {
//             // cout << id;     // throws an error because Static methods can only access static data members and static methods.
//             cout << "The value of count is "<< count << endl;
//         }
// };

// // Count is the static data member of class Employee
// int Employee :: count = 1000;  // Default value is 0

// int main() {
//     Employee harry, rohan, lovish;
//     // harry.id = 1;
//     // harry.count = 1;     // cannot do this as id and count are private

//     harry.setData();
//     harry.getData();
//     Employee :: getCount();

//     rohan.setData();
//     rohan.getData();
//     Employee :: getCount();

//     lovish.setData();
//     lovish.getData();
//     Employee :: getCount();

//     return 0;
// }
