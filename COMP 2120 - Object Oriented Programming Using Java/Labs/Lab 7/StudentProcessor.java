import java.io.*;          // This lets us read and write files
import java.util.*;        // This gives us tools like ArrayList and Scanner
			
public class StudentProcessor {

	static class Student {
		int ID;
		String name;
		int mark1, mark2, mark3;
		double average;
		String grade; // letter
		
		Student(int ID, String name, int m1, int m2, int m3) { // constructor
			this.ID = ID;
			this.name = name;
			this.mark1 = m1;
			this.mark2 = m2;
			this.mark3 = m3;	
		}
		
		public void calculateAverage() {
			this.average = (mark1 + mark2 + mark3) / 3.0; // makes sure its 3.0 instead of 3
		}
		
		public void assignGrade() { 
			if (average >= 90) grade = "A";
			else if (average >= 80) grade = "B";
			else if (average >= 70) grade = "C";
			else if (average >= 60) grade = "D";
			else grade = "F";
		}
	}
	
	public static void readAndDisplayFile(String filename) {
	    try {
	        BufferedReader reader = new BufferedReader(new FileReader(filename)); // reads each line
	        String line; 

	        System.out.println("Contents of " + filename + ":");

	        while ((line = reader.readLine()) != null) { 
	            System.out.println(line); // Print each line
	        }

	        reader.close(); // Always close the file
	    } catch (IOException e) {
	        System.out.println("Error reading the file: " + e.getMessage());
	    }
	}
	
	public static List<Student> readStudentsAndWriteAverages(String inputFile, String outputFile) { // method that takes input/output file
	    List<Student> students = new ArrayList<>(); // create an array list to store each student

	    try {
	        BufferedReader reader = new BufferedReader(new FileReader(inputFile)); // opening input file
	        BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile)); // opening output file

	        String line = reader.readLine(); // read first line
	        writer.write("ID, Name, Marks1, Marks2, Marks3, Average\n"); // new header

	        while ((line = reader.readLine()) != null) {
	            String[] parts = line.split(",\\s*"); // Split by comma + optional space (101, Alice, 85, 78, 92)  \\s makes it where theres a white space

	            // turns into int to perform the math
	            int id = Integer.parseInt(parts[0]);
	            String name = parts[1];
	            int m1 = Integer.parseInt(parts[2]);
	            int m2 = Integer.parseInt(parts[3]);
	            int m3 = Integer.parseInt(parts[4]);

	            // Create Student object 
	            Student s = new Student(id, name, m1, m2, m3);
	            s.calculateAverage();

	            // Add to list
	            students.add(s);

	            // Write to output file
	            writer.write(s.ID + ", " + s.name + ", " + s.mark1 + ", " + s.mark2 + ", " + s.mark3 + ", " + String.format("%.2f", s.average) + "\n");
	        }

	        reader.close(); // we always have to close
	        writer.close();

	        System.out.println("Averages written to: " + outputFile);

	    } catch (IOException e) { // we need to catch any exceptions 
	        System.out.println("Error: " + e.getMessage());
	    }

	    return students; // this is for task 3/4
	}
	
	public static void assignGradesAndUpdateFile(List<Student> students, String outputFile) { 
	    try {
	        BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));  // Overwrite the file

	        writer.write("ID, Name, Marks1, Marks2, Marks3, Average, Grade\n"); // New header with Grade

	        for (Student s : students) { // loop through each student
	            s.assignGrade(); // Use your method from before (A, B, C, D, F)

	            writer.write(
	                s.ID + ", " + s.name + ", " + s.mark1 + ", " + s.mark2 + ", " + s.mark3 + ", " +
	                String.format("%.2f", s.average) + ", " + s.grade + "\n");
	        }

	        writer.close(); // close when were done
	        System.out.println("Grades assigned and file updated: " + outputFile);

	    } catch (IOException e) {
	        System.out.println("Error writing to file: " + e.getMessage());
	    }
	}
	
	public static void appendTopScorer(List<Student> students, String outputFile) {
	    if (students.isEmpty()) return; // no students = nothing to do

	    Student topStudent = students.get(0); // assume the first student is top

	    for (Student s : students) {
	        if (s.average > topStudent.average) {
	            topStudent = s; // Found someone with a higher average
	        }
	    }

	    try {
	        BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, true)); // true = append mode

	        writer.write("\nTop Scorer: " + topStudent.name +
	                     ", Average Marks: " + String.format("%.2f", topStudent.average) +
	                     ", Grade: " + topStudent.grade + "\n");

	        writer.close();

	        System.out.println("Top scorer appended to file: " + topStudent.name);

	    } catch (IOException e) {
	        System.out.println("Error appending top scorer: " + e.getMessage());
	    }
	}


	public static void main(String[] args) {
		System.out.println("directory: " + System.getProperty("user.dir"));      // good to have to figure out where your file is
		String inputFile = "students.txt";
	    String outputFile = "students_with_avg.txt";

	    readAndDisplayFile(inputFile); // t1
	    List<Student> students = readStudentsAndWriteAverages(inputFile, outputFile); // t2
	    assignGradesAndUpdateFile(students, outputFile); // t3
	    appendTopScorer(students, outputFile); // t4
	}


}