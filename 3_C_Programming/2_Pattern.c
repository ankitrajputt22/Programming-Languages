#include <stdio.h>

void pattern1(int n) {
    printf("Pattern 1 is: \n");
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            printf("* ");
        }
        printf("\n");
    }
}

void pattern2(int n) {
    printf("Pattern 2 is: \n");
    for (int i = 0; i < n; i++) {
        for (int j = 0; j <= i; j++) {
            printf("* ");
        }
        printf("\n");
    }
}


void pattern3(int n) {
    printf("Pattern 3 is: \n");
    for (int i = 0; i < n; i++) {
        int cnt = 1;
        for (int j = 0; j <= i; j++) {
            printf("%d ", cnt);
            cnt++;
        }
        printf("\n");
    }
}

void pattern4(int n) {
    printf("Pattern 4 is: \n");
    for (int i = 0; i < n; i++) {
        for (int j = 0; j <= i; j++) {
            printf("%d ", i+1);
        }
        printf("\n");
    }
}

void pattern5(int n) {
    printf("Pattern 5 is: \n");
    for (int i = 0; i < n; i++) {
        for (int j = n-1; j >= i; j--) {
            printf("* ");
        }
        printf("\n");
    }
}

void pattern6(int n) {
    printf("Pattern 6 is: \n");
    for (int i = 0; i < n; i++) {
        int cnt = 1;
        for (int j = n-1; j >= i; j--) {
            printf("%d ", cnt);
            cnt++;
        }
        printf("\n");
    }
}


void pattern7(int n) {
    printf("Pattern 7 is: \n");
    for (int i = 1; i <= n; i++) {
        int spaces = n - i;
        for (int k = 1; k <= spaces; k++) {
            printf(" ");
        }

        int stars = 2 * i - 1;
        for (int k = 1; k <= stars; k++) {
            printf("*");
        }

        printf("\n");
    }
}

void pattern8(int n) {
    printf("Pattern 8 is: \n");
    for (int i = 1; i <= n; i++) {
        int spaces = i - 1;
        for (int k = 1; k <= spaces; k++) {
            printf(" ");
        }

        int stars = 2 * n - (2 * i - 1);
        for (int k = 1; k <= stars; k++) {
            printf("*");
        }

        printf("\n");
    }
}

void pattern9(int n) {
    printf("Pattern 9 is: \n");
    for (int i = 1; i <= n; i++) {
        int spaces = n - i;
        for (int k = 1; k <= spaces; k++) {
            printf(" ");
        }

        int stars = 2 * i - 1;
        for (int k = 1; k <= stars; k++) {
            printf("*");
        }

        printf("\n");
    }

    for (int i = 1; i <= n; i++) {
        int spaces = i - 1;
        for (int k = 1; k <= spaces; k++) {
            printf(" ");
        }

        int stars = 2 * n - (2 * i - 1);
        for (int k = 1; k <= stars; k++) {
            printf("#");
        }

        printf("\n");
    }
}


void pattern9_2(int n) {
    printf("Pattern 9_2 is: \n");
    for (int i = 1; i <= n; i++) {
        int spaces = n - i;
        for (int k = 1; k <= spaces; k++) {
            printf(" ");
        }

        int stars = 2 * i - 1;
        for (int k = 1; k <= stars; k++) {
            printf("*");
        }

        printf("\n");
    }

    for (int i = 2; i <= n; i++) {
        int spaces = i - 1;
        for (int k = 1; k <= spaces; k++) {
            printf(" ");
        }

        int stars = 2 * n - (2 * i - 1);
        for (int k = 1; k <= stars; k++) {
            printf("*");
        }

        printf("\n");
    }
}


void pattern10(int n) {
    printf("Pattern 10 is: \n");
    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= i; j++) {
            printf("* ");
        }
        printf("\n");
    }

    for (int i = 1; i <= n; i++) {
        for (int j = n-1; j >= i; j--) {
            printf("* ");
        }
        printf("\n");
    }
}

void pattern10_2(int n) {
    printf("Pattern 10_2 is: \n");
    for (int i = 1; i <= 2*n-1; i++) {
        int stars = i;
        if (i > n) stars = 2*n - i;
        for (int j = 1; j <= stars; j++) {
            printf("*");
        }
        printf("\n");
    }
}

void pattern11(int n) {
    printf("Pattern 11 is: \n");
    int start = 1;
    for (int i = 0; i < n; i++) {
        if (i % 2 == 0) start = 1;
        else start = 0;
        
        for (int j = 0; j <= i; j++) {
            printf("%d ", start);
            start = 1 - start;
        } 
        printf("\n");
    }
}

void pattern12(int n) {
    printf("Pattern 12 is: \n");
    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= i; j++) {
            printf("%d", j);

        }
        int spaces = 2 * n - 2 * i;
        for (int j = 1; j <= spaces; j++) {
            printf(" ");
        }
        
        for (int j = i; j >= 1; j--) {
            printf("%d", j);
        }
        printf("\n");
    }
}

void pattern13(int n) {
    printf("Pattern 13 is: \n");
    int cnt = 1;
    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= i; j++) {
            printf("%d ", cnt);
            cnt++;
        }
        printf("\n");
    }
}

