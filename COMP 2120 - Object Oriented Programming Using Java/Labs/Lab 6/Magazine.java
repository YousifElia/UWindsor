public class Magazine extends LibraryItem {
    private String genre; //encap

    public Magazine(String title, int year, String genre) { //inheritance 
        super(title, year);
        this.genre = genre;
    }

    //Override
    public void getItemDetails() { //polymorphism
        System.out.println("Magazine Title: " + title);
        System.out.println("Genre: " + genre);
        System.out.println("Year: " + year);
        System.out.println("Note: Magazines cannot be loaned.");
    }
}
