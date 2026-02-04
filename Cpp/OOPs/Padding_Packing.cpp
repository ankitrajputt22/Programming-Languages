#include <iostream>
#include <bits/stdc++.h>
using namespace std;

// Macros for formatted newlines
#define newline1 cout << "\n";
#define newline2 cout << "\n\n";
#define newline3 cout << "\n\n\n";

// ============================================================================
//                               CLASS (Empty)
// ============================================================================
class Size {
    // Empty class (just for demonstration)
};



// ============================================================================
//                     STRUCTURE PADDING & PACKING DEMO
// ============================================================================

// Example showing structure padding
struct abc {
    char a;   // 1 byte
    int  b;   // 4 bytes (will be padded to align)
    char c;   // 1 byte
};

// Another structure with different order → different padding
struct abc2 {
    char a;   // 1 byte
    char b;   // 1 byte
    int  c;   // 4 bytes
};

// Structure with heavy internal padding
struct B {
    char a;     // 1 byte
    double d;   // 8 bytes (requires 8-byte alignment)
    int b;      // 4 bytes
};

// Structure reordered to reduce padding
struct Good {
    double b;   // 8 bytes
    int    c;   // 4 bytes
    char   a;   // 1 byte
};

// PACKED STRUCT using pragma
#pragma pack(push, 1)
struct A {
    char a;  
    int  b;  // packed → no padding
};
#pragma pack(pop)

// PACKED STRUCT using GCC attribute
struct __attribute__((packed)) A2 {
    char a;
    int  b;
};



int main() {

    newline1;

    // Create structure objects
    struct abc   p;
    struct abc2  q;
    struct B     r;
    struct Good  s;
    struct A     t;
    struct A2    u;

    // Print sizes to see padding vs packing differences
    cout << sizeof(p) << endl     // abc (padded)
         << sizeof(q) << endl     // abc2 (different padding)
         << sizeof(r) << endl     // B (large padding)
         << sizeof(s) << endl     // Good (optimized layout)
         << sizeof(t) << endl;    // A (packed with pragma)

    cout << sizeof(u) << endl;    // A2 (packed using attribute)

    newline1;

    return 0;
}
