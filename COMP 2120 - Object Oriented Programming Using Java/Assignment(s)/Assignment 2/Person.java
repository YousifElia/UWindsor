/** @author Yousif */ 

public abstract class Person { // we use an abstract bc its more generic
    protected String name;
    protected Date birthday;
    protected String country;
    protected int difficulty;

    public Person(int difficulty) { // constructor 
        this.difficulty = difficulty; //stores the value of what the user inputs w scanner
    }

    public abstract String personType(); // each subclass says what kind of person it is
    public abstract Person clone(); // each subclass can make a copy of itself

    public String welcomeMessage() {
        return "Welcome! Guess the birthday of " + personType() + " named " + name + ".";
    }

    public String successMessage() {
        return "Great Job! You were able to successfully guess the birthday of " + this.toString();
    }
}
