package Module_2.Week_2.ClassesAndObjects.Task3;

public class Phone {
    String name;
    String model;
    int price;

    public Phone(String name, String model, int price) {
        this.name = name;
        this.model = model;
        this.price = price;
    }

    public Phone() {
    }
    public String getData() {
        return name + "," + model + "," + price;
    }
}

