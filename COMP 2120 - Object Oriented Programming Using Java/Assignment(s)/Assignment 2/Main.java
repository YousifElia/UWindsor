/** @author Yousif */ 

public class Main {
    public static void main(String[] args) {
        Politician trudeau = new Politician("Justin Trudeau", new Date(25, 12, 1971), 1, "Liberal");
        Player ronaldo = new Player("Cristiano Ronaldo", new Date(5, 2, 1985), 2, "Soccer", "Al Nassr");
        Politician pierre = new Politician("Pierre Poilievre", new Date(3, 6, 1979), 3, "Conservative");

        GuessMaker2 gm = new GuessMaker2(); // add these persons in the list of player and politician
        gm.addPerson(trudeau);
        gm.addPerson(ronaldo);
        gm.addPerson(pierre);
        gm.startGame();
    }
}
