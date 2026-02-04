#include <iostream>
#include <bits/stdc++.h>
using namespace std;

// Macros for clean formatting
#define newline1 cout << "\n";
#define newline2 cout << "\n\n";
#define newline3 cout << "\n\n\n";

int main() {

    newline2;

    // ============================================================
    //              STATIC MEMORY & POINTER SIZE
    // ============================================================

    char ch = 'a';

    // sizeof(ch): returns size of a char (1 byte)
    cout << sizeof(ch) << endl;

    char* ch2 = &ch;

    // sizeof(pointer): returns size of the pointer variable
    // (8 bytes on 64-bit systems, 4 bytes on 32-bit systems)
    cout << "Size of pointer: " << sizeof(ch2) << endl;


    // ============================================================
    //              DYNAMIC MEMORY (SINGLE INTEGER)
    // ============================================================

    // new int(5): allocates ONE integer on the heap and initializes it to 5
    int* arr2 = new int(5);

    // sizeof(arr2): returns size of pointer, not heap memory size
    cout << "Size: " << sizeof(arr2) << endl;


    // ============================================================
    //                DYNAMIC 1D ARRAY (HEAP)
    // ============================================================

    int n2;
    cout << "Enter Size of 1D dynamic Array: ";
    cin >> n2;

    // Allocates a dynamic array of size n2 in heap memory
    int* arr3 = new int[n2];

    // Always free dynamically allocated arrays using delete[]
    delete[] arr3;

    newline2;


    // ============================================================
    //                DYNAMIC 2D ARRAY (n4 x m4)
    // ============================================================

    int n4, m4;
    cout << "Enter the rows and cols of 2D dynamic Array: ";
    cin >> n4 >> m4;

    // Step 1: Allocate row pointers (array of pointers)
    int** arr4 = new int*[n4];

    // Step 2: Allocate columns for each row
    for (int i = 0; i < n4; i++) {
        arr4[i] = new int[m4];
    }

    // Input values for 2D dynamic array
    cout << "Taking input of 2D array: " << endl;
    for (int i = 0; i < n4; i++) {
        for (int j = 0; j < m4; j++) {
            cin >> arr4[i][j];
        }
    }

    // Output values of the 2D dynamic array
    cout << "Printing 2D array: " << endl;
    for (int i = 0; i < n4; i++) {
        for (int j = 0; j < m4; j++) {
            cout << arr4[i][j] << " ";
        }
        cout << endl;
    }

    // Freeing dynamic memory (delete columns first, then rows)
    for (int i = 0; i < n4; i++) {
        delete[] arr4[i];
    }
    delete[] arr4;

    newline2;

    return 0;
}
