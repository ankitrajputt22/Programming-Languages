// // fApna College Ch1.. Variables, Data type and Input/Output..........................................................
// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// #include <stdio.h>   //pre processor directive

// int main () {
//     //Compilation Process....................
//     //Variables........................ //boolean and string data types are not present in C
//     int number = 45;
//     char star = '*';

//     //Data types.......................
//     //Constants.......................
//     //Keywords, program structure, comments.........................
//     //Output.......................
//     printf("Kuch bhi \n");
//     printf("hello Ankit Rajput \n");
//     printf("Number is %d \n", number);  //format specifiers

//     //Input............................
//     int age;
//     printf("Enter Age: \n");
//     scanf("%d", &age);
//     printf("Age is : %d \n", age);  


//     return 0;
// }


// //Practice Problems........................................................................
// #include <stdio.h>

// int main() {
//     //sum of two numbers
//     int a, b;
//     printf("Enter a: ");
//     scanf("%d", &a);

//     printf("Enter b: ");
//     scanf("%d", &b);

//     int sum = a + b;
//     printf("a + b = %d \n", sum);
//     printf("a + b = %d \n", a + b);

//     float c;
//     printf("Enter Value of c: ");
//     scanf("%f", &c);
//     printf("Area of square having side c is %.3f \n", c * c);
//     printf("Area of circle having radius c is %.3f \n", 3.14 * c * c);
//     return 0;
// }


//Ch2.... Instructions and Operators...................................................................@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// #include <stdio.h>
// #include <math.h>

// int main() {
//     int a = 9, b = 2;
//     printf("Working of pow function: %f \n", pow(a, b));
//     printf("-15 %% 5 = %d \n", -15%4);  //Modular operator works only for integers

//     int i = 1.33333;
//     printf("Warning: implicit conversion from 'double' to 'int' changes value from 1.33333 to %d \n", i);
//     //conversion: 1-Implicit   2-Explicit
//     int z = (int)4.4444;
//     printf("Explicit conversion will not give error: %d \n", z);

//     int x, y = x;
//     return 0;
// }






//ch8..Strings.....@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// #include <stdio.h>
// #include <string.h>

// void salting(char str[]) {
//     char salt[] = "123";
//     char newPass[200];
    
//     strcpy(newPass, str);
//     strcat(newPass, salt);

//     printf("After salting pass is: %s \n", newPass);
// }

// int my_strlen(char arr[]) {
//     int cnt = 0;
//     int cnt2 = 0;
//     for (int i = 0; arr[i] != '\0'; i++) {
//         cnt++;
//     }
//     while(arr[cnt2] != '\0') {
//         cnt2++;
//     }

//     return cnt2;
// }

// void my_strcpy(char arr[], char cpy[]) {
//     int i = 0;
//     while (cpy[i] != '\0') {
//         arr[i] = cpy[i];
//         i++;
//     }
//     arr[i] = '\0';  // important: mark the end of string
// }

// void my_strcat(char s1[], char s2[]) {
//     int i = 0;
//     while (s1[i] != '\0') {
//         i++;
//     }
//     int j = 0;
//     while (s2[j] != '\0') {
//         s1[i] = s2[j];
//         i++;
//         j++;
//     }
//     s1[i] = '\0';  // Add this line to properly terminate the string
// }

// int my_strcmp(char s1[], char s2[]) {
//     int i = 0;

//     while (s1[i] != '\0' && s2[i] != '\0') {
//         if (s1[i] != s2[i])
//             return s1[i] - s2[i];
//         i++;
//     }

//     // If one string ends, return the difference of characters
//     return s1[i] - s2[i];
// }

// void my_strrev(char str[]) {
//     int len = strlen(str);
//     for (int i = 0; i < len / 2; i++) {
//         // swap characters at positions i and len - i - 1
//         char temp = str[i];
//         str[i] = str[len - i - 1];
//         str[len - i - 1] = temp;
//     }
// }

// int main() {
//     // char name[100] = {'A', 'N', 'K', '\0'};  //cannot be reinitialized
//     // // char name2[] = "Ankit Rajput";
//     // // char name1[100];
//     // // char name3[100];
//     // // // gets(name1);
//     // // // puts(name1);
//     // // fgets(name3, 100, stdin);
//     // // puts(name3);

//     // char *string = "Ankit Rajput";  // can be reinitialized
//     // puts(string);
//     // string = "Raaz rajput";   
//     // puts(string);
//     // printf("size of name is: %lu \n", strlen(name));   //the strlen() function in C and C++ does not include the null terminator ( \0 ) when calculating the length of a string. It returns the number of characters before the null terminator. 
//     // printf("size of name is: %lu \n", sizeof(name) / sizeof(name[0])); // also include \0

//     // printf("size of name using myStrLen: %d \n", my_strlen(name));

//     // char name99[] = "Raaz rajput hu me";
//     // char *cpy = "Ankit";
//     // strcpy(name99, cpy); 
//     // printf("Strcpy will do the work: %s \n", name99);
//     // char name00[] = "Only";
//     // my_strcpy(name00, cpy);
//     // printf("MyStrcpy will do the work: %s \n", name00);

