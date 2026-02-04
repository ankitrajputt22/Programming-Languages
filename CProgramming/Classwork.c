// // #include <stdio.h>

// // int main() {
// //     float m1, m2, m3;
// //     float sum, percentage;
// //     printf("Enter the marks obtained in the subject 1 \n");
// //     scanf("%f", &m1);
// //     printf("Enter the marks obtained in the subject 2 \n");
// //     scanf("%f", &m1);
// //     printf("Enter the marks obtained in the subject 3 \n");
// //     scanf("%f", &m1);

// //     int sum = m1 + m2 + m3;

// //     printf("Marks obtained: %f \n", sum);
// //     printf("Per")

// //     return 0;
// // }


// #include <stdio.h>

// int calculateSum(int arr[], int n) {
//     int sum = 0;
//     for (int i = 0; i < n; i++) {
//         sum += arr[i];
//     }
//     return sum;
// }

// double calculatePercentage(double marksObtained, double totalMarks) {
//     return (marksObtained / totalMarks) * 100.0;
// }

// int main() {
//     int arr[5];
//     int n = 5;
//     int i;

//     printf("Enter the marks obtained in 5 subjects:\n");
//     for (i = 0; i < n; i++) {
//         scanf("%d", &arr[i]);
//     }

//     int sum = calculateSum(arr, n);
//     printf("The sum of marks of all 5 subjects is: %d\n", sum);
//     printf("The percentage of marks obtained is: %.2f%%\n", calculatePercentage((double)sum, 500.0));

//     return 0;
// }



// #include <stdio.h>
// // #define PI 3.14159  // Constant value of Pi

// int main() {
//     float radius, area, circumference;
//     const float PI = 3.14159;
//     // Input radius
//     printf("Enter the radius of the circle: ");
//     scanf("%f", &radius);

//     // Calculating area and circumference
//     area = PI * radius * radius;
//     circumference = 2 * PI * radius;

//     // Output results
//     printf("Area of the circle = %.2f\n", area);
//     printf("Circumference of the circle = %.2f\n", circumference);

//     return 0;
// }


// 23.WAP to find the minimum and maximum element of the array. 

// #include <stdio.h>
// int main() {
//     int n, i;
//     int arr[n]; 
//     int min, max;

//     printf("Enter number of elements: ");
//     scanf("%d", &n);

//     printf("Enter %d elements:\n", n);
//     for (i = 0; i < n; i++) {
//         scanf("%d", &arr[i]);
//     }
//     min = max = arr[0];

//     for (i = 1; i < n; i++) {
//         if (arr[i] < min) min = arr[i];
            
//         if (arr[i] > max)  max = arr[i];   
//     }

//     printf("Minimum element = %d\n", min);
//     printf("Maximum element = %d\n", max);

//     return 0;
// }


//18.WAP to find the reverse of a number. 
//17. WAP to find the sum of digits of the entered number. 

//21. WAP that simply takes elements of the array from the user and finds the sum of these elements.


// #include <stdio.h>


// int sumOfDigits(int num) {
//     int sum = 0;
//     while (num > 0) {
//         sum += num % 10;
//         num /= 10;
//     }   
//     return sum;
// }

// int reverseNum(int num) {
//     int reverseNum = 0;
//     while (num > 0) {
//         int digit = num % 10;
//         reverseNum = reverseNum * 10 + digit;
//         num /= 10;
//     }
//     return reverseNum;
// }

// int main() {
//     int number = 189;
//     printf("Sum of digits of a number is: %d \n", sumOfDigits(number));
//     printf("Reverse of %d is: %d \n", number, reverseNum(number));
    
// }



#include <stdio.h>

int main() {
    int n, sum = 0;
    
    printf("Enter the number of elements in the array: ");
    scanf("%d", &n);
    
    int arr[n]; 
    
    printf("Enter %d elements:\n", n);
    for(int i = 0; i < n; i++) {
        scanf("%d", &arr[i]);
        sum += arr[i]; 
    }
    
    printf("Sum of array elements = %d\n", sum);
    
    return 0;
}


#include <stdio.h>
#include <math.h>

int main() {
    long long binary;
    int decimal = 0, i = 0, remainder;
    
    printf("Enter a binary number: ");
    scanf("%lld", &binary);
    
    while (binary != 0) {
        remainder = binary % 10;
        binary /= 10;
        decimal += remainder * pow(2, i);
        ++i;
    }
    
    printf("Decimal equivalent: %d", decimal);
    return 0;
}


#include <stdio.h>

int main() {
    int decimal;
    long long binary = 0;
    int remainder, i = 1;
    
    printf("Enter a decimal number: ");
    scanf("%d", &decimal);
    
    while (decimal != 0) {
        remainder = decimal % 2;
        decimal /= 2;
        binary += remainder * i;
        i *= 10;
    }
    
    printf("Binary equivalent: %lld", binary);
    return 0;
}