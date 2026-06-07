package rest.model;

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

    public UserDTO(User user){
        this.userID = user.getUserID();
        this.userDetails = user.getUserDetails();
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
