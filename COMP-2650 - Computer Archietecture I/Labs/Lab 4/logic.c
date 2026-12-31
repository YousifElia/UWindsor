//logic.c
#include "logic.h"
#define MAX 8
void func_and(int a[], int b[], int r[]){
    for(int i=0;i<MAX;i++) r[i] = a[i] & b[i];
}
void func_or (int a[], int b[], int r[]){
    for(int i=0;i<MAX;i++) r[i] = a[i] | b[i];
}
void func_not(int a[],            int r[]){
    for(int i=0;i<MAX;i++) r[i] = 1 - a[i];   // invert 0,1 
}
