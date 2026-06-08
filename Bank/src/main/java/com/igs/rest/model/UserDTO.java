package com.igs.rest.model;

import user.User;
import user.UserDetails;
import java.util.UUID;

public class UserDTO {
    private UUID userID;
    private UserDetails userDetails;

    // Constructor
    public UserDTO(UUID userID, UserDetails userDetails) {
        this.userID = userID;
        this.userDetails = userDetails;
    }

    public UserDTO() {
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
