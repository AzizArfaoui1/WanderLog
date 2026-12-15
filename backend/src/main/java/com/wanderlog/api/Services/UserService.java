package com.wanderlog.api.Services;


import com.wanderlog.api.DTO.Request.UserRequestDTO;
import com.wanderlog.api.DTO.Response.UserResponseDTO;

import java.util.List;

public interface UserService {
    List<UserResponseDTO> retrieveAllUsers();
    UserResponseDTO retrieveUser(Long userId);
    UserResponseDTO addUser(UserRequestDTO user);
    void removeUser(Long userId);
    UserResponseDTO modifyUser(Long userId, UserRequestDTO user);
}
