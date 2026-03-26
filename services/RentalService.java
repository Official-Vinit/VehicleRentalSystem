package services;

import data.DataStore;
import models.*;

import java.time.LocalDate;

public class RentalService {
    private final VehicleService vehicleService = new VehicleService();

    public boolean addToCart(Borrower borrower, String vehicleId) {
        Vehicle vehicle = vehicleService.findVehicleById(vehicleId);
        if (vehicle == null) {
            return false;
        }
        if (vehicle.getAvailableCount() <= 0 || vehicle.needsService()) {
            return false;
        }
        borrower.getCart().addVehicle(vehicleId);
        System.out.println("Vehicle added to cart.");
        return true;
    }

    public boolean removeFromCart(Borrower borrower, String vehicleId) {
        if (!borrower.getCart().getVehicleIds().contains(vehicleId)) {
            return false;
        }
        borrower.getCart().removeVehicle(vehicleId);
        System.out.println("Vehicle removed from cart.");
        return true;
    }

    public void viewCart(Borrower borrower) {
        if (borrower.getCart().isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        for (String vehicleId : borrower.getCart().getVehicleIds()) {
            Vehicle vehicle = vehicleService.findVehicleById(vehicleId);
            if (vehicle != null) {
                System.out.println(vehicle);
            }
        }
    }

    public void checkoutCart(Borrower borrower) {
        if (borrower.getCart().isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        for (String vehicleId : borrower.getCart().getVehicleIds()) {
            boolean success = rentVehicle(borrower, vehicleId);
            if (!success) {
                System.out.println("Could not rent vehicle: " + vehicleId);
            }
        }

        borrower.getCart().clear();
    }

    public boolean rentVehicle(Borrower borrower, String vehicleId) {
        Vehicle vehicle = vehicleService.findVehicleById(vehicleId);
        if (vehicle == null) return false;

        if (vehicle.getAvailableCount() <= 0) {
            System.out.println("Vehicle not available.");
            return false;
        }

        if (vehicle.needsService()) {
            System.out.println("Vehicle due for service.");
            return false;
        }

        if ("CAR".equals(vehicle.getType()) && borrower.getSecurityDeposit() < 10000) {
            System.out.println("Minimum ₹10000 deposit needed for car.");
            return false;
        }

        if ("BIKE".equals(vehicle.getType()) && borrower.getSecurityDeposit() < 3000) {
            System.out.println("Minimum ₹3000 deposit needed for bike.");
            return false;
        }

        boolean hasCar = false;
        boolean hasBike = false;

        for (String rentalId : borrower.getActiveRentalIds()) {
            Rental r = findRentalById(rentalId);
            if (r != null && !r.isReturned()) {
                Vehicle rv = vehicleService.findVehicleById(r.getVehicleId());
                if (rv != null) {
                    if ("CAR".equals(rv.getType())) hasCar = true;
                    if ("BIKE".equals(rv.getType())) hasBike = true;
                }
            }
        }

        if ("CAR".equals(vehicle.getType()) && hasCar) {
            System.out.println("You already have one active car rental.");
            return false;
        }

        if ("BIKE".equals(vehicle.getType()) && hasBike) {
            System.out.println("You already have one active bike rental.");
            return false;
        }

        String rentalId = utils.IdGenerator.generateRentalId();
        Rental rental = new Rental(rentalId, borrower.getUserId(), vehicle.getVehicleId(), LocalDate.now(), LocalDate.now());
        DataStore.rentals.add(rental);

        borrower.getActiveRentalIds().add(rentalId);
        borrower.getRentalHistoryIds().add(rentalId);

        vehicle.setAvailableCount(vehicle.getAvailableCount() - 1);
        vehicle.setEverRented(true);

        System.out.println("Vehicle rented successfully. Rental ID: " + rentalId);
        return true;
    }

    public void showActiveRentals(Borrower borrower) {
        boolean found = false;
        for (String rentalId : borrower.getActiveRentalIds()) {
            Rental r = findRentalById(rentalId);
            if (r != null && !r.isReturned()) {
                System.out.println(r);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No active rentals.");
        }
    }

    public Rental findRentalById(String rentalId) {
        for (Rental r : DataStore.rentals) {
            if (r.getRentalId().equalsIgnoreCase(rentalId)) {
                return r;
            }
        }
        return null;
    }

    public void returnVehicle(Borrower borrower, String rentalId, int kmDriven, String damageInput, String paymentInput) {
        Rental rental = findRentalById(rentalId);
        if (rental == null || rental.isReturned() || !rental.getBorrowerId().equals(borrower.getUserId())) {
            System.out.println("Invalid rental.");
            return;
        }

        Vehicle vehicle = vehicleService.findVehicleById(rental.getVehicleId());
        if (vehicle == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        DamageLevel damageLevel;
        PaymentMode paymentMode;

        try {
            damageLevel = DamageLevel.valueOf(damageInput);
            paymentMode = PaymentMode.valueOf(paymentInput);
        } catch (Exception e) {
            System.out.println("Invalid damage level or payment mode.");
            return;
        }

        double baseCharge = vehicle.getRentalPricePerDay();
        double extraKmCharge = kmDriven > 500 ? (baseCharge * 0.15) : 0.0;
        double damageFine = calculateDamageFine(baseCharge, damageLevel);
        double total = baseCharge + extraKmCharge + damageFine;

        if (paymentMode == PaymentMode.DEPOSIT) {
            if (borrower.getSecurityDeposit() < total) {
                System.out.println("Not enough deposit. Please pay by CASH.");
                return;
            }
            borrower.setSecurityDeposit(borrower.getSecurityDeposit() - total);
        }

        rental.markReturned(LocalDate.now(), kmDriven, total, damageFine + extraKmCharge, damageLevel);

        vehicle.setAvailableCount(vehicle.getAvailableCount() + 1);
        vehicle.addKm(kmDriven);

        borrower.getActiveRentalIds().remove(rentalId);

        System.out.println("Vehicle returned successfully.");
        System.out.println("Base Charge: ₹" + baseCharge);
        System.out.println("Extra KM Charge: ₹" + extraKmCharge);
        System.out.println("Damage Fine: ₹" + damageFine);
        System.out.println("Total Charge: ₹" + total);
        System.out.println("Payment Mode: " + paymentMode);
    }

    public boolean extendRental(Borrower borrower, String rentalId) {
        Rental rental = findRentalById(rentalId);
        if (rental == null || rental.isReturned() || !rental.getBorrowerId().equals(borrower.getUserId())) {
            return false;
        }

        if (rental.getExtensionCount() >= 2) {
            System.out.println("Extension allowed only up to 2 times.");
            return false;
        }

        rental.extendByOneDay();
        System.out.println("Rental extended. New due date: " + rental.getDueDate());
        return true;
    }

    public boolean exchangeVehicle(Borrower borrower, String oldRentalId, String newVehicleId) {
        Rental oldRental = findRentalById(oldRentalId);
        if (oldRental == null || oldRental.isReturned() || !oldRental.getBorrowerId().equals(borrower.getUserId())) {
            return false;
        }

        Vehicle oldVehicle = vehicleService.findVehicleById(oldRental.getVehicleId());
        Vehicle newVehicle = vehicleService.findVehicleById(newVehicleId);

        if (oldVehicle == null || newVehicle == null) {
            return false;
        }

        if (newVehicle.getAvailableCount() <= 0 || newVehicle.needsService()) {
            return false;
        }

        if (!oldVehicle.getType().equals(newVehicle.getType())) {
            System.out.println("Exchange allowed only with same type vehicle for simplicity.");
            return false;
        }

        oldRental.markReturned(LocalDate.now(), 0, 0, 0, DamageLevel.NONE);
        borrower.getActiveRentalIds().remove(oldRentalId);
        oldVehicle.setAvailableCount(oldVehicle.getAvailableCount() + 1);

        return rentVehicle(borrower, newVehicleId);
    }

    public boolean markVehicleLost(Borrower borrower, String rentalId, String paymentInput) {
        Rental rental = findRentalById(rentalId);
        if (rental == null || rental.isReturned() || !rental.getBorrowerId().equals(borrower.getUserId())) {
            return false;
        }

        Vehicle vehicle = vehicleService.findVehicleById(rental.getVehicleId());
        if (vehicle == null) return false;

        PaymentMode paymentMode;
        try {
            paymentMode = PaymentMode.valueOf(paymentInput);
        } catch (Exception e) {
            return false;
        }

        double lostFine = vehicle.getRentalPricePerDay() * 5;

        if (paymentMode == PaymentMode.DEPOSIT) {
            if (borrower.getSecurityDeposit() < lostFine) {
                System.out.println("Insufficient deposit. Pay by CASH.");
                return false;
            }
            borrower.setSecurityDeposit(borrower.getSecurityDeposit() - lostFine);
        }

        rental.markLost();
        borrower.getActiveRentalIds().remove(rentalId);

        System.out.println("Vehicle marked as lost.");
        System.out.println("Lost vehicle fine: ₹" + lostFine);
        System.out.println("Payment Mode: " + paymentMode);

        return true;
    }

    private double calculateDamageFine(double baseAmount, DamageLevel level) {
        switch (level) {
            case LOW:
                return baseAmount * 0.20;
            case MEDIUM:
                return baseAmount * 0.50;
            case HIGH:
                return baseAmount * 0.75;
            default:
                return 0.0;
        }
    }
}