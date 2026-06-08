package com.igs.BankDB.db.user;

import jakarta.persistence.*;
import com.igs.BankDB.user.UserDetails;
import java.util.UUID;

@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue
    private UUID userID;
    @Embedded
    private UserDetails userDetails;

    // Constructor
    public UserEntity(UUID userID, UserDetails userDetails) {
        this.userID = userID;
        this.userDetails = userDetails;
    }

    public UserEntity() {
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
