package services;

import models.Vehicle;

import java.util.Comparator;
import java.util.List;

public class SortingService {

    public void sortByName(List<Vehicle> vehicles) {
        vehicles.sort(Comparator.comparing(Vehicle::getName, String.CASE_INSENSITIVE_ORDER));
    }

    public void sortByAvailableCount(List<Vehicle> vehicles) {
        vehicles.sort(Comparator.comparingInt(Vehicle::getAvailableCount).reversed());
    }

    public void sortByRentalPrice(List<Vehicle> vehicles) {
        vehicles.sort(Comparator.comparingDouble(Vehicle::getRentalPricePerDay));
    }
}