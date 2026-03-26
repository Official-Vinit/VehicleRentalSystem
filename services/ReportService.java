package services;

import models.DamageLevel;

public class FineService {

    public double calculateExtraKmCharge(double baseCharge, int kmDriven) {
        return kmDriven > 500 ? baseCharge * 0.15 : 0.0;
    }

    public double calculateDamageFine(double baseCharge, DamageLevel damageLevel) {
        switch (damageLevel) {
            case LOW:
                return baseCharge * 0.20;
            case MEDIUM:
                return baseCharge * 0.50;
            case HIGH:
                return baseCharge * 0.75;
            default:
                return 0.0;
        }
    }

    public double calculateLostFine(double rentalPricePerDay) {
        return rentalPricePerDay * 5;
    }
}