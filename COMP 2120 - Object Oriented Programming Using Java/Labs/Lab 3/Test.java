import java.util.Scanner;

public class Test {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in); //scanner
		Student[] students = new Student[5];

		for(int i = 0; i < students.length; i++) {
			System.out.println("Enter details for student " + (i+1) + ":");

			System.out.print("Name: ");
			String name = scanner.nextLine();

			System.out.print("ID: ");
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input for ID. Please enter a number.");
                scanner.next(); // Consume the invalid input
                System.out.print("ID: ");
            }
			int id = scanner.nextInt();

			float[] marks = new float[3];
			for(int j = 0; j < 3; j++) {
				float mark;
				do {
					System.out.print("Enter mark "+ (j + 1) + " (0 to 100): ");
					// Check if input is a float
                    while (!scanner.hasNextFloat()) {
                        System.out.println("Invalid input for mark. Please enter a number.");
                        scanner.next(); // Consume the invalid input
                        System.out.print("Enter mark "+ (j + 1) + " (0 to 100): ");
                    }
					mark = scanner.nextFloat();

					if (mark < 0 || mark > 100) {
						System.out.println("Invalid mark. Please enter between 0 and 100.");
					}
				} while (mark < 0 || mark > 100);

				marks[j] = mark; // Save the valid mark
		    }
            students[i] = new Student(name, id, marks);
            scanner.nextLine();// more for organizing
        }

		// Sorting algorithm (bubble sort)
		for (int i = 0; i < students.length - 1; i++) {
            for (int j = 0; j < students.length - i - 1; j++) {
                if (students[j].getAverage() < students[j + 1].getAverage()) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
		}

		System.out.println("\nSorted Students by Average (Highest to Lowest):");
        for (Student student : students) {
            student.printStudentDetails();
            System.out.println("---------------------");
        }

        // Continue using the original 'scanner'
        System.out.print("Enter an ID to search for a student: ");
        // Add a check before reading searchId to prevent NoSuchElementException
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input for search ID. Please enter a number.");
            scanner.next(); // Consume the invalid input
            System.out.print("Enter an ID to search for a student: ");
        }
        int searchId = scanner.nextInt();

        boolean found = false;
        for (Student student : students) {
            if (student.getId() == searchId) {
                System.out.println("Student found:");
                student.printStudentDetails();
                found = true;
                break; // stop looping once found
            }
        }

        if (!found) {
    		System.out.println("Student not found.");
		}

		// Close the scanner only when all input operations are complete
		scanner.close();
	}
}