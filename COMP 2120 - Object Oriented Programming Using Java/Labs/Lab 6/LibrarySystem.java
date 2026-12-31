public class LibrarySystem {
    // This method accepts any LibraryItem (Book, Magazine, DVD)
    public static void processLibraryItem(LibraryItem item) { //poly
        System.out.println("Processing Item:");
        item.getItemDetails(); // shows details for any item

        if (item instanceof Loanable) { 
            System.out.println("This item is loanable.");
            Loanable loanableItem = (Loanable) item;
            loanableItem.checkout();
            loanableItem.returnitem();
        } else {
            System.out.println("This item is not loanable.");
        }

        System.out.println("---------------------------");
    }

    public static void main(String[] args) { //main method to print book, mag, dvd
        Book book = new Book("Harry Potter", 1997, "J.K. Rowling");
        Magazine magazine = new Magazine("National Geographic", 2023, "Science");
        Dvd dvd = new Dvd("Inception", 2010, 148);

        processLibraryItem(book);
        processLibraryItem(magazine);
        processLibraryItem(dvd);
    }
}
