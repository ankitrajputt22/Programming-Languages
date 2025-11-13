//1... C++ Program to Reverse an Array...........................................................................................

// #include <stdio.h>


// int main() {
//     int n;

//     // Input array size
//     printf("Enter the number of elements in the array: ");
//     scanf("%d", &n);
//     int arr[n];

//     // Input elements
//     printf("Enter %d elements:\n", n);
//     for(int i = 0; i < n; i++) {
//         scanf("%d", &arr[i]);
//     }

//     // Reversing the array using two-pointer approach
//     for(int i = 0; i < n / 2; i++) {
//         int temp = arr[i];
//         arr[i] = arr[n - i - 1];
//         arr[n - i - 1] = temp;
//     }

//     // Output reversed array
//     printf("Reversed array:\n");
//     for(int i = 0; i < n; i++) {
//         printf("%d ", arr[i]);
//     }
//     printf("\n");

//     for(int i = 0, j = n-1; i < j; i++, j--) {
//         int temp = arr[i];
//         arr[i] = arr[j];
//         arr[j] = temp;
//     }


//     // Output reversed array
//     printf("Reversed array:\n");
//     for(int i = 0; i < n; i++) {
//         printf("%d ", arr[i]);
//     }

//     putchar('\n');

//     return 0;
// }




//2.... Program: Add Two Matrices of Order n×n...........................................................................................

// #include <stdio.h>

// int main() {
//     int n;

//     // Input matrix size
//     printf("Enter the size of the matrix (n x n): ");
//     scanf("%d", &n);

//     int a[n][n], b[n][n], sum[n][n];

//     // Input first matrix
//     printf("Enter elements of first matrix:\n");
//     for(int i = 0; i < n; i++) {
//         for(int j = 0; j < n; j++) {
//             printf("a[%d][%d]: ", i, j);
//             scanf("%d", &a[i][j]);
//         }
//     }

//     // Input second matrix
//     printf("Enter elements of second matrix:\n");
//     for(int i = 0; i < n; i++) {
//         for(int j = 0; j < n; j++) {
//             printf("b[%d][%d]: ", i, j);
//             scanf("%d", &b[i][j]);
//         }
//     }

//     // Add the matrices
//     for(int i = 0; i < n; i++) {
//         for(int j = 0; j < n; j++) {
//             sum[i][j] = a[i][j] + b[i][j];
//         }
//     }

//     // Print the result
//     printf("Sum of the matrices:\n");
//     for(int i = 0; i < n; i++) {
//         for(int j = 0; j < n; j++) {
//             printf("%d\t", sum[i][j]);
//         }
//         printf("\n");
//     }

//     return 0;
// }



//3..... WAP that finds the sum of diagonal elements of a mxn matrix.....................................................................

// #include <stdio.h>

// int main() {
//     int m, n;

//     // Input matrix size
//     printf("Enter number of rows (m): ");
//     scanf("%d", &m);
//     printf("Enter number of columns (n): ");
//     scanf("%d", &n);

//     int a[m][n];
//     int main_diag_sum = 0, sec_diag_sum = 0;

//     // Input matrix elements
//     printf("Enter elements of the matrix:\n");
//     for(int i = 0; i < m; i++) {
//         for(int j = 0; j < n; j++) {
//             printf("a[%d][%d]: ", i, j);
//             scanf("%d", &a[i][j]);
//         }
//     }

//     // Sum of diagonal elements (only if square matrix)
//     if (m == n) {
//         for(int i = 0; i < n; i++) {
//             main_diag_sum += a[i][i];             // Main diagonal
//             sec_diag_sum += a[i][n - i - 1];       // Secondary diagonal
//         }

//         printf("Sum of main diagonal: %d\n", main_diag_sum);
//         printf("Sum of secondary diagonal: %d\n", sec_diag_sum);
//     } else {
//         printf("Matrix is not square, diagonal sum not applicable.\n");
//     }

//     return 0;
// }




//4.... Write a program to find the transpose of a matrix............................................................................

// #include <stdio.h>

// int main() {
//     int m, n;

//     // Input rows and columns
//     printf("Enter number of rows: ");
//     scanf("%d", &m);
//     printf("Enter number of columns: ");
//     scanf("%d", &n);

//     int a[m][n], trans[n][m];

//     // Input matrix elements
//     printf("Enter elements of the matrix:\n");
//     for (int i = 0; i < m; i++) {
//         for (int j = 0; j < n; j++) {
//             printf("a[%d][%d]: ", i, j);
//             scanf("%d", &a[i][j]);
//         }
//     }

//     // Compute transpose
//     for (int i = 0; i < m; i++) {
//         for (int j = 0; j < n; j++) {
//             trans[j][i] = a[i][j];
//         }
//     }

