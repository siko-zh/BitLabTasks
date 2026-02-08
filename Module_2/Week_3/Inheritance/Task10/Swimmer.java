package Module_2.Week_3.Inheritance.Task10;

import Module_2.Week_3.Inheritance.Task10.Sportsman;

public class Swimmer extends Sportsman {
    private String style;
    private double recordTime;

    public Swimmer(String fullName, int age, String country, String style, double recordTime) {
        super(fullName, age, country);
        this.style = style;
        this.recordTime = recordTime;
    }

    public Swimmer() {
    }

    public String getStyle() {
        return style;
    }

    public double getRecordTime() {
        return recordTime;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    public void setRecordTime(double recordTime) {
        this.recordTime = recordTime;
    }

        @Override
        String play() {
            return "Swimmer " + super.getFullName() + " from " + super.getCountry() + ", " + super.getAge() + " years old with " + style + " style swam in " + recordTime + " seconds.";
        }
}
