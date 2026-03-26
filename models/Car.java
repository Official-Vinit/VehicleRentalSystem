package models;

public class Car extends Vehicle {
    public Car(String vehicleId, String name, String numberPlate, double rentalPricePerDay, int availableCount) {
        super(vehicleId, name, numberPlate, rentalPricePerDay, availableCount);
    }

    @Override
    public String getType() {
        return "CAR";
    }

    @Override
    public boolean needsService() {
        return kmAfterLastService >= 3000;
    }
}