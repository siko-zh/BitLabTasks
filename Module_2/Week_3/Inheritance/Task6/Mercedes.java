package Module_2.Week_3.Inheritance.Task6;

public class Mercedes extends Car {
    private String classType;

    public Mercedes(String name, String model, int maxSpeed, int year, double volume, String classType) {
        super(name, model, maxSpeed, year, volume);
        this.classType = classType;
    }

    public Mercedes() {
    }

    public String getClassType() {
        return classType;
    }

    public void setClassType(String classType) {
        this.classType = classType;
    }


    @Override
    String ride() {
        return "Car " + super.getName() + " " + super.getModel() + " with max speed " + super.getMaxSpeed() + " km/h from " + super.getYear() + " year with engine volume " + super.getVolume() + " liters " + classType + " is riding.";
    }
}
