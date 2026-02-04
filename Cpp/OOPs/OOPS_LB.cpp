#include <iostream>
#include <bits/stdc++.h>
using namespace std;

#define newline1 cout << "\n";
#define newline2 cout << "\n\n";
#define newline3 cout << "\n\n\n";


class emptySize {

};

class Hero {
private:
    int health;

public:
    // Properties
    char level;

    // getters and setters
    void setHealth(int h, string name) {
        if (name == "Ankit") {
            health = h;    // only Ankit can setHealth of the hero
        }
        
    }
    void setLevel(char ch) {
        level = ch;
    }

    int getHealth() {
        return health;
    }
    char getLevel() {
        return level;
    }

    void print() {
        cout << "level of hero is : " << this->level << endl;
        cout << "health of hero is: " << this->health << endl;
    }


    Hero() {
        cout << "Default Constructor Called" << endl;
    }

    Hero(int h) { 
        cout << "Parameterised constructor called" << endl;
        cout << "this -> " << this << endl;
        this->health = h;
        health = h;
    }

    // Default constructor got deleted in case you make a custom constructor 
    Hero(int h, char l) { 
        cout << "Parameterised constructor with 2 parameters called" << endl;
        cout << "this -> " << this << endl;
        this->health = h;
        level = l;
    }


    Hero(Hero &temp) { // Default copy constructor will get deleted in case you create a custom one
        cout << "Copy Constructor Called: " << endl;
        this->health = temp.health;
        this->level = temp.level;
    }
};

int main() {
    newline1;
    emptySize s1;
    cout << "Size of empty class: " << sizeof(s1) << endl;
    newline2;



    Hero h1; // static allocation
    cout << "Size of Hero h1: " << sizeof(h1) << endl;
    // cout << "Health of Hero h1: " << h1.health << endl;           // 'health' is a private member of 'Hero'
    cout << "The level of the hero when it has not been set yet : " << h1.level << endl;  

    cout << "h1 health can be accessed by getHealth function: " << h1.getHealth() << endl;
    h1.setHealth(4, "Ankit");
    cout << "h1 health after setting health: " << h1.getHealth() << endl;
    newline2;



    Hero a; // static allocation
    a.setHealth(56, "Ankit");
    a.setLevel('a');

    cout << "a's Heath is: " << a.getHealth() << endl;
    cout << "a's level is: " << a.level << endl;
    newline2;



    Hero *b = new Hero; // Dynamic Allocation
    b->setHealth(67, "Ankit");
    b->setLevel('b');
    cout << "b's Heath is: " << (*b).getHealth() << endl;
    cout << "b's level is: " << (*b).level << endl;
    cout << "b's Heath is: " << b->getHealth() << endl;
    cout << "b's level is: " << b->level << endl;

    newline2;


    Hero h2(23);
    cout << "Address of h2: " << &h2 << endl;
    cout << "h2 health is: " << h2.getHealth() << endl;
    newline2;

    Hero* h3 = new Hero(344);
    cout << "address of h3 hero: " << h3 << endl;
    newline2;


    Hero h4(89, 'p');
    cout << "h4 health: " << h4.getHealth() << endl;
    cout << "h4 level: " << h4.getLevel() << endl;
    newline2;


    Hero S(384, 'S');
    S.print();
    newline2;


    Hero R(S); // Default copy constructor
    R.print();
    newline2;


    Hero P(S);
    //Deep and Shallow Copy
    
    
    

    










    return 0;
}