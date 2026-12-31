/** @author Yousif */ 

import java.util.*; //we have to use an utility package for ArrayList && scanner

public class GuessMaker2 {
    private ArrayList<Person> persons = new ArrayList<>(); // we create a new array for the persons
    private int currentPerson = 0; 
    private Scanner input = new Scanner(System.in); // scanner to read user input

    public void addPerson(Person p) { // add new person to the list
        persons.add(p);
    }

    public void startGame() { // we loop through the people added
        for (currentPerson = 0; currentPerson < persons.size(); currentPerson++) {
            Person p = persons.get(currentPerson);
            System.out.println(p.welcomeMessage());

            boolean guessed = false; // this starts the guessing game

            while (!guessed) {
                try {
                    System.out.print("Enter day: ");
                    int day = input.nextInt();
                    System.out.print("Enter month: ");
                    int month = input.nextInt();
                    System.out.print("Enter year: ");
                    int year = input.nextInt();

                    Date guess = new Date(day, month, year); // we store the user input in date

                    if (guess.equals(p.birthday)) { //if we find it
                        System.out.println(p.successMessage());
                        guessed = true;
                    } else {
                        giveHints(p.birthday, guess, p.difficulty);
                    }
                } catch (Exception e) {
                    input.nextLine(); // clear bad input
                    System.out.println("Please enter valid numbers.");
                }
            }
        }
    }

    private void giveHints(Date real, Date guess, int level) {
        if (level >= 1) {											//if difficulty is 1 or more, we hit the year
            if (guess.getYear() > real.getYear()) 
                System.out.println("Select an earlier year.");
            else if (guess.getYear() < real.getYear())
                System.out.println("Select a later year.");
        }
        if (level >= 2) {											//if difficulty is 2 or more, we hint the month
            if (guess.getMonth() > real.getMonth())
                System.out.println("Select an earlier month.");
            else if (guess.getMonth() < real.getMonth())
                System.out.println("Select a later month.");
        }
        if (level >= 3) {											//if difficulty is 3, we hint the day
            if (guess.getDay() > real.getDay())
                System.out.println("Select an earlier date.");
            else if (guess.getDay() < real.getDay())
                System.out.println("Select a later date.");
        }
    }
}