//     // char s1[100] = "Ankit ";
//     // char s2[100] = "Rajput ";
//     // strcat(s1, s2);
//     // printf("strcat function: %s \n", strcat(s2, s1));
//     // char s3[100] = "Ankit hu me ";
//     // char s4[100] = "Rajput.";
//     // printf("my_strcat function: %s \n", strcat(s3, s4));
//     // printf("strcmp function: %d\n", strcmp(s3, s4));
//     // printf("my_strcmp function: %d\n", strcmp(s3, s4));



//     // // this act as fgets function
//     // char str8[5];
//     // printf("Enter a string: ");
//     // char ch;
//     // int i = 0;
//     // while (ch != '\n') {  // prevent overflow
//     //     scanf("%c", &ch);
//     //     if (ch != '\n') {
//     //         str8[i] = ch;
//     //         i++;
//     //     }
//     // }
//     // str8[i] = '\0';
//     // printf("%lu \n", strlen(str8));
//     // printf("%d \n", i);
//     // puts(str8);


//     // char str10[100];
//     // fgets(str10, 100, stdin);
//     // salting(str10);

//     // char *str11 = "hello world";   //store string in memory and the assigned address is stored in char pointer str11
//     // printf("%p\n", str11);

//     // // char arr3[100];
//     // // arr3 = "Ankit";   // ❌ Invalid because arrays are not assignable
//     // char arr3[100];
//     // char arr4[100];
//     // fgets(arr4, 100, stdin);
//     // // Remove trailing newline if present
//     // arr4[strcspn(arr4, "\n")] = '\0';  //Important part of the string @@@@@@@@@@@@@@@@@@@@@@
//     // printf("%lu \n", strlen(arr4));

//     // strcpy(arr3, "Ankit");
//     // printf("%s \n", arr3);

    
//     // char str12[100];
//     // scanf("%[^\n]", str12);
//     // puts(str12);
//     // printf("%lu \n", strlen(str12)); 

//     // my_strrev(str12);
//     // puts(str12);

//     return 0;
// }



//ch..9....Structures...@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// #include <stdio.h>
// #include <string.h>

// // user defined
// struct student {
//     int roll;
//     float cgpa;
//     char name[100];
// };

// int main() {
//     struct student s1;
//     s1.roll = 1664;
//     s1.cgpa = 9.2;
//     // s1.name = "shraddha";  // Not allowed in C   //In C, you cannot directly assign a string (like "shraddha") to a 
//     //character array after its declaration. In C, character arrays don’t support assignment after declaration.
//     //Instead, you must copy the string using a function like strcpy().
//     strcpy(s1.name, "shraddha");  // Correct way to assign string to char array 

//     printf("student name = %s\n", s1.name);


//     struct student cs[100];
//     cs[0].roll = 1;
//     cs[0].cgpa = 7.99;
//     strcpy(cs[0].name, "Ankit");
//     printf("name: %s \n", cs[0].name);
    
//     struct student s3 = {123, 9.0, "Ankit"};
//     printf("%f\n", s3.cgpa);

//     return 0;
// }



// #include <stdio.h>
// #include <string.h>

// union Books {
//     char title[20];
//     char author[100];
//     float price;
//     int pages;
// };

// int main() {
//     union Books book1;
//     strcpy(book1.title, "C Programming");
//     printf("%s\n", book1.title);

//     //strcpy(book1.author, "ABC");
//     printf("%s\n", book1.author);

//     book1.price = 123.99;
//     printf("%f\n", book1.price);

//     book1.pages = 300;
//     printf("%d\n", book1.pages);

//     return 0;
// }



// #include <stdio.h>

// int main() {
//     // int myNum = 15;
//     // //printf(myNum); // Nothing happens like this in C
//     // //int x = y = z = 10;  //This gives error
//     // printf("%i \n", myNum);

//     //char myText = 'Hello';
//     //printf("%c", myText);   //If you try to store more than a single character, it will only print the last character:

//     int x, y, z;
//     x = y = z = 10;

//     float sum = 5 / 2;
//     printf("%f", sum);   //2.000000
//     printf("\n");
//     printf("%F", (float)(5/2));
//     printf("\n");

//     //const int minutesPerHour;
//     //minutesPerHour = 60; // error

//     char greetings[] = {'H', 'e', 'l', 'l', 'o', ' ', 'W', 'o', 'r', 'l', 'd', '!', '\0'};
//     char greetings2[] = "Hello World!";

//     printf("%zu\n", sizeof(greetings));   // Outputs 13
//     printf("%zu\n", sizeof(greetings2));  // Outputs 13
//     return 0;
// }



// #include <stdio.h>

// int main() {
//     // Create a string
//     char firstName[30]; //

//     // Ask the user to input some text (name)
//     printf("Enter your first name and press enter: \n");

