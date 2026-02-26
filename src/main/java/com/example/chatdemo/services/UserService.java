package com.example.chatdemo.services;

import com.example.chatdemo.DTO.UserDTO;

import java.util.List;

public interface UserService {
    UserDTO getUserById(Long id);
    List<UserDTO> getAllUsers();
    UserDTO createUser(UserDTO userDTO);
    void deleteUser(Long id);
}
