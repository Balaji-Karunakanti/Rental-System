package vehiclerentalsystem.model;

import vehiclerentalsystem.enums.VehicleType;

public class Car extends Vehicle {

    private int ratePerKm;

    public Car(int vehicleId,
               String brand,
               String model,
               String registrationNumber,
               double baseRate,
               int ratePerKm) {
        super(vehicleId, brand, model, registrationNumber, baseRate, VehicleType.CAR);
        this.ratePerKm = ratePerKm;
    }

    @Override
    public double calculateRent(int days, int distance) {
        return (getBaseRate() * days) + (ratePerKm * distance);
    }

    public int getRatePerKm() {
        return ratePerKm;
    }
}
