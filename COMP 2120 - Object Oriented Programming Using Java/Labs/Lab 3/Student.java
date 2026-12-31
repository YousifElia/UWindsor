
public class Student {
	private String name; //encap.
	private int id;
	private float[] marks;
	
	public Student(String name, int id, float[] marks) { //constructor
		this.name = name;
		this.id = id;
		this.marks = marks;
	}
	
	public String getName() { //getter
		return name;
	}
	
	public int getId() {
		return id;
	}
	
	public float[] getMarks() {
		return marks;
	}
	
	public float getAverage() {
		float sum = 0;
		for (float mark : marks) {   // same as (i = 0; i < marks.length; i++) { float mark = marks[i]; print; }
			sum += mark;
		}
		return sum / marks.length;
	}
	
	public void printStudentDetails() {
		System.out.println("Name: "+name+"\n ID: "+id+"\nAverage Mark: "+getAverage());
	}
	
	public boolean isPassing() {
		for (float mark : marks) { //for each mark in the array called marks, do something
			if (mark < 50) {
				return false;
			} 
		}
		return true;
	}
	
	public static void findTopScorer(Student[] students) {
		if (students.length == 0) {
			System.out.println("Their are no students left");
			return;
		}
		Student topStudent = students[0];
		
		for(int i = 1; i < students.length; i++) {
			if (students[i].getAverage() > topStudent.getAverage()) {
				topStudent = students[i];
			}
		}
		System.out.println("Top Scorer: ");
		topStudent.printStudentDetails();
	}
	
	
}