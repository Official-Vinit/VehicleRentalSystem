import java.util.ArrayList;
import java.util.List;

public class Borrower extends User {
    private double securityDeposit;
    private List<String> activeRentalIds;
    private List<String> rentalHistoryIds;

    public Borrower(String userId, String name, String email, String password) {
        super(userId, name, email, password, "BORROWER");
        this.securityDeposit = 30000; // as per PDF
        this.activeRentalIds = new ArrayList<>();
        this.rentalHistoryIds = new ArrayList<>();
    }

    public double getSecurityDeposit() { return securityDeposit; }
    public void setSecurityDeposit(double securityDeposit) { this.securityDeposit = securityDeposit; }

    public List<String> getActiveRentalIds() { return activeRentalIds; }
    public List<String> getRentalHistoryIds() { return rentalHistoryIds; }
}