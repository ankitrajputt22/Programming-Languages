// // #include <stdio.h>

// // int main() {
// //     FILE *fp;
// //     fp = fopen("4_File.txt", "w");
// //     if (fp == NULL) {
// //         printf("Unable to find file. \n");
// //         return 1;
// //     }

// //     // char ch = fscanf(fp, "%c", &ch);
// //     // printf("character = %c \n", ch);
    
// //     fprintf(fp, "%c", 'A');
// //     fprintf(fp, "%c", 'A');
// //     fprintf(fp, "%s", "mynameislakhan");
// //     fputs("\nwhat is my name", fp);
// //     fclose(fp);

// //     fp = fopen("4_File.txt", "w+");
// //     fprintf(fp, "%s %c %d", "aman", 'i', 747);
// //     fputc('7', fp);

// //     char ch;
// //     while((ch = fgetc(fp)) != EOF) {
// //         printf("%c\n", ch);
// //     }



// //     // int a;
// //     // a = 12,23;
// //     // int b, c;
// //     // b = (12,13);
// //     // c = 12, 13;
// //     // printf("%d ", a);
// //     // printf("%d ", b);
// //     // printf("%d ", c);

// //     // char ch = 'a';
// //     // printf("%d", (int)ch);

// //     // int x = 10;
// //     // switch(x) {
// //     //     default: printf("hiii\n");
// //     //     case 10: printf("byee \n");
      
// //     // }

// //     // int a;
// //     // switch(a) {  // Assigns 1 to 'a' and switches on value 1
// //     //     case 1 < 9:
// //     //         printf("%d", 9);
// //     // }
// //     // // printf("Hello world I \r am \f san \v ying ");
// //     // char x = getchar();
// //     // putchar(x);

// //     // register int i = 0;
// //     // for (int i = 0; i < 6; i++) {
// //     //     printf("%d ", i);
// //     // }
 
    
    

    


// //     return 0;
// // }



// #include <stdio.h>
// #include <stdlib.h>

// int main() {
//     FILE *file;
//     char text[1000];
//     char input[1000];

//     // Writing to file
//     file = fopen("example.txt", "w");
//     if (file == NULL) {
//         printf("Error opening file for writing!\n");
//         return 1;
//     }

//     printf("Enter text to write to file (max 1000 characters):\n");
//     scanf(" %[^\n]", input); // Reads entire line including spaces

//     fprintf(file, "%s", input);
//     fclose(file);
//     printf("Text written to file successfully.\n\n");

//     // Reading from file
//     file = fopen("example.txt", "r");
//     if (file == NULL) {
//         printf("Error opening file for reading!\n");
//         return 1;
//     }

//     printf("Contents of the file:\n");
//     int ch;
//     printf("%c \n", fgetc(file));
//     // while (fgets(text, sizeof(text), file) != NULL) {
//     //     printf("%s", text);
//     // }
//     while ((ch = fgetc(file)) != EOF) {
//         printf("%c ", ch);
//         ch = fgetc(file);
//     }

//     fclose(file);
//     return 0;
// }













// #include <stdio.h>
// #include <stdlib.h>

// int main() {
//     FILE *fp;
//     int ch;  // fgetc() returns int, not char (to handle EOF correctly)

//     // Open file in WRITE mode first to write text
//     fp = fopen("example.txt", "w");
//     if (fp == NULL) {
//         printf("\nUnable to open file for writing\n");
//         exit(0);
//     }

//     // Write some text to the file
//     fprintf(fp, "This is a sample text for AKTU file handling.\n");
//     fclose(fp);

//     // Now reopen the file in READ mode
//     fp = fopen("example.txt", "r");
//     if (fp == NULL) {
//         printf("\nUnable to open file for reading\n");
//         exit(0);
//     }

//     // Read and print the file content character by character
//     printf("File content:\n");
//     while ((ch = fgetc(fp)) != EOF) {
//         printf("%c", ch);
//     }

