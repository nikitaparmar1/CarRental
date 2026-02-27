import java.util.ArrayList;

public class RentalService {

    private ArrayList<Car> cars = new ArrayList<>();

    public void addCar(Car car) {
        cars.add(car);
    }

    public void showAvailableCars() {
        System.out.println("\nAvailable Cars:");
        for (Car car : cars) {
            if (car.isAvailable()) {
                car.displayCar();
            }
        }
    }

    public void rentCar(int carId) {
        for (Car car : cars) {
            if (car.getCarId() == carId && car.isAvailable()) {
                car.rentCar();
                System.out.println("Car rented successfully!");
                return;
            }
        }
        System.out.println("Car not available!");
    }

    public void returnCar(int carId) {
        for (Car car : cars) {
            if (car.getCarId() == carId && !car.isAvailable()) {
                car.returnCar();
                System.out.println("Car returned successfully!");
                return;
            }
        }
        System.out.println("Invalid car ID!");
    }

    public void showAllCars() {
        for (Car car : cars) {
            car.displayCar();
        }
    }
}