package Module_2.Week_4.Abstract.Task6;

public class SphereGold extends GoldShape{
    private double radius;

    public SphereGold() {
    }

    public SphereGold(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    double getVolume() {
        return 4.0 / 3.0 * Math.PI * Math.pow(radius, 3);
    }
}
