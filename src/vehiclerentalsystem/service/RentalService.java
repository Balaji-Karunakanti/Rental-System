package vehiclerentalsystem.service;

import vehiclerentalsystem.exception.CustomerNotFoundException;
import vehiclerentalsystem.exception.InvalidRentalPeriodException;
import vehiclerentalsystem.exception.InvalidVehicleException;
import vehiclerentalsystem.exception.VehicleNotAvailableException;
import vehiclerentalsystem.model.Customer;
import vehiclerentalsystem.model.Rental;
import vehiclerentalsystem.model.Vehicle;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RentalService {

    private List<Vehicle> vehicles = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void removeVehicle(int vehicleId) {
        Iterator<Vehicle> iterator = vehicles.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getVehicleId() == vehicleId) {
                iterator.remove();
                return;
            }
        }
    }

    public List<Vehicle> getAllVehicles() {
        return vehicles;
    }

    public List<Vehicle> getAvailableVehicles() {
        List<Vehicle> availableList = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.isAvailable()) {
                availableList.add(vehicle);
            }
        }
        return availableList;
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public Customer getCustomerById(int customerId) {

        for (Customer customer : customers) {
            if (customer.getCustomerId() == customerId) {

                return customer;
            }
        }

           throw new CustomerNotFoundException("Customer is not There in the list");


    }

    public Vehicle getVehicleById(int vehicleId) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getVehicleId() == vehicleId) {
                return vehicle;
            }
        }
        throw  new InvalidVehicleException("Invalid Vehicle");
//        return null;
    }

    public Rental rentVehicle(int customerId, int vehicleId, int rentalDays) {

        if (rentalDays <= 0) {
            throw new InvalidRentalPeriodException("Rental days must be greater than zero");
        }

        Customer customer = getCustomerById(customerId);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer not found with id: " + customerId);
        }

        Vehicle vehicle = getVehicleById(vehicleId);
        if (vehicle == null) {
            throw new InvalidVehicleException("Vehicle not found with id: " + vehicleId);
        }

        if (!vehicle.isAvailable()) {
            throw new VehicleNotAvailableException("Vehicle is already rented");
        }

        Rental rental = new Rental(rentals.size() + 1, customer, vehicle, rentalDays);
        rentals.add(rental);
        customer.addRental(rental);

        return rental;
    }


    public List<Rental> getAllRentals() {
        return rentals;
    }

    public List<Rental> getActiveRentals() {
        List<Rental> active = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.isActive()) {
                active.add(rental);
            }
        }
        return active;
    }

}
