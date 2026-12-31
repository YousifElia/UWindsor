/** @author Yousif */ 

public class Player extends Person { // we extend to person bc its the child class of it
    private String game; //encap
    private String team;

    public Player(String name, Date birthday, int difficulty, String game, String team) { // constructor instance var. 
        super(difficulty); //calls from person class to set the difficulty
        this.name = name;
        this.birthday = birthday;
        this.game = game;
        this.team = team;
    }

    public Player(Player other) { // copy constructor "clone"
        super(other.difficulty);
        this.name = other.name;
        this.birthday = other.birthday; // assume Date has a copy constructor
        this.game = other.game;
        this.team = other.team;
    }

    @Override
    public String personType() { // overrides abstract method
        return "player";
    }

    @Override 
    public Person clone() { // copy constructor
        return new Player(this);
    }

    @Override
    public String toString() { // used for successmessage
        return name + " is a Player of Team " + team;
    }
}
