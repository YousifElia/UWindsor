class Podcast extends Media {
	private String host;
	private int episodeCount;
	
    public Podcast(String title, String genre, int year, int rating, String host, int episodeCount) {
        super(title, genre, year, rating);
        this.host = host;
        this.episodeCount = episodeCount;
    }

    public String toString() {
        return super.toString() + " | Host: " + host + " | Episodes: " + episodeCount;
    }
	
	
	
}
