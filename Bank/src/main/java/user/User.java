package user;

import rest.model.UserDTO;

import java.util.UUID;

public class User {
    private UUID userID;
    private UserDetails userDetails;

    // Constructor
    public User(UUID userID, UserDetails userDetails) {
        this.userID = userID;
        this.userDetails = userDetails;
    }

    public User(UserDTO userDTO){
        this.userID = userDTO.getUserID();
        this.userDetails = userDTO.getUserDetails();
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
