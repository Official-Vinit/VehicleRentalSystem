package data;

import models.Rental;
import models.User;
import models.Vehicle;

import java.util.ArrayList;
import java.util.List;

public class DataStore {
    public static List<User> users = new ArrayList<>();
    public static List<Vehicle> vehicles = new ArrayList<>();
    public static List<Rental> rentals = new ArrayList<>();
}