package Module_2.Week_3.Inheritance.Task5;

public class Toyota extends Car {
    private String manufacturer;

    public Toyota(String name, String model, int maxSpeed, int year, double volume, String manufacturer) {
        super(name, model, maxSpeed, year, volume);
        this.manufacturer = manufacturer;
    }

    public Toyota() {
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    @Override
    String ride() {
        return "Toyota " + super.ride(manufacturer);
    }
}
