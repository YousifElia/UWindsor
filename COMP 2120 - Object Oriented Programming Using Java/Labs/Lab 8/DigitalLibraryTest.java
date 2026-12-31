import com.sun.tools.javac.util.*;

public class DigitalLibraryTest {
    public static void main(String[] args) {
        DigitalLibrary<Book> bookLib = new DigitalLibrary<>();

        Book b1 = new Book("Harry Potter", "Fantasy", 1997, 5, "J.K. Rowling", "11111111111");
        Book b2 = new Book("The Hobbit", "Fantasy", 1937, 4, "J.R.R. Tolkien", "222222222222");
        Book b3 = new Book("Clean Code", "Programming", 2008, 5, "Robert C. Martin", "3333333333");
        Book b4 = new Book("The Art of War", "Philosophy", 500, 3, "Sun Tzu", "4444444444");

        bookLib.addMedia(b1);
        bookLib.addMedia(b2);
        bookLib.addMedia(b3);
        bookLib.addMedia(b4);
        bookLib.addMedia(b1);

        System.out.println("All Books:");
        for (Book b : bookLib.getAllItems()) {
            System.out.println(b);
        }
  
        System.out.println("\nSearch for 'Harry Potter':");
      //  List<Book> found = bookLib.searchByTitle("Harry Potter");           USE ARRAYLIST
        System.out.println(found != null ? found : "Book not found!");

       
        System.out.println("\nOnly Fantasy Books:");
        for (Book b : bookLib.filterByGenre("Fantasy")) {
            System.out.println(b);
        }
 
        bookLib.sortByTitle();
        System.out.println("\nBooks Sorted by Title:");
        for (Book b : bookLib.getAllItems()) {
            System.out.println(b);
        }
       
        bookLib.sortByYear();
        System.out.println("\nBooks Sorted by Year:");
        for (Book b : bookLib.getAllItems()) {
            System.out.println(b);
        }

        bookLib.sortByRating();
        System.out.println("\nBooks Sorted by Rating (High to Low):");
        for (Book b : bookLib.getAllItems()) {
            System.out.println(b);
        }

        System.out.println("\nRemoving 'The Hobbit'...");
        boolean removed = bookLib.removeMedia(b2);
        System.out.println("Removing... " + (removed ? "Removed Succesfully!" : "Removed Unsuccesfully!"));

        System.out.println("\nBooks After Removal:");
        for (Book b : bookLib.getAllItems()) {
            System.out.println(b);
        }
    }
}
