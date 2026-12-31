import java.util.Scanner; // scanner class

public class Diamond {          
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int rows;

        // This prints outs, then the scanner allows user to input a number (1-19)
        while (true) {
            System.out.print("Enter an odd number between 1 and 19 to specify the number of rows in the diamond: ");
            rows = scanner.nextInt();

            if (rows >= 1 && rows <= 19 && rows % 2 != 0) { // 1 - 19 and if its not even 
                break;                         
            } else {
                System.out.println("Invalid input. Please enter an odd number between 1 and 19.");
            }
        }

        // upper half w middle
        for (int i = 1; i <= rows; i += 2) {            // outer for loop i = i + 2 bc 1, 3, 5, ...
            for (int j = 0; j < (rows - i) / 2; j++) System.out.print(" "); // (row - i) for the spaces and / 2 for both sides
            for (int j = 0; j < i; j++) System.out.print("*"); // this just prints the stars
            System.out.println();
        }

        // lower half
        for (int i = rows - 2; i >= 1; i -= 2) {  // outer for loop i = i - 2 for lower half going down
            for (int j = 0; j < (rows - i) / 2; j++) System.out.print(" ");
            for (int j = 0; j < i; j++) System.out.print("*");
            System.out.println();
        }

        scanner.close();       // always close scanner class when done
    }
}                            
//Yousif Elia