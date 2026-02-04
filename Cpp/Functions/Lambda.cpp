#include <iostream>
#include <vector>
#include <algorithm>
#include <functional>
using namespace std;

/*
=====================================================
               LAMBDA FUNCTIONS (C++)
=====================================================

1. WHAT IS A LAMBDA FUNCTION?
---------------------------------
- A lambda function is an ANONYMOUS (unnamed) function.
- Defined INLINE at the place of use.
- Introduced in C++11.
- Mainly used for small, short-lived operations.

-----------------------------------------------------

2. BASIC SYNTAX
---------------------------------
[capture](parameters) -> return_type {
    function body
};

- capture     : variables from outer scope
- parameters  : function parameters
- return_type : optional (compiler can infer)

-----------------------------------------------------

3. SIMPLE EXAMPLE
---------------------------------
auto add = [](int a, int b) {
    return a + b;
};

-----------------------------------------------------

4. WHY USE LAMBDA?
---------------------------------
- Avoid writing small helper functions
- Cleaner and more readable code
- Widely used with STL algorithms
- Supports functional programming style

-----------------------------------------------------

5. CAPTURE LIST [] (MOST IMPORTANT)
---------------------------------
Controls access to external variables.

[]     -> capture nothing
[=]    -> capture all by VALUE
[&]    -> capture all by REFERENCE
[x]    -> capture x by value
[&x]   -> capture x by reference
[x, &y]-> mix capture

-----------------------------------------------------

6. CAPTURE BY VALUE
---------------------------------
- Makes a COPY of variable
- Cannot modify original variable

-----------------------------------------------------

7. CAPTURE BY REFERENCE
---------------------------------
- Accesses original variable
- Changes affect outside scope

-----------------------------------------------------

8. MUTABLE KEYWORD
---------------------------------
- Allows modification of VALUE-captured variables
- Modification affects only the copy

-----------------------------------------------------

9. RETURN TYPE
---------------------------------
- Usually auto-inferred
- Explicit return type needed when logic is complex

-----------------------------------------------------

10. LAMBDA WITH STL (VERY IMPORTANT)
---------------------------------
Commonly used with:
- sort()
- count_if()
- for_each()
- find_if()

-----------------------------------------------------

11. LAMBDA AS FUNCTION PARAMETER
---------------------------------
- Lambdas can be passed to functions
- Usually using std::function

-----------------------------------------------------

12. LAMBDA vs NORMAL FUNCTION
---------------------------------
Lambda:
- No name
- Can capture variables
- Inline usage

Normal Function:
- Named
- No capture
- Reusable

-----------------------------------------------------

13. WHEN NOT TO USE LAMBDA
---------------------------------
- Large logic
- Reusable business logic
- Complex debugging

-----------------------------------------------------

14. COMMON MISTAKES
---------------------------------
- Forgetting capture list
- Using reference capture carelessly
- Overusing lambdas
- Returning different types

-----------------------------------------------------

15. INTERVIEW FAVORITES
---------------------------------
- What is lambda?
- What does [] mean?
- Difference between [=] and [&]?
- What is mutable?
- Why lambdas are used with STL?

=====================================================
*/

int main() {

    // 1. Basic lambda
    auto add = [](int a, int b) {
        return a + b;
    };
    cout << "Add: " << add(3, 4) << endl;

    // 2. Lambda with no parameters
    auto greet = []() {
        cout << "Hello from Lambda!" << endl;
    };
    greet();

    // 3. Capture by value
    int x = 10;
    auto byValue = [x]() {
        cout << "Captured by value: " << x << endl;
    };
    byValue();

    // 4. Capture by reference
    int y = 20;
    auto byRef = [&y]() {
        y += 5;
    };
    byRef();
    cout << "After reference capture: " << y << endl;

    // 5. Mutable lambda
    int z = 30;
    auto mutableLambda = [z]() mutable {
        z += 10;
        cout << "Inside mutable lambda: " << z << endl;
    };
    mutableLambda();
    cout << "Outside z remains: " << z << endl;

    // 6. Lambda with explicit return type
    auto divide = [](int a, int b) -> double {
        return (double)a / b;
    };
    cout << "Divide: " << divide(10, 3) << endl;

    // 7. Lambda with STL sort()
    vector<int> v = {5, 2, 9, 1, 3};
    sort(v.begin(), v.end(), [](int a, int b) {
        return a > b;   // descending order
    });

    cout << "Sorted descending: ";
    for (int i : v) cout << i << " ";
    cout << endl;

    // 8. Lambda with count_if()
    int evenCount = count_if(v.begin(), v.end(), [](int n) {
        return n % 2 == 0;
    });
    cout << "Even count: " << evenCount << endl;

    // 9. Lambda with for_each()
    cout << "Elements using for_each: ";
    for_each(v.begin(), v.end(), [](int n) {
        cout << n << " ";
    });
    cout << endl;

    // 10. Lambda as function argument
    function<int(int)> square = [](int n) {
        return n * n;
    };
    cout << "Square: " << square(6) << endl;

    // 11. Immediate invocation (IIFE style)
    [](int a, int b) {
        cout << "Immediate sum: " << a + b << endl;
    }(4, 5);

    return 0;
}