//     fclose(fp);
//     return 0;
// }




// // Program in C to write some text into a file "example.txt" and then read this text and display on console
// // using file handling (AKTU 2019-20)

// #include <stdio.h>
// #include <stdlib.h>

// int main() {
//     FILE *fp;
//     char text[1000];
//     int ch;

//     /* Writing to file */
//     fp = fopen("example.txt", "w");
//     if (fp == NULL) {
//         printf("Error opening file for writing!\n");
//         return 1;
//     }

//     printf("Enter text to write to file (press Enter when done):\n");
//     scanf(" %[^\n]", text); // Reads input with spaces

//     fprintf(fp, "%s", text);
//     fclose(fp);
//     printf("Text written to file successfully.\n\n");

//     /* Reading from file */
//     fp = fopen("example.txt", "r");
//     if (fp == NULL) {
//         printf("Error opening file for reading!\n");
//         return 1;
//     }

//     printf("File contents:\n");
//     while((ch = fgetc(fp)) != EOF) {
//         printf("%c", ch);
//     }

//     fclose(fp);
//     return 0;
// }




// Program to r e a d content o f a n existing file a n d display numbers of characters, blanks, tabs and
// newlines in the file..(AKTU 2019-20) 

// #include <stdio.h>
// #include <stdlib.h>

// int main() {
//     FILE *fp;
//     char filename[100];
//     int ch, chars = 0, blanks = 0, tabs = 0, newlines = 0;

//     fp = fopen("example.txt", "r");
//     if (fp == NULL) {
//         printf("Error opening file %s\n", "example.txt");
//         return 1;
//     }

//     while ((ch = fgetc(fp)) != EOF) {
//         chars++;
        
//         if (ch == ' ') blanks++;
//         else if (ch == '\t') tabs++;
//         else if (ch == '\n') newlines++;
//     }

//     fclose(fp);

//     printf("\nFile Analysis Results:\n");
//     printf("Total characters: %d\n", chars);
//     printf("Blank spaces: %d\n", blanks);
//     printf("Tabs: %d\n", tabs);
//     printf("Newlines: %d\n", newlines);

//     return 0;
// }



// Program t o r e a d content o f a n existing file a n d display numbers o f words and lines i n that
// file..(AKTU 2022-23)

// #include <stdio.h>
// #include <ctype.h> // For isspace()

// int main() {
//     FILE *fp = fopen("example.txt", "r");
//     if (fp == NULL) {
//         printf("Error: File 'example.txt' not found!\n");
//         return 1;
//     }

//     int words = 0, lines = 1; // Start lines at 1 (even if no newline)
//     int in_word = 0;          // 0 = outside word, 1 = inside word
//     int ch;

//     while ((ch = fgetc(fp)) != EOF) {
//         if (ch == '\n') lines++;

//         if (ch == ' ' || ch == '\t' || ch == '\n' || ch == '\0') {
//             words++;
//         }
//     }

//     fclose(fp);

//     printf("Analysis of 'example.txt':\n");
//     printf("Words: %d\nLines: %d\n", words, lines);
//     return 0;
// }




//Program i n C t o write multiple lines in a text file.(AKTU 2023-24)
//

#include <stdio.h>
#include <stdlib.h>

int main() {
    FILE *fp;
    char line[1000];
    int n;

    fp = fopen("multiline.txt", "w");
    if (fp == NULL) {
        printf("Error creating file!\n");
        return 1;
    }

    printf("Enter number of lines to write: ");
    scanf("%d", &n);
    getchar(); // Consume newline left by scanf

    printf("Enter %d lines of text:\n", n);
    for (int i = 0; i < n; i++) {
        fgets(line, sizeof(line), stdin);
    
        fprintf(fp, "%s", line);
    }

    fclose(fp);
    printf("\n%d lines written to 'multiline.txt'.\n", n);
    return 0;
}