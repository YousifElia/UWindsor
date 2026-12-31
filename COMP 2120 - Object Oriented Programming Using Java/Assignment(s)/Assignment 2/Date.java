/** @author Yousif */ 

public class Date {
    private int day, month, year; //encap

    public Date(int day, int month, int year) { //constr.
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public int getDay() { return day; } 
    public int getMonth() { return month; }
    public int getYear() { return year; }

    @Override
    public boolean equals(Object obj) { // we check if two objects are the same
        if (obj instanceof Date) {
            Date other = (Date)obj;
            return this.day == other.day && this.month == other.month && this.year == other.year;
        }
        return false;
    }
}
