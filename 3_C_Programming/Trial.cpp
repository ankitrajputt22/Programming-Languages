#include <iostream>
using namespace std;

int calculateSum(int arr[], int n) {
    int sum = 0;
    for (int i = 0; i < n; i++) {
        sum += arr[i];
    }

    return sum;
}

double calculatePercentage(double MarksObtained, double totalMarks) {
    return (MarksObtained / totalMarks) * 100;
}

double calculateArea(double r) {
    return M_PI * r * r;
}

double calculateCircumference(double r) {
    return 2 * M_PI * r;
}

void swapNumbers(int &a, int &b) {
    int temp = b;
    b = a;
    a = temp;
    // a = a ^ b;
    // b = a ^ b;
    // a = a ^ b;
}

void checkEqual(int a, int b) {
    (a == b) ? cout << "Two numbers are equal" << endl : cout << "Two numbers are not equal" << endl;
}

int greatestNumber(int a, int b, int c) {
    // if (a > b && a > c) return a;
    // else if (b > a && b > c) return b;
    // return c;
}



int main() {
    // int arr[5];
    // int n = 5;
    // cout << "Enter the marks obtained in 5 subjects: " << endl;
    // for (int i = 0; i < n; i++) {
    //     cin >> arr[i];
    // }
    // int sum = calculateSum(arr, n);
    // cout << "The sum of marks of all 5 subject is: " << sum << endl;
    // cout << "The percentage of marks obtained is: " << calculatePercentage(double(sum), double(500)) << endl;

    // double radius;
    // cout << "Enter the radius of the circle: " << endl;
    // cin >> radius;
    // cout << "Area of Circle: " << calculateArea(radius) << endl;
    // cout << "Circumference of Circle: " << calculateCircumference(radius) << endl; 

    // int a;
    // int b;
    // cout << "Enter first Number: ";
    // cin >> a;
    // cout << "Enter Second Number: ";
    // cin >> b;
    // cout << "Before swapping the numbers are: " << a <<" and " << b << endl;
    // swapNumbers(a, b);
    // cout << "After swapping the numbers are: " << a <<" and " << b << endl;
    // checkEqual(a, b);

    // WAP to find the greatest of three members :

    int a, b, c;
    cin >> a >> b >> c;
    cout << "The greatest number among " << a << " " << b <<" " << c <<" is: " << greatestNumber(a, b, c) << endl;
 

    return 0;
}