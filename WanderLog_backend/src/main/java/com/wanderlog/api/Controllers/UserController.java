package com.wanderlog.api.Controllers;

import com.wanderlog.api.DTO.Request.UserRequestDTO;
import com.wanderlog.api.DTO.Response.UserResponseDTO;
import com.wanderlog.api.Services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@AllArgsConstructor
@RequestMapping("/users")
public class UserController {

    private UserService userService;
    @PostMapping("/add")
    public UserResponseDTO addUser(@RequestBody UserRequestDTO user){
        return userService.addUser(user);
    }

    @GetMapping("/{id}")
    public UserResponseDTO retrieveUser(@PathVariable("id") Long userId){
        return userService.retrieveUser(userId);
    }

    @GetMapping()
    public List<UserResponseDTO> getUsers(){
        return userService.retrieveAllUsers();
    }

    @PutMapping("/{id}")
    public UserResponseDTO updateUser(
            @PathVariable Long id,
            @RequestBody UserRequestDTO user) {
        return userService.modifyUser(id, user);
    }

}
