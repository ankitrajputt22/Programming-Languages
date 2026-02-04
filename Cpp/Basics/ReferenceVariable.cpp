#include <iostream>
#include <bits/stdc++.h>
using namespace std;

// Macros for printing new lines
#define newline1 cout << "\n";
#define newline2 cout << "\n\n";
#define newline3 cout << "\n\n\n";


// ==================================================================
// ❌ WRONG EXAMPLES: Returning reference/pointer to a local variable
// ==================================================================
//
// THESE FUNCTIONS ARE COMMENTED OUT BECAUSE THEY ARE INCORRECT.
// They are kept only for NOTE/LEARNING purposes.
//
// A local variable lives only inside the function. After the function
// ends, the variable is destroyed, and returning reference/pointer
// to it will cause UNDEFINED BEHAVIOR.

/*
int& func(int a) {
    int num = a;      // local variable (lives on stack)
    int& ans = num;   // reference to local variable
    return ans;       // ❌ returns reference to destroyed memory
}

int* func2(int a) {
    int* ptr = &a;    // pointer to local variable
    return ptr;       // ❌ returns dangling pointer (invalid)
}
*/


int main() {

    newline1;

    // ============================================================
    //                        REFERENCE VARIABLE
    // ============================================================
    //
    // A reference variable is just another name for an existing variable.
    // Both refer to the same memory location.

    int i = 5;
    int& j = i;   // j is a reference to i → both share same memory

    cout << i << endl << j << endl;

    j++;          // modifying j also modifies i (same memory)
    cout << i << endl << j << endl;

    newline2;


    // ============================================================
    //        EXPLANATION: Why returning reference is dangerous
    // ============================================================
    /*
        Never return a reference (or pointer) to a local variable.

        Example (wrong):

        int& func(int a) {
            int num = a;     
            int& ans = num;  
            return ans;       // ❌ num is destroyed → dangling reference
        }

        Why is this wrong?

        ✔ num is a local variable stored on stack.
        ✔ When function returns, stack frame is destroyed.
        ✔ Returning reference/pointer to this destroyed memory causes:

            - garbage values
            - program crashes
            - undefined behavior

        ❌ Same problem occurs with func2() that returns pointer to local variable.
    */


    // ============================================================
    //                  TESTING THE WRONG FUNCTIONS
    // ============================================================
    //
    // These lines BELOW are intentionally commented because calling
    // func() or func2() would cause warnings and potentially crashes.
    //
    // They are kept for NOTES ONLY.

    /*
    int n = 5;
    cout << "Before: " << n << endl;

    // Both produce warnings: returning reference to destroyed variable
    cout << "After func(n): " << func(n) << endl;
    cout << "After func2(n): " << func2(n) << endl;
    */

    newline3;
    newline2;

    return 0;
}
