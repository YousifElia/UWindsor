class Book extends Media{
	private String author;
	private String ISBN; // this is the bar code
 // inheritance

	public Book(String title, String genre, int year, int rating, String author, String ISBN) {
	    super(title, genre, year, rating);
	    this.author = author;
	    this.ISBN = ISBN;
	}
	
	public String getAuthor() {
	    return author;
	}
	
	public String getIsbn() {
	    return ISBN;
	}
	
	public String toString() {
	    return super.toString() + " | Author: " + author + " | ISBN: " + ISBN;
	}

}