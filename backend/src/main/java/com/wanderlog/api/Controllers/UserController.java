package com.wanderlog.api.Controllers;

import com.wanderlog.api.DTO.Request.UserRequestDTO;
import com.wanderlog.api.DTO.Response.UserResponseDTO;
import com.wanderlog.api.Services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserService service;

    @GetMapping
    public List<UserResponseDTO> retrieveAll() {
        return service.retrieveAllUsers();
    }

    @GetMapping("/{id}")
    public UserResponseDTO retrieve(@PathVariable Long id) {
        return service.retrieveUser(id);
    }

    @PostMapping
    public UserResponseDTO add(@RequestBody UserRequestDTO request) {
        return service.addUser(request);
    }

    @PutMapping("/{id}")
    public UserResponseDTO modify(@PathVariable Long id, @RequestBody UserRequestDTO request) {
        return service.modifyUser(id, request);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        service.removeUser(id);
    }
}