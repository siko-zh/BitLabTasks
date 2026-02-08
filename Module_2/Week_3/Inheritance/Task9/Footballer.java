package Module_2.Week_3.Inheritance.Task9;

public class Footballer extends Sportsman {
    private String position;
    private String club;

    public Footballer(String fullName, int age, String country, String position, String club) {
        super(fullName, age, country);
        this.position = position;
        this.club = club;
    }

    public Footballer() {
    }

    public String getPosition() {
        return position;
    }

    public String getClub() {
        return club;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setClub(String club) {
        this.club = club;
    }

    @Override
    String play() {
        return "Footballer " + super.getFullName() + " from " + super.getCountry() + " " + super.getAge() + " years old, " + position + "is playing for " + club;
    }
}
