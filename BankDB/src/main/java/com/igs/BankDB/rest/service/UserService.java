package com.igs.BankDB.rest.service;

import com.igs.BankDB.db.user.UserEntity;
import com.igs.BankDB.db.user.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.igs.BankDB.rest.mapper.UserMapper;
import com.igs.BankDB.rest.model.UserDTO;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    // Constructor
    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    // Service Getters
    public UserDTO getUser(UUID id) {
        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException( HttpStatus.NOT_FOUND, "User not found"));

        return userMapper.toDTO(entity);
    }

    public UserDTO getUserByCnp(String cnp) {
        UserEntity entity = userRepository.findByUserDetailsCnp(cnp)
                .orElseThrow(() -> new ResponseStatusException( HttpStatus.NOT_FOUND, "User not found"));

        return userMapper.toDTO(entity);
    }

    public List<UserDTO> getUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDTO)
                .toList();
    }

    // Service Setters
    public UserDTO createUser(UserDTO user) {
        UserEntity entity = userMapper.toEntity(user);
        UserEntity saved = userRepository.save(entity);
        return userMapper.toDTO(saved);
    }

    public UserDTO updateUser(UUID id, UserDTO user) {
        UserEntity existing = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException( HttpStatus.NOT_FOUND, "User not found"));

        existing.setUserDetails(user.getUserDetails());

        UserEntity updated = userRepository.save(existing);
        return userMapper.toDTO(updated);
    }

    public void deleteUser(UUID id) {
        userRepository.deleteById(id);
    }
}
