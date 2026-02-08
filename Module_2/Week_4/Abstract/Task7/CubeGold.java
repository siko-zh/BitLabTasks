package Module_2.Week_4.Abstract.Task7;

public class CubeGold extends GoldShape{
    private double side;

    public CubeGold(double side) {
        this.side = side;
    }

    public CubeGold() {
    }

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        this.side = side;
    }

    @Override
    double getVolume() {
        return Math.pow(side, 3);
    }
}
