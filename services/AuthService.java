package services;

import data.DataStore;
import models.Borrower;
import models.User;
import utils.IdGenerator;

public class AuthService {

    public boolean signupBorrower(String name, String email, String password) {
        for (User user : DataStore.users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return false;
            }
        }

        Borrower borrower = new Borrower(IdGenerator.generateBorrowerId(), name, email, password);
        DataStore.users.add(borrower);
        return true;
    }

    public User login(String email, String password) {
        for (User user : DataStore.users) {
            if (user.getEmail().equalsIgnoreCase(email) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    public Borrower findBorrowerByEmail(String email) {
        for (User user : DataStore.users) {
            if (user instanceof Borrower && user.getEmail().equalsIgnoreCase(email)) {
                return (Borrower) user;
            }
        }
        return null;
    }
}