package services;

import data.DataStore;
import models.Bike;
import models.Car;
import models.Vehicle;
import utils.IdGenerator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class VehicleService {

    public boolean addVehicle(String type, String name, String numberPlate, double price, int count) {
        if ("CAR".equals(type)) {
            DataStore.vehicles.add(new Car(IdGenerator.generateCarId(), name, numberPlate, price, count));
            return true;
        } else if ("BIKE".equals(type)) {
            DataStore.vehicles.add(new Bike(IdGenerator.generateBikeId(), name, numberPlate, price, count));
            return true;
        }
        return false;
    }

    public void modifyVehicle(String vehicleId, double newPrice, int newCount) {
        Vehicle v = findVehicleById(vehicleId);
        if (v != null) {
            v.setRentalPricePerDay(newPrice);
            v.setAvailableCount(newCount);
        }
    }

    public boolean deleteVehicle(String vehicleId) {
        Vehicle v = findVehicleById(vehicleId);
        if (v != null) {
            DataStore.vehicles.remove(v);
            return true;
        }
        return false;
    }

    public Vehicle findVehicleById(String vehicleId) {
        for (Vehicle v : DataStore.vehicles) {
            if (v.getVehicleId().equalsIgnoreCase(vehicleId)) {
                return v;
            }
        }
        return null;
    }

    public void showAllVehiclesSortedByName() {
        List<Vehicle> list = new ArrayList<>(DataStore.vehicles);
        list.sort(Comparator.comparing(Vehicle::getName, String.CASE_INSENSITIVE_ORDER));
        for (Vehicle v : list) {
            System.out.println(v);
        }
    }

    public void showAllVehiclesSortedByAvailableCount() {
        List<Vehicle> list = new ArrayList<>(DataStore.vehicles);
        list.sort(Comparator.comparingInt(Vehicle::getAvailableCount).reversed());
        for (Vehicle v : list) {
            System.out.println(v);
        }
    }

    public void searchByName(String keyword) {
        boolean found = false;
        for (Vehicle v : DataStore.vehicles) {
            if (v.getName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(v);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No vehicle found.");
        }
    }

    public void searchByNumberPlate(String plate) {
        boolean found = false;
        for (Vehicle v : DataStore.vehicles) {
            if (v.getNumberPlate().equalsIgnoreCase(plate)) {
                System.out.println(v);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No vehicle found.");
        }
    }

    public void showAvailableVehicles() {
        boolean found = false;
        for (Vehicle v : DataStore.vehicles) {
            if (v.getAvailableCount() > 0 && !v.needsService()) {
                System.out.println(v);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No available vehicles.");
        }
    }
}