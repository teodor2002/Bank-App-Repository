package com.igs.rest.mapper;

import com.igs.rest.model.UserDTO;
import user.User;

public final class UserMapper {

    private UserMapper() {
    }

    public static UserDTO toDTO(User user) {
        if (user == null) {
            return null;
        }

        UserDTO dto = new UserDTO();
        dto.setUserID(user.getUserID());
        dto.setUserDetails(user.getUserDetails());

        return dto;
    }

    public static User toUser(UserDTO dto) {
        if (dto == null) {
            return null;
        }

        User user = new User();

        user.setUserID(dto.getUserID());
        user.setUserDetails(dto.getUserDetails());

        return user;
    }
}
