public class Time{ // keep int private 
		private int hour; // or do private int, hour, second;
		private int minute;
		private int second;
	
	public Time() {
		this(0,0,0);
	}

	public Time(int hour, int minute, int second) { // validation to make sure hour, min, sec are allign
		if (hour < 0 || hour > 23) {
		    System.out.println("Invalid hour: " + hour);
		    System.exit(0);
		}
		if (minute < 0 || minute > 59) {
		    System.out.println("Invalid minute: " + minute);
		    System.exit(0);
		}
		if (second < 0 || second > 59) {
		    System.out.println("Invalid second: " + second);
		    System.exit(0);
		}

	    this.hour = hour;
	    this.minute = minute;
	    this.second = second; 
	}
	
    public int getHour() { return hour; } // getter needs a curly braces around { return (blank) }
    public int getMinute() { return minute; }
    public int getSecond() { return second; }

    public void setHour(int hour) {
    	if (hour < 0 || hour > 23) { // validates setter
		    System.out.println("Invalid hour: " + hour);
		    System.exit(0);
		}
    	this.hour = hour; //update 
    }
    public void setMinute(int minute) {
    	if (minute < 0 || minute > 59) {
		    System.out.println("Invalid minute: " + minute);
		    System.exit(0);
    	}
    	this.minute = minute;
    }
    public void setSecond(int second) {
    	if (second < 0 || second > 59) {
		    System.out.println("Invalid second: " + second);
		    System.exit(0);
		}
    	this.second = second;
    }
/* Question: whats the point of validating the public time class, and validating the setters with their updates 
 seems redundant to copy and paste the validation */
    
    //Formating 24-hours HH:MM:SS
 
   public String toUniversalString() {
    	return String.format("%02d:%02d:%02d", hour, minute, second);
    }

    public String toString() {
    	int displayHour = (hour == 0 || hour == 12) ? 12 : hour % 12;
    	String period = ( hour < 12 ) ? "AM" : "PM"; //basically if/else statement in one line
    		return String.format("%d:%02d:%02d %s",
                displayHour, minute, second, period); // only the min/sec need leading zeros
    }
    
    public void tick() {
    	second++;
    	if (second >= 60) { // == works too but >= is just safer
    		second = 0;
    		incrementMinute();
    	}
    }
    public void incrementMinute() {
    	minute++;
        if (minute >= 60) {
        	minute = 0;
        	incrementHour();
        }
    }
    public void incrementHour() {
    	hour++;
        if (hour >= 24) {
        	hour = 0;
        }
    }
    
    public boolean isEqual(Time other) {
       if (other == null) {// checks defensive null
    	   return false;
    } 
       return this.hour == other.hour
        && this.minute == other.minute
        && this.second == other.second;
    	}
}


