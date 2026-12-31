#include <stdio.h>
#include "logic.h"
#include "complement.h"
#include "conversion.h"
#define MAX 8

// this is a healper function to read a single bit from the user
int read_bit(const char *prompt){
    int b;
    while(1){
        printf("%s",prompt);
        if(scanf("%d",&b)==1 && (b==0||b==1)) return b;
        printf("Only 0 or 1 allowed please try again.\n");
        while(getchar()!='\n');              
    }
}

void read_byte(int arr[], const char *name){
    for(int i=0;i<MAX;i++){
        char p[20];
        sprintf(p,"%s%d = ",name,i);
        arr[i]=read_bit(p);
    }
}

int main(void){
    setbuf(stdout,NULL);
    int keepRunning = 1;
    while(keepRunning){
        //menu
        printf("\nEnter the command number:\n");
        printf("0) Exit\n1) AND\n2) OR\n3) NOT\n4) 1's complement\n5) 2's complement\n6) 2's complement*\n> ");
        int cmd; scanf("%d",&cmd);

        if(cmd==0){ keepRunning=0; break; }

        int x[MAX]={0}, y[MAX]={0}, z[MAX]={0};

        // inputs
        if(cmd==1||cmd==2){                     // needs two operands 
            read_byte(x,"x");
            read_byte(y,"y");
        }else{
            read_byte(x,"x");
        }

        // do operation
        switch(cmd){
            case 1: func_and(x,y,z);        break;
            case 2: func_or (x,y,z);        break;
            case 3: func_not(x,z);          break;
            case 4: func_1s_comp     (x,z); break;
            case 5: func_2s_comp     (x,z); break;
            case 6: func_2s_comp_star(x,z); break;
            default: printf("Invalid command\n"); continue;
        }

      // Output base here
        printf("Enter the output base:\n1) Binary\n2) Octal\n3) Decimal\n4) Hexadecimal\n> ");
        int base; scanf("%d",&base);
        printf("Result: ");
        switch(base){
            case 1: print_binary    (z); break;
            case 2: to_octal        (z); break;
            case 3: to_decimal      (z); break;
            case 4: to_hexadecimal  (z); break;
            default: printf("Invalid base\n");
        }
    }
    return 0;
}