//     // Display original matrix
//     printf("\nOriginal Matrix:\n");
//     for (int i = 0; i < m; i++) {
//         for (int j = 0; j < n; j++) {
//             printf("%d\t", a[i][j]);
//         }
//         printf("\n");
//     }

//     // Display transpose
//     printf("\nTranspose Matrix:\n");
//     for (int i = 0; i < n; i++) {
//         for (int j = 0; j < m; j++) {
//             printf("%d\t", trans[i][j]);
//         }
//         printf("\n");
//     }

//     return 0;
// }



//5..... Write a program to multiply two matrix...................................................

// #include <stdio.h>

// int main() {
//     int r1, c1, r2, c2;

//     // Input dimensions of matrices
//     printf("Enter rows and columns for first matrix: ");
//     scanf("%d, %d", &r1, &c1);

//     printf("Enter rows and columns for second matrix: ");
//     scanf("%d, %d", &r2, &c2);

//     // Check if multiplication is possible
//     if (c1 != r2) {
//         printf("Matrix multiplication not possible. Columns of first matrix must equal rows of second.\n");
//         return 1;
//     }

//     int a[r1][c1], b[r2][c2], result[r1][c2];

//     // Input first matrix
//     printf("Enter elements of first matrix:\n");
//     for (int i = 0; i < r1; i++) {
//         for (int j = 0; j < c1; j++) {
//             scanf("%d", &a[i][j]);
//         }
//     }

//     // Input second matrix
//     printf("Enter elements of second matrix:\n");
//     for (int i = 0; i < r2; i++) {
//         for (int j = 0; j < c2; j++) {
//             scanf("%d", &b[i][j]);
//         }
//     }

//     for (int i = 0; i < r1; i++) {
//         for (int j = 0; j < c2; j++) {
//             result[i][j] = 0;     // Initialize result matrix to 0
//             for (int k = 0; k < c1; k++) {
//                 result[i][j] += a[i][k] * b[k][j];
//             }
//         }
//     }

//     //Instead of above  steps we can use the following code ...................
//     // int sum = 0;
//     // for (int i = 0; i < r1; i++) {
//     //     for (int j = 0; j < c2; j++) {
//     //         for (int k = 0; k < r2; k++) {  //instead of r2 we can use c1
//     //             sum += a[i][k] * b[k][j];
//     //         }
//     //         result[i][j] = sum;
//     //         sum = 0;
//     //     }
//     // }

//     // Display result
//     printf("\nResultant Matrix (Product):\n");
//     for (int i = 0; i < r1; i++) {
//         for (int j = 0; j < c2; j++) {
//             printf("%d\t", result[i][j]);
//         }
//         printf("\n");
//     }

//     return 0;
// }



// //6....Palindrome Check in C (using character comparison)....................................

// #include <stdio.h>
// #include <string.h>

// int isPalindrome(char str[]) {
//     int start = 0;
//     int end = strlen(str) - 1;

//     while (start < end) {
//         if (str[start] != str[end]) {
//             return 0; // Not a palindrome
//         }
//         start++;
//         end--;
//     }
//     return 1; // It's a palindrome
// }

// int main() {
//     char str[100];

//     printf("Enter a string: ");
//     fgets(str, sizeof(str), stdin);

//     // Remove newline character if present
//     str[strcspn(str, "\n")] = '\0';

//     if (isPalindrome(str))
//         printf("'%s' is a palindrome.\n", str);
//     else
//         printf("'%s' is not a palindrome.\n", str);

//     return 0;
// }



// //7....✅ Program to Convert String to Uppercase:

// #include <stdio.h>

// int main() {
//     char str[100];
//     printf("Enter a string: ");
//     fgets(str, sizeof(str), stdin);

//     // Convert to uppercase
//     for (int i = 0; str[i] != '\0'; i++) {
//         // if character is lowercase a-z
//         if (str[i] >= 'a' && str[i] <= 'z') {
//             str[i] = str[i] - 32; // convert to uppercase
//         }
//     }

//     printf("Uppercase string: %s", str);
//     return 0;
// }


//8.. Sum of first n factorial numbers

// #include <stdio.h>

// int factorial(int n) {
//     if (n == 0 || n == 1) return 1;
//     return n * factorial(n - 1);
// }

// int main() {
//     int sum = 0;
//     int n = 5;
//     for (int i = 1; i <= n; i++) {
//         sum += factorial(i);
//     }

//     printf("Sum of first n factorial numbers is: %d \n", sum);
//     return 0;
// }


// //9 Fibonacci series..........................................................................

// #include <stdio.h>

// int fibonacci(int n) {
//     if (n == 0) return 0;
//     if (n == 1 || n == 2) return 1;

