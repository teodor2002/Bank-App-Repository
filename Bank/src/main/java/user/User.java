package user;

import java.util.UUID;

public class User {
    private UUID userID;
    private UserDetails userDetails;

    // Constructor
    public User(UserDetails userDetails) {
        this.userDetails = userDetails;
    }

    public User() {
    }

    // Getters
    public UUID getUserID() {
        return userID;
    }

    public UserDetails getUserDetails() {
        return userDetails;
    }

    // Setters
    public void setUserID(UUID userID) {
        this.userID = userID;
    }

    public void setUserDetails(UserDetails userDetails) {
        this.userDetails = userDetails;
    }
}
