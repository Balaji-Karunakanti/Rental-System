package vehiclerentalsystem.model;

import vehiclerentalsystem.enums.VehicleType;

public class Bike extends Vehicle {

    public Bike(int vehicleId,
                String brand,
                String model,
                String registrationNumber,
                double baseRate) {
        super(vehicleId, brand, model, registrationNumber, baseRate, VehicleType.BIKE);
    }

    @Override
    public double calculateRent(int days, int distance) {
        return getBaseRate() * days;
    }
}
