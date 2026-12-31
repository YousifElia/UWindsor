// conversion.c
#include <stdio.h>
#include <math.h>
#include "conversion.h"
#define MAX 8

void print_binary(int a[]){
    for(int i=0;i<MAX;i++) printf("%d",a[i]);
    printf("\n");
}

// group bits 3by3
void to_octal(int a[]){
    int value = 0, place = 1;
    for(int i=MAX-1;i>=0;i-=3){
        int chunk = a[i] + 2*(i>0?a[i-1]:0) + 4*(i>1?a[i-2]:0);
        value += chunk * place;
        place *= 8;
    }
    printf("%o\n", value);   // safe: value <= 255
}

// sumation bit 
void to_decimal(int a[]){
    int value = 0;
    for(int i=0;i<MAX;i++) value = value*2 + a[i];
    printf("%d\n", value);
}

// group bits 4by4
void to_hexadecimal(int a[]){
    int value = 0;
    for(int i=0;i<MAX;i++) value = value*2 + a[i];
    printf("%X\n", value);   // upper-case hex
}
