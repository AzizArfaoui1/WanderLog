package com.wanderlog.api.ServicesImpl;

import com.wanderlog.api.Domain.User;
import com.wanderlog.api.DTO.Request.UserRequestDTO;
import com.wanderlog.api.DTO.Response.UserResponseDTO;
import com.wanderlog.api.Mappers.UserMapper;
import com.wanderlog.api.Repositories.UserRepository;
import com.wanderlog.api.Services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserResponseDTO> retrieveAllUsers() {
        return userRepository.findAll().stream().map(userMapper::toDto).toList();
    }

    @Override
    public UserResponseDTO retrieveUser(Long userId) {
        return userRepository.findById(userId).map(userMapper::toDto).orElse(null);
    }

    @Override
    public UserResponseDTO addUser(UserRequestDTO userRequest) {
        User user = userMapper.toEntity(userRequest);
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public void removeUser(Long userId) {
        userRepository.deleteById(userId);
    }

    @Override
    public UserResponseDTO modifyUser(Long userId, UserRequestDTO userRequest) {
        User user = userMapper.toEntity(userRequest);
        user.setId(userId);
        return userMapper.toDto(userRepository.save(user));
    }
}
