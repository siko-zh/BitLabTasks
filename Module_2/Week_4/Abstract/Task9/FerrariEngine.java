package Module_2.Week_4.Abstract.Task9;

public class FerrariEngine extends Engine {
    public FerrariEngine(double engineVolume, int cylinderAmount, double engineWeight) {
        super(engineVolume, cylinderAmount, engineWeight);
    }

    public FerrariEngine() {
    }

    @Override
    double efficiency() {
        return 0.25;
    }

    @Override
    double throttleEnergy() {
        return super.getEngineVolume() * super.getCylinderAmount() * 100;
    }

    @Override
    double breakEnergy() {
        return super.getEngineWeight() * 2;
    }
}
