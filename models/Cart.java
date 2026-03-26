package models;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<String> vehicleIds;

    public Cart() {
        this.vehicleIds = new ArrayList<>();
    }

    public List<String> getVehicleIds() {
        return vehicleIds;
    }

    public void addVehicle(String vehicleId) {
        if (!vehicleIds.contains(vehicleId)) {
            vehicleIds.add(vehicleId);
        }
    }

    public void removeVehicle(String vehicleId) {
        vehicleIds.remove(vehicleId);
    }

    public void clear() {
        vehicleIds.clear();
    }

    public boolean isEmpty() {
        return vehicleIds.isEmpty();
    }
}