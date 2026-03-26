package models;

public abstract class Vehicle {
    protected String vehicleId;
    protected String name;
    protected String numberPlate;
    protected double rentalPricePerDay;
    protected int availableCount;
    protected int totalKmRun;
    protected int kmAfterLastService;
    protected boolean everRented;

    public Vehicle(String vehicleId, String name, String numberPlate, double rentalPricePerDay, int availableCount) {
        this.vehicleId = vehicleId;
        this.name = name;
        this.numberPlate = numberPlate;
        this.rentalPricePerDay = rentalPricePerDay;
        this.availableCount = availableCount;
        this.totalKmRun = 0;
        this.kmAfterLastService = 0;
        this.everRented = false;
    }

    public abstract String getType();

    public abstract boolean needsService();

    public String getVehicleId() {
        return vehicleId;
    }

    public String getName() {
        return name;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public double getRentalPricePerDay() {
        return rentalPricePerDay;
    }

    public int getAvailableCount() {
        return availableCount;
    }

    public int getTotalKmRun() {
        return totalKmRun;
    }

    public int getKmAfterLastService() {
        return kmAfterLastService;
    }

    public boolean isEverRented() {
        return everRented;
    }

    public void setRentalPricePerDay(double rentalPricePerDay) {
        this.rentalPricePerDay = rentalPricePerDay;
    }

    public void setAvailableCount(int availableCount) {
        this.availableCount = availableCount;
    }

    public void setEverRented(boolean everRented) {
        this.everRented = everRented;
    }

    public void addKm(int km) {
        this.totalKmRun += km;
        this.kmAfterLastService += km;
    }

    public void serviceVehicle() {
        this.kmAfterLastService = 0;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "id='" + vehicleId + '\'' +
                ", type='" + getType() + '\'' +
                ", name='" + name + '\'' +
                ", numberPlate='" + numberPlate + '\'' +
                ", rentalPricePerDay=" + rentalPricePerDay +
                ", availableCount=" + availableCount +
                ", totalKmRun=" + totalKmRun +
                ", kmAfterLastService=" + kmAfterLastService +
                ", dueForService=" + needsService() +
                '}';
    }
}