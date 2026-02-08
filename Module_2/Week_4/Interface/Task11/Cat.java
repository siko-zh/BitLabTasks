package Module_2.Week_4.Interface.Task11;

public class Cat implements Animal{
    private String name;
    private int age;

    public Cat(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Cat() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    boolean isKitten() {
        if(age < 1) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String getSound() {
        return "Meow!";
    }
}
