import java.util.*;

public class DigitalLibrary<T extends Media> { // we use generics (only holds a certain type of object)
    private List<T> items = new ArrayList<>(); // stores all the list of media

    public void addMedia(T item) { // add 
        items.add(item);
    }

    public boolean removeMedia(T item) { // remove
        return items.remove(item);
    }
    
    public List<T> getAllItems() { // all items
        return items;
    }
    
    public T searchByTitle(String title) { // loops around each item to find the searched item
        for (T item : items) { //use ArrayLiat
            if (item.getTitle().equalsIgnoreCase(title)) {
                return item;
            }
        }
        return null; // ItemNotFoundException
    }
    
    public List<T> filterByGenre(String genre) { // loops through and finds the exact genre
        List<T> results = new ArrayList<>();
        for (T item : items) {
            if (item.getGenre().equalsIgnoreCase(genre)) {
                results.add(item);
            }
        }
        return results;
    }
    
    public void sortByTitle() { // alpha. order, loops through each title and compares with whichever goes first
        items.sort(Comparator.comparing(Media::getTitle)); //.comparing return a negative int, zero, or a positive int
    }

    public void sortByYear() { //oldest to newest
        items.sort(Comparator.comparing(Media::getYear));
    }

    public void sortByRating() { // first = best, last = worst
        items.sort(Comparator.comparing(Media::getRating).reversed());
    }


} 
