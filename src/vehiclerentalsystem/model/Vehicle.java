package vehiclerentalsystem.model;

import vehiclerentalsystem.enums.VehicleType;

public abstract class Vehicle {

    private int vehicleId;
    private String brand;
    private String model;
    private String registrationNumber;
    private double baseRate;
    private boolean available;
    private VehicleType vehicleType;

    public Vehicle(int vehicleId,
                   String brand,
                   String model,
                   String registrationNumber,
                   double baseRate,
                   VehicleType vehicleType) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.registrationNumber = registrationNumber;
        this.baseRate = baseRate;
        this.vehicleType = vehicleType;
        this.available = true;
    }

    public abstract double calculateRent(int days, int distance);

    public void markAsRented() {
        this.available = false;
    }

    public void markAsAvailable() {
        this.available = true;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public double getBaseRate() {
        return baseRate;
    }

    public boolean isAvailable() {
        return available;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "vehicleId=" + vehicleId +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", registrationNumber='" + registrationNumber + '\'' +
                ", baseRate=" + baseRate +
                ", available=" + available +
                ", vehicleType=" + vehicleType +
                '}';
    }
}
