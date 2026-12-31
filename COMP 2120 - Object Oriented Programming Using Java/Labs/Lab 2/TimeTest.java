
public class TimeTest {

	public static void main(String[] args) {
		Time t1 = new Time();
		Time t2 = new Time(13, 30, 7); //13hr 30min 7s
		
		System.out.println("Object t1 (zero-arg constructor):");
		System.out.println(" standard: " + t1);            
		System.out.println(" universal: " + t1.toUniversalString()); // this makes it HH:MM:SS
		System.out.println();
		
		System.out.println("Object t2 (three-arg constructor):");
		System.out.println(" standard: " + t2);            
		System.out.println(" universal: " + t2.toUniversalString());
		System.out.println();
		
		Time almostNextMinute = new Time(9, 14, 59);  
		almostNextMinute.tick();                       // advance by 1 second
		System.out.println("After tick() 9:14:59 -> " +
		           almostNextMinute.toUniversalString()); 

		Time almostNextHour = new Time(10, 59, 59);
		almostNextHour.tick();
		System.out.println("After tick() 10:59:59 -> " + almostNextHour.toUniversalString());
	
		Time almostMidnight = new Time(23, 59, 59);
		almostMidnight.tick();
		System.out.println("After tick() 23:59:59 -> " + almostMidnight.toUniversalString());
	
		Time copyofT2 = new Time(13,30,7);
	    System.out.println("t1 equals t2? \n " + t1.isEqual(t2));
	    System.out.println("t2 equals copyofT2? \n " + t2.isEqual(copyofT2));
	}
}
