package models;

import java.time.LocalDate;

public class Rental {
    private String rentalId;
    private String borrowerId;
    private String vehicleId;
    private LocalDate rentDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private int extensionCount;
    private boolean returned;
    private boolean lost;
    private int kmDriven;
    private double totalCharge;
    private double fineAmount;
    private DamageLevel damageLevel;

    public Rental(String rentalId, String borrowerId, String vehicleId, LocalDate rentDate, LocalDate dueDate) {
        this.rentalId = rentalId;
        this.borrowerId = borrowerId;
        this.vehicleId = vehicleId;
        this.rentDate = rentDate;
        this.dueDate = dueDate;
        this.extensionCount = 0;
        this.returned = false;
        this.lost = false;
        this.kmDriven = 0;
        this.totalCharge = 0;
        this.fineAmount = 0;
        this.damageLevel = DamageLevel.NONE;
    }

    public String getRentalId() {
        return rentalId;
    }

    public String getBorrowerId() {
        return borrowerId;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public LocalDate getRentDate() {
        return rentDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public int getExtensionCount() {
        return extensionCount;
    }

    public boolean isReturned() {
        return returned;
    }

    public boolean isLost() {
        return lost;
    }

    public int getKmDriven() {
        return kmDriven;
    }

    public double getTotalCharge() {
        return totalCharge;
    }

    public double getFineAmount() {
        return fineAmount;
    }

    public DamageLevel getDamageLevel() {
        return damageLevel;
    }

    public void extendByOneDay() {
        this.dueDate = this.dueDate.plusDays(1);
        this.extensionCount++;
    }

    public void markReturned(LocalDate returnDate, int kmDriven, double totalCharge, double fineAmount, DamageLevel damageLevel) {
        this.returnDate = returnDate;
        this.kmDriven = kmDriven;
        this.totalCharge = totalCharge;
        this.fineAmount = fineAmount;
        this.damageLevel = damageLevel;
        this.returned = true;
    }

    public void markLost() {
        this.lost = true;
        this.returned = true;
        this.returnDate = LocalDate.now();
    }

    @Override
    public String toString() {
        return "Rental{" +
                "rentalId='" + rentalId + '\'' +
                ", borrowerId='" + borrowerId + '\'' +
                ", vehicleId='" + vehicleId + '\'' +
                ", rentDate=" + rentDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                ", extensionCount=" + extensionCount +
                ", returned=" + returned +
                ", lost=" + lost +
                ", kmDriven=" + kmDriven +
                ", totalCharge=" + totalCharge +
                ", fineAmount=" + fineAmount +
                ", damageLevel=" + damageLevel +
                '}';
    }
}