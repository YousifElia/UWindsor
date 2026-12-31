/**
 * Date class to store and work with date values
 * Format: DD/MM/YYYY or MMM DD, YYYY
 * Author: Yousif
 */

public class Date {
    private int day; //encapsulation (instance var.)
    private int month;
    private int year;

    //Constructor
    public Date(int day, int month, int year) {
        this.day = day; //use the declare var.
        this.month = month;
        this.year = year;
    }

    // Copy constructor
    public Date(Date otherDate) {
        this.day = otherDate.day;
        this.month = otherDate.month;
        this.year = otherDate.year;
    }

   
    public Date(String input) {
        if (input.contains("/")) {
            String[] parts = input.split("/"); //  DD/MM/YYYY, split it into three parts
            if (parts.length == 3) {
                this.day = Integer.parseInt(parts[0].trim());
                this.month = Integer.parseInt(parts[1].trim());
                this.year = Integer.parseInt(parts[2].trim());
            } else {
                System.out.println("Invalid format. Please use DD/MM/YYYY.");
            }
        } else if (input.contains(" ")) {
            String[] parts = input.split(" ");
            if (parts.length == 3) {
                String monthStr = parts[0].toLowerCase().trim(); // converting strings to numbers + trimming
                String dayStr = parts[1].replace(",", "").trim();
                String yearStr = parts[2].trim();

                int monthNum = switch (monthStr) {
                    case "jan" -> 1; case "feb" -> 2; case "mar" -> 3; case "apr" -> 4;
                    case "may" -> 5; case "jun" -> 6; case "jul" -> 7; case "aug" -> 8;
                    case "sep" -> 9; case "oct" -> 10; case "nov" -> 11; case "dec" -> 12;
                    default -> -1;
                };

                if (monthNum == -1) {
                    System.out.println("Invalid month name. ex. jun = June");
                } else {
                    this.month = monthNum;
                    this.day = Integer.parseInt(dayStr);
                    this.year = Integer.parseInt(yearStr);
                }
            } else {
                System.out.println("Invalid format. Use MMM DD, YYYY.");
            }
        } else {
            System.out.println("Incorrect Format.");
        }
    }

    // Compare two Date objects
    public boolean equals(Date otherDate) {
        return this.day == otherDate.day &&
               this.month == otherDate.month &&
               this.year == otherDate.year;
    }

    // Getters
    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }
}
