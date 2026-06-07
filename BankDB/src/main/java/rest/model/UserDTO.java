package rest.model;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import user.UserDetails;
import java.util.UUID;

@Entity
public class UserDTO {
    @Id
    private UUID userID;
    @Embedded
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
