
#include <stdio.h>

int main() {
    int r1, c1, r2, c2;

    // Input dimensions of matrices
    printf("Enter rows and columns for first matrix: ");
    scanf("%d, %d", &r1, &c1);

    printf("Enter rows and columns for second matrix: ");
    scanf("%d, %d", &r2, &c2);

    // Check if multiplication is possible
    if (c1 != r2) {
        printf("Matrix multiplication not possible. Columns of first matrix must equal rows of second.\n");
        return 1;
    }

    int a[r1][c1], b[r2][c2], result[r1][c2];

    // Input first matrix
    printf("Enter elements of first matrix:\n");
    for (int i = 0; i < r1; i++) {
        for (int j = 0; j < c1; j++) {
            scanf("%d", &a[i][j]);
        }
    }

    // Input second matrix
    printf("Enter elements of second matrix:\n");
    for (int i = 0; i < r2; i++) {
        for (int j = 0; j < c2; j++) {
            scanf("%d", &b[i][j]);
        }
    }

    for (int i = 0; i < r1; i++) {
        for (int j = 0; j < c2; j++) {
            result[i][j] = 0;     // Initialize result matrix to 0
            for (int k = 0; k < c1; k++) {
                result[i][j] += a[i][k] * b[k][j];
            }
        }
    }

    //Instead of above  steps we can use the following code ...................
    // int sum = 0;
    // for (int i = 0; i < r1; i++) {
    //     for (int j = 0; j < c2; j++) {
    //         for (int k = 0; k < r2; k++) {  //instead of r2 we can use c1
    //             sum += a[i][k] * b[k][j];
    //         }
    //         result[i][j] = sum;
    //         sum = 0;
    //     }
    // }

    // Display result
    printf("\nResultant Matrix (Product):\n");
    for (int i = 0; i < r1; i++) {
        for (int j = 0; j < c2; j++) {
            printf("%d\t", result[i][j]);
        }
        printf("\n");
    }

    return 0;
}
