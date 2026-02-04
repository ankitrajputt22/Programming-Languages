// #include <stdio.h>

// int main() {
//     int a[3][3] = {
//         {1, 2, 3},
//         {4, 5, 6},
//         {7, 8, 9}
//     };

//     int i, j;
//     for(i = 0; i < 3; i++) {
//         for(j = 0; j < 3; j++) {
//             printf("%d ", a[i][j]);
//         }
//         printf("\n");
//     }

//     return 0;
// }

// #include <stdio.h>

// int main() {
//     // char c;
//     // c = getchar();
//     // putchar(c);

//     // int i = 5, j = 10, k = 15;
//     // printf("%d \n", k /= i+j);
//     // printf("%d \n", sizeof(k /= i+j));

//     int a, b, sum;
//     scanf("%d, %d", &a, &b);
//     sum = a + b;
//     printf("%d", sum);

//     return 0;
// }

// #include <stdio.h>

// int main() {
//     // int a, b, sum;
//     // scanf("%d, %d", &a, &b);  // Changed format string
//     // sum = a + b;
//     // printf("%d   %d   %d", sum, a, b);

//     char str[100];
//     printf("Enter a sentence: ");
//     scanf("%[^\n]", str);
//     printf("You entered: %s\n", str);

//     return 0;
// }


// #include <stdio.h>

// int main() {
//     int matrix[3][3];

//     // Input elements
//     printf("Enter elements of 3x3 matrix:\n");
//     for (int i = 0; i < 3; i++) {           // Rows
//         for (int j = 0; j < 3; j++) {       // Columns
//             scanf("%d", &matrix[i][j]);
//         }
//     }

//     // Display matrix
//     printf("\nThe 3x3 Matrix is:\n");
//     for (int i = 0; i < 3; i++) {
//         for (int j = 0; j < 3; j++) {
//             printf("%d\t", matrix[i][j]);
//         }
//         printf("\n");
//     }

//     return 0;
// }


// #include <stdio.h>
// int main() {
//     int a = 12;
//     void *ptr = (int *)&a;
//     printf("%d", *ptr);
//     getchar();
//     return 0;
// }

