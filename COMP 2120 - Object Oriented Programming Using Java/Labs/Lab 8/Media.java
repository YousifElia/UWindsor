
public class Media {
	private String title;
	private String genre;
	private int year;
	private int rating;

	public Media(String title, String genre, int year, int rating) { // construc.
		this.title = title;
		this.genre = genre;
		this.year = year;
		this.rating = rating;
	}
	
	public String getTitle() { // getters
	    return title;
	}
	
	public String getGenre() {
	    return genre;
	}
	
	public int getYear() {
	    return year;
	}
	
	public int getRating() {
	    return rating;
	}
	
	public void setRating(int rating) { //setter
	    this.rating = rating;
	}
	
	public String toString() { // prints out the media info 
	    return title + " (" + year + ") - " + genre + " [" + rating + " stars ]";
	}









}