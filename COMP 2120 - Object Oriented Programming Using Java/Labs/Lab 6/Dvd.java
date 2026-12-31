public class Dvd extends LibraryItem implements Loanable { //inher, implements must have loanable interface
    private int duration; // how long the dvd is in minutes
    private boolean isAvailable;

    public Dvd(String title, int year, int duration) {
        super(title, year);
        this.duration = duration;
        this.isAvailable = true;
    }

   
    public void getItemDetails() {
        System.out.println("DVD Title: " + title);
        System.out.println("Duration: " + duration + " minutes");
        System.out.println("Year: " + year);
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
    }

 //Override 
    public void checkout() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("DVD is availabe and ready.");
        } else {
            System.out.println("DVD is not currently availabe.");
        }
    }

//Override
    public void returnitem() {
        isAvailable = true;
        System.out.println("DVD has been returned.");
    }
}
