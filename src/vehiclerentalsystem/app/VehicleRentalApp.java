package vehiclerentalsystem.app;

import vehiclerentalsystem.exception.*;
import vehiclerentalsystem.model.*;
import vehiclerentalsystem.service.RentalService;

import java.util.List;
import java.util.Scanner;

public class VehicleRentalApp {

    public static void main(String[] args) {

        RentalService rentalService = new RentalService();
        Scanner scanner = new Scanner(System.in);

        Car car = new Car(101, "Toyota", "Innova", "TS09AB1234", 2000, 15);
        Bike bike = new Bike(102, "Honda", "Activa", "TS10XY5678", 500);

        rentalService.addVehicle(car);
        rentalService.addVehicle(bike);

        Customer customer = new Customer(1, "Balaji", 9876543210L, "balaji@gmail.com");
        rentalService.addCustomer(customer);

        while (true) {
            System.out.println("\n=== Vehicle Rental System ===");
            System.out.println("1. View Available Vehicles");
            System.out.println("2. Rent Vehicle");
            System.out.println("3. Return Vehicle");
            System.out.println("4. View All Rentals");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();

            try {
                switch (choice) {

                    case 1:
                        List<Vehicle> availableVehicles = rentalService.getAvailableVehicles();
                        if (availableVehicles.isEmpty()) {
                            System.out.println("No vehicles available");
                        } else {
                            for (Vehicle v : availableVehicles) {
                                System.out.println(v);
                            }
                        }
                        break;

                    case 2:
                        System.out.print("Enter Customer ID: ");
                        int customerId = scanner.nextInt();

                        System.out.print("Enter Vehicle ID: ");
                        int vehicleId = scanner.nextInt();

                        System.out.print("Enter Rental Days: ");
                        int rentalDays = scanner.nextInt();

                        Rental rental = rentalService.rentVehicle(customerId, vehicleId, rentalDays);
                        System.out.println("Vehicle rented successfully. Rental ID: " + rental.getRentalId());
                        break;

                    case 3:
                        System.out.print("Enter Rental ID: ");
                        int rentalId = scanner.nextInt();

                        System.out.print("Enter Distance Travelled: ");
                        double distance = scanner.nextDouble();

                        boolean found = false;
                        for (Rental r : rentalService.getAllRentals()) {
                            if (r.getRentalId() == rentalId && r.isActive()) {
                                r.completeRental(distance);
                                System.out.println("Vehicle returned successfully");
                                System.out.println("Total Fare: " + r.getTotalFare());
                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            throw new RentalNotFoundException("Rental not found or already completed");
                        }
                        break;

                    case 4:
                        List<Rental> rentals = rentalService.getAllRentals();
                        if (rentals.isEmpty()) {
                            System.out.println("No rentals found");
                        } else {
                            for (Rental r : rentals) {
                                System.out.println(r.toString());
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Exiting application...");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (CustomerNotFoundException |
                     InvalidVehicleException |
                     VehicleNotAvailableException |
                     InvalidRentalPeriodException |
                     RentalNotFoundException e) {

                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
