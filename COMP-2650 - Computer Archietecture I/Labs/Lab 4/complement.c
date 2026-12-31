/* complement.c */
#include "logic.h"      /* needs func_not */
#include "complement.h"
#define MAX 8

void func_1s_comp(int a[], int r[]){
    func_not(a,r);      /* reuse NOT */
}

/* normal 2’s complement: 1’s complement + 1 (ripple-carry) */
void func_2s_comp(int a[], int r[]){
    func_not(a,r);
    /* add binary 1 */
    int carry = 1;
    for(int i=MAX-1;i>=0;i--){
        int sum   = r[i] + carry;
        r[i]      = sum % 2;
        carry     = sum / 2;
    }
}

/* “star” version from Lab03: flip bits up to first 1 (no ripple) */
void func_2s_comp_star(int a[], int r[]){
    int found1 = 0;
    for(int i=MAX-1;i>=0;i--){
        if(found1)          r[i] = 1 - a[i];
        else {
            r[i] = a[i];
            if(a[i]==1) found1 = 1;
        }
    }
}