//     // Get and save the text
//     scanf("%s", firstName);  //When working with strings in scanf(), you must specify the size of the string/array (we used a very high number, 30 in our example, but at least then we are certain it will store enough characters for the first name), and you don't have to use the reference operator (&).

//     // Output the text
//     printf("Hello %s\n", firstName);

//     int myNumbers[4] = {25, 50, 75, 100};

//     // Get the memory address of the myNumbers array
//     printf("%p\n", myNumbers);

//     // Get the memory address of the first array element
//     printf("%p\n", &myNumbers[0]);

//     // Get the value of the first element in myNumbers
//     printf("%d\n", *myNumbers);
    
//     // Get the value of the second element in myNumbers
//     printf("%d\n", *(myNumbers + 1));

    
//     return 0;
// }




// C preprocessor
// #include <stdio.h>
// void func1();
// void func2();

// // specifying funct1 to execute at start
// #pragma startup func1

// // specifying funct2 to execute before end
// #pragma exit func2

// void func1() { printf("Inside func1()\n"); }
// void func2() { printf("Inside func2()\n"); }
// int main(){
//     void func1();
//     void func2();
//     printf("Inside main()\n");

//     return 0;
// }



// C Pointers...@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@


// #include <stdio.h>

// int main(){
//     // int x = 100;
//     // int* y = &x;
//     // printf("The address of x is %p\n", &x);  // Note: The %p format specifier to print the address in hexadecimal form.
//     // printf("y represents: %p\n", y);
//     // printf("%p \n", &y);
//     // printf("%lu \n", sizeof(y));

//     // int a = 4, *p1 = &a;
//     // printf("sizeof(p1) = %lu, sizeof(*p1) = %lu \n", sizeof(p1), sizeof(*p1));

//     // int c = 9;
//     // int* b = NULL;
//     // printf("here is the null pointer: %p\n", b);

//     // void* v = &c;
//     // printf("%p \n", v);
//     // printf("value at v is: %d\n", *(int*)(v));
//     // int *z = (int *)v;
//     // printf("%p, %p", (int *)v, z);

//     const int d = 9;
//     // // int* d2 = &d;  //  warning: initializing 'int *' with an expression of type 'const int *' discards qualifiers
//     // // printf("%p \n", d2); 
//     const int* d1 = &d;
//     printf("%p \n", d1);
//     d1++;   //allowed

//     int e = 8;
//     int* const e1 = &e;
//     printf("%p \n", e1);
//     // // e1++; //not allowed
//     return 0;
// }




// Dynamic Memory Allocation

// #include <stdio.h>
// #include <stdlib.h>

// int main() {
//     int *p = (int *)malloc(3 * sizeof(int));
//     for (int i = 0; i < 3; i++) {
//         // scanf("%d", p+i);
//         scanf("%d", &p[i]);
 
//     }

//     for (int i = 0; i < 3; i++) {
//         printf("%d ", p[i]);
//     }
//     printf("\n");

//     float *p2 = (float *)calloc(3, sizeof(float));  // continuous allocation

//     p = (int *)realloc(p, 6*sizeof(int));
//     p2 = (float*)realloc(p2, 6*sizeof(float));
//     printf("%d \n", p[0]);


//     return 0;
// }





// #include <stdio.h>

// int main() {
//     char str[100];
//     int i, len = 0, isPalindrome = 1;

//     printf("Enter a string: ");
//     // Read input string
//     scanf("%s", str);  // stops at whitespace

//     // Calculate length manually
//     while (str[len] != '\0') {
//         len++;
//     }

//     // Check palindrome
//     for (i = 0; i < len / 2; i++) {
//         if (str[i] != str[len - i - 1]) {
//             isPalindrome = 0;
//             break;
//         }
//     }

//     if (isPalindrome)
//         printf("'%s' is a palindrome.\n", str);
//     else
//         printf("'%s' is not a palindrome.\n", str);

//     return 0;
// }




#include <stdio.h>
#include <string.h>

// Define structure for student data
struct Student {
    char name[50];
    int roll_no;
    float cgpa;
};

int main() {
    struct Student students[3]; // Array of 5 students
    
    // Input data for 5 students
    printf("Enter details of 5 students:\n");
    for(int i = 0; i < 3; i++) {
        printf("\nStudent %d:\n", i+1);
        
        printf("Name: ");
        scanf(" %[^\n]", students[i].name); // Reads name with spaces
        
        printf("Roll Number: ");
        scanf("%d", &students[i].roll_no);
        
        printf("CGPA: ");
        scanf("%f", &students[i].cgpa);
    }
    
    // Print all student data
    printf("\nStudent Data:\n");
    printf("-------------------------------------------------\n");
    printf("%-20s %-10s %s\n", "Name", "Roll No", "CGPA");
    printf("-------------------------------------------------\n");
    
    for(int i = 0; i < 3; i++) {
        printf("%-20s %-10d %.2f\n", 
               students[i].name, 
               students[i].roll_no, 
               students[i].cgpa);
    }
    
    return 0;
}