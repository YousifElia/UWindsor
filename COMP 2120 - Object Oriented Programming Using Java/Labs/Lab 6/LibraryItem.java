//blueprint for all library items

public abstract class LibraryItem {
    protected String title; // the name of the item
    protected int year;     // when it was made or published

    // Constr.
    public LibraryItem(String title, int year) {
        this.title = title;
        this.year = year;
    }

    // Abstract method = must be implemented by child classes like Book, Magazine, DVD
    public abstract void getItemDetails();
}	
