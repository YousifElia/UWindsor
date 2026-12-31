import java.util.ArrayList;
import java.util.Scanner;

/**
 * GuessMaker class to control the birthday guessing game
 * Author: Yousif :)
 */

public class GuessMaker {
    private ArrayList<Person> people;
    private int currentPersonIndex;

    public GuessMaker(Person p1, Person p2, Person p3) {
        people = new ArrayList<>();
        people.add(p1);
        people.add(p2);
        people.add(p3);
        currentPersonIndex = 0;
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    private void printWelcome() {
        System.out.println("Welcome to the Birthday Guessing Game!");
    }

    private void printPeopleOptions() {
        System.out.println("\nChoose a person to guess their birthday:");
        for (int i = 0; i < people.size(); i++) {
            System.out.println((i + 1) + ". " + people.get(i).toString());
        }
        System.out.println("0. Quit");
    }

    private int getPlayerChoice(Scanner scanner) {
        System.out.print("Enter a number (or 0 to quit): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return choice;
    }

    private void playRound(Person person, Scanner scanner) {
        Date correctBirthday = person.getBirthday();

        System.out.println("\nGuess the birthday of " + person.toString());
        System.out.println("Enter date (DD/MM/YYYY or MMM DD, YYYY) or type 'quit' to stop guessing:");

        while (true) {
            System.out.print("Your guess: ");
            String guessInput = scanner.nextLine().trim();

            if (guessInput.equalsIgnoreCase("quit")) {
                System.out.println("You quit the round. Thanks for playing!");
                break;
            }

            try {
                Date guess = new Date(guessInput);
                if (guess.equals(correctBirthday)) {
                    System.out.println("Congratulations! You got it!");
                    break;
                } else {
                    System.out.println("Incorrect guess. Try an earlier or later date.");
                }
            } catch (Exception e) {
                System.out.println("Invalid date input. Please try again.");
            }
        }
    }

    public void startGame() {
        Scanner scanner = new Scanner(System.in);
        printWelcome();

        while (true) {
            printPeopleOptions();
            int choice = getPlayerChoice(scanner);

            if (choice == 0) {
                System.out.println("Thanks for playing!");
                break;
            }

            if (choice < 1 || choice > people.size()) {
                System.out.println("Invalid selection.");
                continue;
            }

            currentPersonIndex = choice - 1;
            Person selected = people.get(currentPersonIndex);
            playRound(selected, scanner);
        }

        scanner.close();
    }

    public static void main(String[] args) {
        Person p1 = new Person("Terry Fox", new Date("Jul 28, 1958"), "Canada");
        Person p2 = new Person("Albert Einstein", new Date("14/3/1879"), "Germany");
        Person p3 = new Person("Ada Lovelace", new Date("10/12/1815"), "UK");

        GuessMaker game = new GuessMaker(p1, p2, p3);
        game.startGame();
    }
}
