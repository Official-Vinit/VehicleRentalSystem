public class Bike extends Vehicle {
    public Bike(String vehicleId, String name, String numberPlate, double rentalPricePerDay, int availableCount) {
        super(vehicleId, name, numberPlate, rentalPricePerDay, availableCount);
    }

    @Override
    public String getType() {
        return "BIKE";
    }

    @Override
    public boolean needsService() {
        return kmAfterLastService >= 1500;
    }
}