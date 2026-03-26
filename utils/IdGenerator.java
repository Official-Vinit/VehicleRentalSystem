package utils;

public class IdGenerator {
    private static int borrowerCounter = 1;
    private static int carCounter = 3;
    private static int bikeCounter = 3;
    private static int rentalCounter = 1;

    public static String generateBorrowerId() {
        return "U" + borrowerCounter++;
    }

    public static String generateCarId() {
        return "C" + carCounter++;
    }

    public static String generateBikeId() {
        return "B" + bikeCounter++;
    }

    public static String generateRentalId() {
        return "R" + rentalCounter++;
    }
}