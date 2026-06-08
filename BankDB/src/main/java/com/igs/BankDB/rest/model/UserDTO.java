package com.igs.BankDB.rest.model;

import com.igs.BankDB.user.UserDetails;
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
}
