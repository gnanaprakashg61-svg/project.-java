import java.util.Scanner;

public class VehicleParkingManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;
        int bike = 0, car = 0, bus = 0;
        int totalAmount = 0;

        do {
            System.out.println("\n===== VEHICLE PARKING MANAGEMENT =====");
            System.out.println("1. Park Bike (Rs.20)");
            System.out.println("2. Park Car (Rs.50)");
            System.out.println("3. Park Bus (Rs.100)");
            System.out.println("4. View Parking Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    bike++;
                    totalAmount += 20;
                    System.out.println("Bike Parked Successfully.");
                    break;

                case 2:
                    car++;
                    totalAmount += 50;
                    System.out.println("Car Parked Successfully.");
                    break;

                case 3:
                    bus++;
                    totalAmount += 100;
                    System.out.println("Bus Parked Successfully.");
                    break;

                case 4:
                    System.out.println("\n----- Parking Details -----");
                    System.out.println("Total Bikes : " + bike);
                    System.out.println("Total Cars  : " + car);
                    System.out.println("Total Buses : " + bus);
                    System.out.println("Total Vehicles : " + (bike + car + bus));
                    System.out.println("Total Collection : Rs." + totalAmount);
                    break;

                case 5:
                    System.out.println("Thank You! Visit Again.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}