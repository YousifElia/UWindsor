class Movie extends Media{
	private String director;
	private int duration;
	private String mpaaRating;
	
    public Movie(String title, String genre, int year, int rating, String director, int duration, String mpaaRating) {
        super(title, genre, year, rating); // handles the media part
        this.director = director;
        this.duration = duration;
        this.mpaaRating = mpaaRating;
    }

    public String toString() {
        return super.toString() + " | Director: " + director + " | Duration: " + duration + "min | Rating: " + mpaaRating;
    }

}
