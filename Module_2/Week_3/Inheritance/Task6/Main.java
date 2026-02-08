package Module_2.Week_3.Inheritance.Task6;

public class Main {
    public static void main(String[] args) {
        Mercedes mercedes = new Mercedes();
        mercedes.setName("Mercedes");
        mercedes.setModel("X10");
        mercedes.setMaxSpeed(240);
        mercedes.setYear(2014);
        mercedes.setVolume(2.4);
        mercedes.setClassType("E");

        System.out.println(mercedes.ride());
    }
}