//     return fibonacci(n - 1) + fibonacci(n - 2);
// }

// int main() {
//     int n = 5;
//     for (int i = 0; i < 5; i++) {
//         printf("%d\t", fibonacci(i));
//     }
//     return 0;
// }


// // 10 GCD of two numbers

// #include <stdio.h>

// int gcd(int a, int b) {
//     int gcd = 1;
//     if (a == 0) return b;
//     if (b == 0) return a;
//     int min = (a > b) ? b : a;
//     for (int i = 1; i <= min; i++) {
//         if (a % i == 0 && b % i == 0) {
//             gcd = i;
//         }
//     }

//     return gcd;
// }

// int main() {
    
//     return 0;
// }


// //11 Sorting

// #include <stdio.h>

// void selectionSort(int arr[], int n) {
//     for (int i = 0; i < n - 1; i++) {
//         int min = i;
//         for (int j = i + 1; j < n; j++) {
//             if (arr[j] < arr[min]) {  // Correct comparison
//                 min = j;
//             }
//         }
//         if (min != i) {
//             int temp = arr[i];
//             arr[i] = arr[min];
//             arr[min] = temp;
//         }
//     }
// }

// void bubbleSort(int arr[], int n) {
//     for (int i = n-1; i > 0; i--) {
//         for (int j = 0; j < i; j++) {
//             if (arr[j] > arr[j+1]) {
//                 int temp = arr[j];
//                 arr[j] = arr[j+1];
//                 arr[j+1] = temp;
//             }
//         }
//     }
// }

// void insertion_sort(int arr[], int n) {
//     for (int i = 1; i < n; i++) {
//         int key = arr[i];
//         int j = i - 1;
        
//         while (j >= 0 && arr[j] > key) {
//             arr[j + 1] = arr[j];
//             j--;
//         }
//         arr[j + 1] = key;
//     }
// }



// int main() {
//     int n;
//     printf("Enter the size of array: \n");
//     scanf("%d", &n);
//     int arr[n];

//     for (int i = 0; i < n; i++) {
//         scanf("%d", &arr[i]);
//     }


//     return 0;
// }




// // 11....... Binary Search

// #include <stdio.h>

// int binarySearchIterative(int arr[], int n, int key) {
//     int low = 0, high = n - 1;

//     while (low <= high) {
//         int mid = (low + high) / 2;

//         if (arr[mid] == key)
//             return mid;
//         else if (arr[mid] < key)
//             low = mid + 1;
//         else
//             high = mid - 1;
//     }

//     return -1;  // Element not found
// }

// int main() {
//     int arr[] = {2, 4, 6, 8, 10, 12, 14};
//     int n = sizeof(arr) / sizeof(arr[0]);
//     int key = 10;

//     int result = binarySearchIterative(arr, n, key);
//     if (result != -1)
//         printf("Element found at index %d\n", result);
//     else
//         printf("Element not found\n");

//     return 0;
// }


// #include <stdio.h>

// int binarySearchRecursive(int arr[], int low, int high, int key) {
//     if (low > high)
//         return -1;  // Not found

//     int mid = (low + high) / 2;

//     if (arr[mid] == key)
//         return mid;
//     else if (arr[mid] < key)
//         return binarySearchRecursive(arr, mid + 1, high, key);
//     else
//         return binarySearchRecursive(arr, low, mid - 1, key);
// }

// int main() {
//     int arr[] = {1, 3, 5, 7, 9, 11};
//     int n = sizeof(arr) / sizeof(arr[0]);
//     int key = 7;

//     int result = binarySearchRecursive(arr, 0, n - 1, key);
//     if (result != -1)
//         printf("Element found at index %d\n", result);
//     else
//         printf("Element not found\n");

//     return 0;
// }


#include <stdio.h>

int main() {
    int x, y, z;
    printf("Enter dimensions of 3D matrix (x y z): ");
    scanf("%d %d %d", &x, &y, &z);

    int matrix[x][y][z];

    // Input values
    printf("Enter elements of the 3D matrix:\n");
    for (int i = 0; i < x; i++) {
        for (int j = 0; j < y; j++) {
            for (int k = 0; k < z; k++) {
                printf("matrix[%d][%d][%d] = ", i, j, k);
                scanf("%d", &matrix[i][j][k]);
            }
        }
    }

    // Output values
    printf("\nThe 3D matrix is:\n");
    for (int i = 0; i < x; i++) {
        printf("Layer %d:\n", i + 1);
        for (int j = 0; j < y; j++) {
            for (int k = 0; k < z; k++) {
                printf("%d ", matrix[i][j][k]);
            }
            printf("\n");
        }
        printf("\n");
    }

    return 0;
}
