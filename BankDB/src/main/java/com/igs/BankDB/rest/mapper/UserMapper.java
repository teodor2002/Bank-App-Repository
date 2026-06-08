package com.igs.BankDB.rest.mapper;

import com.igs.BankDB.db.user.UserEntity;
import org.mapstruct.Mapper;
import com.igs.BankDB.rest.model.UserDTO;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDTO toDTO(UserEntity entity);
    UserEntity toEntity(UserDTO dto);
}
