public class Book extends LibraryItem implements Loanable {
    private String author;
    private boolean isAvailable; // boolean

    public Book(String title, int year, String author) {
        super(title, year); // calls the LibraryItem constr.
        this.author = author;
        this.isAvailable = true; //set to true by default
    }
   
    public void getItemDetails() {
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Year: " + year);
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
    }
   
    public void checkout() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Book is available. (You took it) ");
        } else {
            System.out.println("Book is not availabe.");
        }
    }

    public void returnitem() {
        isAvailable = true;
        System.out.println("Book has been returned.");
    }

}
