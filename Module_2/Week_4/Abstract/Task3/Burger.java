package Module_2.Week_4.Abstract.Task3;

public class Burger extends Food {

    private int meatAmount;  // количество мяса; 1,2 или 3
    private int meatType;

    public Burger(String name, int meatAmount, int meatType) {
        super(name);
        this.meatAmount = meatAmount;
        this.meatType = meatType;
    }

    public Burger() {
    }

    public int getMeatAmount() {
        return meatAmount;
    }

    public int getMeatType() {
        return meatType;
    }

    public void setMeatAmount(int meatAmount) {
        this.meatAmount = meatAmount;
    }

    public void setMeatType(int meatType) {
        this.meatType = meatType;
    }

    @Override
    public double getCalories() {
        if(meatType == 1) {
            return meatAmount * 840;
        } else {
            return meatAmount * 560;
        }
    }
}
