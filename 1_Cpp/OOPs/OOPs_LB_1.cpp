#include <iostream>
#include <bits/stdc++.h>
using namespace std;

#define newline1 cout << "\n";
#define newline2 cout << "\n\n";
#define newline3 cout << "\n\n\n";

class Size {

};


class Hero {
private:
    int health;

public:
    // Properties
    char level;

    void setHealth(int h) {
        health = h;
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

};

int main() {
    newline1;

    Size s1;
    cout << "Size of empty class: " << sizeof(s1) << endl;
    newline2;

    Hero h1;
    cout << "Size of Hero: " << sizeof(h1) << endl;
    // cout << "Health of Hero h1: " << h1.health << endl;
    // cout << "Level of Hero h1: " << h1.level << endl;

    cout << "h1 health: " << h1.getHealth() << endl;
    h1.setHealth(4);
    cout << "h1 health after setting health: " << h1.getHealth() << endl;








    

    
    return 0;
}