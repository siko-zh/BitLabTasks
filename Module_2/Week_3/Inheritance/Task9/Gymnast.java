package Module_2.Week_3.Inheritance.Task9;

public class Gymnast extends Sportsman {
    private int height;
    private int weight;
    private String style;

    public Gymnast(String fullName, int age, String country, int height, int weight, String style) {
        super(fullName, age, country);
        this.height = height;
        this.weight = weight;
        this.style = style;
    }

    public Gymnast() {
    }

    public int getHeight() {
        return height;
    }

    public int getWeight() {
        return weight;
    }

    public String getStyle() {
        return style;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    @Override
    String play() {
        return "Gymnast " + super.getFullName() + " from " + super.getCountry() + " " + super.getAge() + " years old, " + weight + " kg, " + height + " cm, " + "with " + style + " style is jumping";
    }
}
