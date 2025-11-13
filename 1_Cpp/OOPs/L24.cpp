/*
L23.... C++ Objects Memory Allocation & using Arrays in Classes | C++ Tutorials for Beginners #23..........................@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
*/


#include <iostream>
#include <bits/stdc++.h>
using namespace std;

#define newline1 cout << "\n";
#define newline2 cout << "\n\n";
#define newline3 cout << "\n\n\n";

class Shop {
    int itemId[100];    //by default everything is private
    int itemPrice[100];
    int counter;

    public:
        void initCounter(void) { 
            counter = 0; 
        }

        void setPrice(void);
        void displayPrice(void);
};

void Shop :: setPrice(void) {
    cout << "Enter Id of your item no " << counter + 1 << endl;
    cin >> itemId[counter];
    cout << "Enter Price of your item" << endl;
    cin >> itemPrice[counter];

    counter++;
}

void Shop :: displayPrice(void) {
    for (int i = 0; i < counter; i++) {
        cout << "The Price of item with Id " << itemId[i] << " is " << itemPrice[i] << endl;
    }
}

int main() {
    newline1;

    Shop dukaan;
    dukaan.initCounter();  // this function is initializing counter = 0 else not done will result in garbage value of counter and will result in zsh: segmentation fault as counter is index of the array

    int n;
    cout << "Enter the no the items you want to record: " << endl;
    cin >> n;
    newline1;

    for (int i = 1; i <= n; i++) {
        dukaan.setPrice();
        newline1;
    }

    dukaan.displayPrice();
    newline2;

    return 0;
}


