package vehiclerentalsystem.model;

public class Rental {

    private int rentalId;
    private Customer customer;
    private Vehicle vehicle;
    private int rentalDays;
    private double distanceTravelled;
    private double totalFare;
    private boolean active;

    public Rental(int rentalId, Customer customer, Vehicle vehicle, int rentalDays) {
        this.rentalId = rentalId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.rentalDays = rentalDays;
        this.active = true;
        this.vehicle.markAsRented();
    }

    public void completeRental(double distanceTravelled) {
        this.distanceTravelled = distanceTravelled;
        this.totalFare = vehicle.calculateRent(rentalDays, (int) distanceTravelled);
        this.active = false;
        vehicle.markAsAvailable();
    }

    public boolean isActive() {
        return active;
    }

    public double getTotalFare() {
        return totalFare;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getRentalId() {
        return rentalId;
    }

    @Override
    public String toString() {
        return "Rental{" +
                "rentalId=" + rentalId +
                ", customer=" + customer +
                ", vehicle=" + vehicle +
                ", rentalDays=" + rentalDays +
                ", distanceTravelled=" + distanceTravelled +
                ", totalFare=" + totalFare +
                ", active=" + active +
                '}';
    }
}