void pattern14(int n) {
    printf("Pattern 14 is: \n");
    for (int i = 1; i <= n; i++) {
        char ch = 'A';
        for (int j = 1; j <= i; j++) {
            printf("%c ", ch);
            ch++;
        }
        printf("\n");
    }
}

void pattern15(int n) {
    printf("Pattern 15 is: \n");
    for (int i = 1; i <= n; i++) {
        char ch = 'A';
        for (int j = n; j >= i; j--) {
            printf("%c ", ch);
            ch++;
        }
        printf("\n");
    }
}
 
void pattern16(int n) {
    printf("Pattern 16 is: \n");
    for (int i = 1; i <= n; i++) {
        char ch = 'A';
        for (int j = 1; j <= i; j++) {
            printf("%c ", ch + i - 1);
        }
        printf("\n");
    }
}

void pattern17(int n) {
    printf("Pattern 17 is: \n");
    for (int i = 1; i <= n; i++) {
        int spaces = n - i;
        for (int j = 1; j <= spaces; j++) {
            printf(" ");
        }
        char ch = 'A';
        int alpha = 2*i - 1;
        for (int j = 1; j <= alpha; j++) {
            printf("%c", ch);
            if (j < (alpha+1)/2) {
                ch++;
            }
            else ch--;
        }

        printf("\n");
    }
}

void pattern18(int n) {
    printf("Pattern 18 is: \n");
    for (int i = 1; i <= n; i++) {
        char ch = 'A' + n - i;
        for (int j = 1; j <= i; j++) {
            printf("%c", ch);
            ch++;
        }
        printf("\n");
    }
}

void pattern19(int n) {
    printf("Pattern 19 is: \n");
    for (int i = 0; i < n; i++) {
        int stars = n - i;
        for (int j = 0; j < n - i; j++) {
            printf("*");
        }

        int spaces = 2 * i;
        for (int j = 0; j < spaces; j++) {
            printf(" ");
        }

        for (int j = 0; j < n - i; j++) {
            printf("*");
        }    
        printf("\n");
    }

    for (int i = 0; i < n; i++) {
        int stars = i + 1;
        for (int j = 0; j < stars; j++) {
            printf("*");
        }
        int spaces = 2*n - 2*(i+1);
        for (int j = 0; j < spaces; j++) {
            printf(" ");
        }

        for (int j = 0; j < stars; j++) {
            printf("*");
        }
        printf("\n");
    }
}


void pattern19_2(int n) {
    printf("Pattern 19_2 is: \n");
    for (int i = 0; i < n; i++) {
        int stars = n - i;
        for (int j = 0; j < n - i; j++) {
            printf("*");
        }

        int spaces = 2 * i;
        for (int j = 0; j < spaces; j++) {
            printf(" ");
        }

        for (int j = 0; j < n - i; j++) {
            printf("*");
        }    
        printf("\n");
    }

    for (int i = 1; i < n; i++) {
        int stars = i + 1;
        for (int j = 0; j < stars; j++) {
            printf("*");
        }
        int spaces = 2*n - 2*(i+1);
        for (int j = 0; j < spaces; j++) {
            printf(" ");
        }

        for (int j = 0; j < stars; j++) {
            printf("*");
        }
        printf("\n");
    }
}

void ExtraPattern23(int n) {
    printf("Pattern 23 is: \n");
    int cnt = 1;
    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= i; j++) {
            printf("%d ", cnt * cnt);
            cnt++;
        }
        printf("\n");
    }
}

void ExPattern24(int n) {
    printf("Pattern 24 is: \n");
    for (int i = 1; i <= n; i++) {
        int stars = i;
        for (int j = 1; j <= i; j++) {
            printf("*");
        }
        printf("\n");
    }

    for (int i = n-1; i >= 1; i--) {
        int stars = i; 
        for (int j = 1; j <= stars; j++) {
            printf("*");
        }
        printf("\n");
    }

}

void ExPattern25(int n) {
    for (int i = 1; i <= n; i++) {
        // Print leading spaces
        for (int space = 1; space <= n - i; space++) {
            printf(" ");
        }

        // Print pattern
        for (int j = 1; j <= 2 * i - 1; j++) {
            // First row and last row should be full
            if (i == n || j == 1 || j == 2 * i - 1) {
                printf("*");
            } else {
                printf(" ");
            }
        }

        printf("\n");
    }
}

int main() {
    int n = 5;
    pattern1(n);
    pattern2(n);
    pattern3(n);
    pattern4(n);
    pattern5(n);
    pattern6(n);
    pattern7(n);
    pattern8(n);
    pattern9(n);
    pattern9_2(n);
    pattern10(n);
    pattern10_2(n);
    pattern11(n);
    pattern12(n);
    pattern13(n);
    pattern14(n);
    pattern15(n);
    pattern16(n);
    pattern17(n);
    pattern18(n);
    pattern19(n);
    pattern19_2(n);

    ExtraPattern23(n);
    ExPattern24(n);
    ExPattern25(n);

    return 0;
}
