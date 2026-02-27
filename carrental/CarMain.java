import java.util.Scanner;

public class CarMain{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RentalService service = new RentalService();

        // Add sample cars
        service.addCar(new Car(1, "Toyota", "Innova"));
        service.addCar(new Car(2, "Honda", "City"));
        service.addCar(new Car(3, "Hyundai", "i20"));

        int choice;

        do {
            System.out.println("\n===== Car Rental System =====");
            System.out.println("1. Show All Cars");
            System.out.println("2. Show Available Cars");
            System.out.println("3. Rent Car");
            System.out.println("4. Return Car");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    service.showAllCars();
                    break;

                case 2:
                    service.showAvailableCars();
                    break;

                case 3:
                    System.out.print("Enter Car ID to rent: ");
                    int rentId = sc.nextInt();
                    service.rentCar(rentId);
                    break;

                case 4:
                    System.out.print("Enter Car ID to return: ");
                    int returnId = sc.nextInt();
                    service.returnCar(returnId);
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}