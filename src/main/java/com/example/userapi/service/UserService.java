package com.example.userapi.service;

import java.util.List;

import com.example.userapi.dto.LoginResponseDTO;
import com.example.userapi.dto.UserRequestDTO;
import com.example.userapi.dto.UserResponseDTO;

public interface UserService {

    UserResponseDTO registerUser(UserRequestDTO request);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO getUserById(Long id);

    UserResponseDTO updateUser(Long id, UserRequestDTO request);

    void deleteUser(Long id);
    
    LoginResponseDTO loginUser(String email,String password);
}
