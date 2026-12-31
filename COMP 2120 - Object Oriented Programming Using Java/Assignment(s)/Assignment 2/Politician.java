/** @author Yousif */ 

public class Politician extends Person { // similar to player we extend to person bc its a child class
    private String party;

    public Politician(String name, Date birthday, int difficulty, String party) { //inheritance 
        super(difficulty);
        this.name = name;
        this.birthday = birthday;
        this.party = party;
    }

    public Politician(Politician other) {
        super(other.difficulty);
        this.name = other.name;
        this.birthday = other.birthday;
        this.party = other.party;
    }

    @Override
    public String personType() {
        return "politician";
    }

    @Override
    public Person clone() {
        return new Politician(this);
    }

    @Override
    public String toString() {
        return name + " is a member of Party " + party;
    }
}
