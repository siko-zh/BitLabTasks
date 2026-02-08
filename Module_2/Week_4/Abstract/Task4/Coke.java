package Module_2.Week_4.Abstract.Task4;

public class Coke extends Food{
    private double volumeLiters;
    private boolean isSparkling;

    public Coke(String name, double volumeLiters, boolean isSparkling) {
        super(name);
        this.volumeLiters = volumeLiters;
        this.isSparkling = isSparkling;
    }

    public Coke() {
    }

    public double getVolumeLiters() {
        return volumeLiters;
    }

    public boolean isSparkling() {
        return isSparkling;
    }

    public void setVolumeLiters(double volumeLiters) {
        this.volumeLiters = volumeLiters;
    }

    public void setSparkling(boolean sparkling) {
        isSparkling = sparkling;
    }

    @Override
    double getCalories() {
        if(isSparkling) {
            return volumeLiters * 400;
        } else {
            return volumeLiters * 100;
        }
    }
}
