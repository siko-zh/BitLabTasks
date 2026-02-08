package Module_3.Week_4.StreamAPI.Task10;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class CarCity {
    private ArrayList<Car> cars = new ArrayList<>();

    public CarCity(ArrayList<Car> cars) {
        this.cars = cars;
    }

    public CarCity() {
    }

    void addCar(Car car) {
        cars.add(car);
    }

    Car firstGreatVolumeCar(){
        return cars.stream()
                .filter(car -> car.getEngineVolume() > 3.0)
                .findFirst().orElse(null);
    }

    ArrayList<Car> search(String name) {
        return (ArrayList<Car>) cars.stream().filter(car -> car.getName().equals(name)).collect(Collectors.toList());
    }

    ArrayList<Car> filterCars(int fromSpeed, int toSpeed, double fromVolume, double toVolume) {
        return (ArrayList<Car>) cars.stream().filter(car -> (car.getMaxSpeed() <= toSpeed && car.getMaxSpeed() >= fromSpeed) && (car.getEngineVolume() <= toVolume && car.getEngineVolume() >= fromVolume)).collect(Collectors.toList());
    }
}