package Module_2.Week_4.Abstract.Task5;

public abstract class GoldShape {

    abstract double getVolume();
    double getPrice() {
        return getVolume() * 250 + 1200;
    }
}
