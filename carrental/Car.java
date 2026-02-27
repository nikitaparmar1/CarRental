public class Car {

    private int carId;
    private String brand;
    private String model;
    private boolean isAvailable;

    public Car(int carId, String brand, String model) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.isAvailable = true;
    }

    public int getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void rentCar() {
        isAvailable = false;
    }

    public void returnCar() {
        isAvailable = true;
    }

    public void displayCar() {
        System.out.println(carId + " - " + brand + " " + model + 
                          " (" + (isAvailable ? "Available" : "Rented") + ")");
    }
}