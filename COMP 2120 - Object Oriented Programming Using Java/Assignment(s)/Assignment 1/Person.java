/**
 * Person class to represent a person with a name, birthday, and country.
 * Author: Yousif
 */

public class Person {
    private String name;
    private Date birthday;
    private String country;

    public Person(String name, Date birthday, String country) {
        this.name = name;
        this.birthday = new Date(birthday); // copy constructor needed
        this.country = country;
    }

    public Person(Person otherPerson) {
        this.name = otherPerson.name;
        this.birthday = new Date(otherPerson.birthday);
        this.country = otherPerson.country;
    }

    public Date getBirthday() {
        return new Date(birthday);
    }

    public String toString() {
        return name + ", born on " + birthday.getDay() + "/" 
                                   + birthday.getMonth() + "/" 
                                   + birthday.getYear() + " in " + country;
    }
}
