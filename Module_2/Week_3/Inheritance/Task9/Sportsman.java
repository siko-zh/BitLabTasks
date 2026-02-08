package Module_2.Week_3.Inheritance.Task9;

public abstract class Sportsman {
    private String fullName;
    private int age;
    private String country;

    public Sportsman(String fullName, int age, String country) {
        this.fullName = fullName;
        this.age = age;
        this.country = country;
    }

    public Sportsman() {
    }

    public String getFullName() {
        return fullName;
    }

    public int getAge() {
        return age;
    }

    public String getCountry() {
        return country;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    String play() {
        return "Sportsman " + fullName + " from  " + country + " " + age + " years old is playing.";
    }


}
